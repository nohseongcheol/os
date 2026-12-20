#include "../naamgeving/koppelnamenVanMachinecode.h"
#include "scherm_info.h"
/* Eigen 네 Venster 합성과 UTF-8 terminal. 바뀐 영역의 Voltooid_WAARDE 그림만 표시한다. */
#include <stdint.h>
#include <stddef.h>
typedef uintptr_t machine_Word;
extern machine_Word Bord_pixel(machine_Word,machine_Word,machine_Word),bordbeeldbuffer(void);
extern void *memset(void *,int,size_t);
extern const unsigned char Terminal_lettertype[];
#define maximaalAantalKolommen 237
#define Geschiedenis_lijn_AANTAL 160
typedef struct {
    uint32_t tekencellen[Geschiedenis_lijn_AANTAL][maximaalAantalKolommen]; uint8_t vormenlijst[Geschiedenis_lijn_AANTAL][maximaalAantalKolommen];
    unsigned breedte,hoogte_WAARDE,KOLOMMEN,RIJ_AANTAL,werdInGrootteGewijzigd;
    unsigned isNogActief,x_coördinaat,Y_coördinaat,RIJ_functie,KOLOM_functie,bovensteVermelding,schuiven,voorgrondkleur,achtergrondkleur,ontsnapping,parameter_WAARDE[4],parameter_INDEX,bewaardeRij,bewaardeKolom;
    unsigned resultaatZonderTeken,langeWaardeZonderTeken,KLEINSTE_WAARDE,alternatief,invoercursorZichtbaar;
} Terminal;
static Terminal Windows_Lijst[4];
static int Focus=-1,uitvoer,order_WAARDE[4],invoer_AANTAL_8f7753a1,slepen_WAARDE=-1,slepen_X,slepen_Y;
static unsigned informatie_In_behandeling,knoppen,pc_Weergave,HangulInvoer;
static const uint32_t pixelkleuren[16]={0x201a15,0x6060df,0x9dcc86,0x80cfea,0xefaf72,0xca96c9,0xceda76,0xede9df,0x858078,0x8888ff,0xb9eba7,0xa5eaff,0xffcc99,0xf0bef1,0xf0f0a0,0xffffff};
extern int schermZichtbaar(int),scherm_wijzer(int,unsigned,int,int);
extern void tekenSchermOpnieuw(int);
static Terminal *Terminal_invoer;
static unsigned breed_teken(unsigned codepoint){return codepoint>=256?2:1;}
static void rechthoekigGebied(unsigned x_coördinaat,unsigned Y_coördinaat,unsigned aangevraagdeBreedte,unsigned aangevraagd_hoogte_WAARDE,unsigned pixelkleur){
    Bord_rechthoek_vullen(x_coördinaat,Y_coördinaat,aangevraagdeBreedte,aangevraagd_hoogte_WAARDE,pixelkleur);
}
void Terminal_symbool(unsigned x_coördinaat,unsigned Y_coördinaat,unsigned codepoint,unsigned voorgrondkleur,unsigned achtergrondkleur){
    unsigned breedte=breed_teken(codepoint)*8;if(codepoint==0xffffffffu)return;
    int links=x_coördinaat,bovenzijde=Y_coördinaat,breedtebereik=breedte,tijdsduur_WAARDE=16;
    if(!tekenbereikVanBord(&links,&bovenzijde,&breedtebereik,&tijdsduur_WAARDE))return;
    if(codepoint==' '){Bord_rechthoek_vullen(links,bovenzijde,breedtebereik,tijdsduur_WAARDE,achtergrondkleur);return;}
    unsigned ZOEKEN_INDEX=codepoint<65536?codepoint:codepoint>=0x1f600&&codepoint<0x1f650?65536+codepoint-0x1f600:0xfffd;
    const unsigned char *lettertype_WAARDE=Terminal_lettertype+ZOEKEN_INDEX*32;
    for(int invoerregel=bovenzijde;invoerregel<bovenzijde+tijdsduur_WAARDE;invoerregel++){unsigned BITS_Lijst=lettertype_WAARDE[(invoerregel-Y_coördinaat)*2]*256+lettertype_WAARDE[(invoerregel-Y_coördinaat)*2+1];for(int sleuf_invoer=links;sleuf_invoer<links+breedtebereik;sleuf_invoer++)Bord_pixel(sleuf_invoer,invoerregel,(BITS_Lijst&(0x8000>>(sleuf_invoer-x_coördinaat)))?voorgrondkleur:achtergrondkleur);}
}
static void naam_tabel(unsigned x_coördinaat,unsigned Y_coördinaat,const char *tekenreeks_gegevens,unsigned voorgrondkleur,unsigned achtergrondkleur){while(*tekenreeks_gegevens){unsigned codepoint=(unsigned char)*tekenreeks_gegevens++, resterendAantal=0;if(codepoint>=0xc0){resterendAantal=codepoint<0xe0?1:codepoint<0xf0?2:3;codepoint&=(1u<<(6-resterendAantal))-1;while(resterendAantal--&&*tekenreeks_gegevens)codepoint=(codepoint<<6)|((unsigned char)*tekenreeks_gegevens++&63);}Terminal_symbool(x_coördinaat,Y_coördinaat,codepoint,voorgrondkleur,achtergrondkleur);x_coördinaat+=breed_teken(codepoint)*8;}}
static unsigned eersteVermelding(void){return Terminal_invoer->bovensteVermelding;}
static int wordtGetoond(void){return Terminal_invoer->isNogActief&&Focus>=0&&Terminal_invoer==&Windows_Lijst[Focus]&&!schermZichtbaar(Focus);}
static void Paint_scherm(unsigned RIJ_functie,unsigned KOLOM_functie){
    if(!wordtGetoond()||RIJ_functie<eersteVermelding()-Terminal_invoer->schuiven||RIJ_functie>=eersteVermelding()-Terminal_invoer->schuiven+Terminal_invoer->RIJ_AANTAL||KOLOM_functie>=Terminal_invoer->KOLOMMEN)return;
    unsigned codepoint=Terminal_invoer->tekencellen[RIJ_functie%Geschiedenis_lijn_AANTAL][KOLOM_functie],tekenreeks_gegevens=Terminal_invoer->vormenlijst[RIJ_functie%Geschiedenis_lijn_AANTAL][KOLOM_functie];
    if(breed_teken(codepoint)==2&&KOLOM_functie+1>=Terminal_invoer->KOLOMMEN)codepoint=' ';
    Terminal_symbool(Terminal_invoer->x_coördinaat+12+KOLOM_functie*8,Terminal_invoer->Y_coördinaat+36+(RIJ_functie-eersteVermelding()+Terminal_invoer->schuiven)*16,codepoint?codepoint:' ',pixelkleuren[tekenreeks_gegevens&15],pixelkleuren[tekenreeks_gegevens>>4]);
}
static void caret_teken_WAARDE(int weergeven_venster){if(!wordtGetoond()||Terminal_invoer->schuiven||Terminal_invoer->KOLOM_functie>=Terminal_invoer->KOLOMMEN||Terminal_invoer->RIJ_functie<Terminal_invoer->bovensteVermelding||Terminal_invoer->RIJ_functie>=Terminal_invoer->bovensteVermelding+Terminal_invoer->RIJ_AANTAL)return;
    if(!weergeven_venster||!Terminal_invoer->invoercursorZichtbaar)Paint_scherm(Terminal_invoer->RIJ_functie,Terminal_invoer->KOLOM_functie);else rechthoekigGebied(Terminal_invoer->x_coördinaat+12+Terminal_invoer->KOLOM_functie*8,Terminal_invoer->Y_coördinaat+36+(Terminal_invoer->RIJ_functie-Terminal_invoer->bovensteVermelding)*16+14,8,2,pixelkleuren[Terminal_invoer->voorgrondkleur]);}
static void Inhoud_WAARDE(void){
    rechthoekigGebied(Terminal_invoer->x_coördinaat+12,Terminal_invoer->Y_coördinaat+36,Terminal_invoer->KOLOMMEN*8,Terminal_invoer->RIJ_AANTAL*16,pixelkleuren[0]);
    int horizontalePositie=Terminal_invoer->x_coördinaat+12,Verticaal_functie=Terminal_invoer->Y_coördinaat+36,breedtebereik=Terminal_invoer->KOLOMMEN*8,tijdsduur_WAARDE=Terminal_invoer->RIJ_AANTAL*16;
    if(tekenbereikVanBord(&horizontalePositie,&Verticaal_functie,&breedtebereik,&tijdsduur_WAARDE)){
    unsigned eersteRegel=(Verticaal_functie-Terminal_invoer->Y_coördinaat-36)/16,laatsteRegel=(Verticaal_functie+tijdsduur_WAARDE-Terminal_invoer->Y_coördinaat-36+15)/16;
    unsigned eersteSleuf=(horizontalePositie-Terminal_invoer->x_coördinaat-12)/8,laatsteSleuf=(horizontalePositie+breedtebereik-Terminal_invoer->x_coördinaat-12+7)/8;
    if(eersteSleuf)eersteSleuf--; /* 잘림 grens_WAARDE 왼쪽에서 시작한 두 sleuf_invoer 글자도 그린다. */
    for(unsigned teruggegevenWaarde=eersteRegel;teruggegevenWaarde<laatsteRegel;teruggegevenWaarde++)for(unsigned codepoint=eersteSleuf;codepoint<laatsteSleuf;codepoint++){
        unsigned RIJ_functie=eersteVermelding()-Terminal_invoer->schuiven+teruggegevenWaarde,teken_WAARDE=Terminal_invoer->tekencellen[RIJ_functie%Geschiedenis_lijn_AANTAL][codepoint],tekenreeks_gegevens=Terminal_invoer->vormenlijst[RIJ_functie%Geschiedenis_lijn_AANTAL][codepoint];
        if(breed_teken(teken_WAARDE)==2&&codepoint+1>=Terminal_invoer->KOLOMMEN)teken_WAARDE=' ';
        if((teken_WAARDE==0||teken_WAARDE==' ')&&(tekenreeks_gegevens>>4)==0)continue;
        Terminal_symbool(Terminal_invoer->x_coördinaat+12+codepoint*8,Terminal_invoer->Y_coördinaat+36+teruggegevenWaarde*16,teken_WAARDE?teken_WAARDE:' ',pixelkleuren[tekenreeks_gegevens&15],pixelkleuren[tekenreeks_gegevens>>4]);
    }}
    naam_tabel(Terminal_invoer->x_coördinaat+12,Terminal_invoer->Y_coördinaat+Terminal_invoer->hoogte_WAARDE-18,Terminal_invoer->schuiven?"PgDn: recent output":Terminal_invoer->breedte>=500?"F6: next | Corner + left drag: resize":"Corner + left drag: resize",0xece8e2,0x403127);caret_teken_WAARDE(1);
}
static void uitvoerbewerking_frame(int id_WAARDE){
    Terminal_invoer=&Windows_Lijst[id_WAARDE];
    int horizontalePositie=Terminal_invoer->x_coördinaat,Verticaal_functie=Terminal_invoer->Y_coördinaat,breedtebereik=Terminal_invoer->breedte,tijdsduur_WAARDE=Terminal_invoer->hoogte_WAARDE;
    if(!tekenbereikVanBord(&horizontalePositie,&Verticaal_functie,&breedtebereik,&tijdsduur_WAARDE))return;
    rechthoekigGebied(Terminal_invoer->x_coördinaat,Terminal_invoer->Y_coördinaat,Terminal_invoer->breedte,Terminal_invoer->hoogte_WAARDE,0x403127);
    unsigned pixelkleur=id_WAARDE==Focus?0x905020:0x604438;rechthoekigGebied(Terminal_invoer->x_coördinaat,Terminal_invoer->Y_coördinaat,Terminal_invoer->breedte,30,pixelkleur);
    naam_tabel(Terminal_invoer->x_coördinaat+12,Terminal_invoer->Y_coördinaat+7,"JKOROS Terminal",0xffffff,pixelkleur);
    char numeriekeWaarde[2]={(char)('1'+id_WAARDE),0};naam_tabel(Terminal_invoer->x_coördinaat+148,Terminal_invoer->Y_coördinaat+7,numeriekeWaarde,0xffffff,pixelkleur);
    naam_tabel(Terminal_invoer->x_coördinaat+240,Terminal_invoer->Y_coördinaat+7,Terminal_invoer->breedte>=500?(HangulInvoer?"[NL] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(HangulInvoer?"[NL]":"[EN]"),0xffffff,pixelkleur);
    rechthoekigGebied(Terminal_invoer->x_coördinaat+Terminal_invoer->breedte-32,Terminal_invoer->Y_coördinaat+4,26,22,0x5555b8);naam_tabel(Terminal_invoer->x_coördinaat+Terminal_invoer->breedte-24,Terminal_invoer->Y_coördinaat+7,"X",0xffffff,0x5555b8);
    Inhoud_WAARDE();
}
static void Tekenen_thema(void){
    if(!pc_Weergave)return;rechthoekigGebied(0,0,bordschermbreedte(),Bord_scherm_hoogte(),0x302018);rechthoekigGebied(0,0,bordschermbreedte(),32,0x403127);
    rechthoekigGebied(6,4,136,24,0x905020);naam_tabel(14,8,"+ New terminal",0xffffff,0x905020);
    for(int rangindex=0;rangindex<4;rangindex++)if(Windows_Lijst[rangindex].isNogActief){unsigned codepoint=Focus==rangindex?0x905020:0x604438;rechthoekigGebied(154+rangindex*112,4,106,24,codepoint);naam_tabel(160+rangindex*112,8,"Terminal",0xffffff,codepoint);char tekenreeks_gegevens[2]={(char)('1'+rangindex),0};naam_tabel(232+rangindex*112,8,tekenreeks_gegevens,0xffffff,codepoint);}
    if(!invoer_AANTAL_8f7753a1)naam_tabel(140,210,"Click + New terminal to start",0xede9df,0x302018);
    for(int rangindex=0;rangindex<invoer_AANTAL_8f7753a1;rangindex++)uitvoerbewerking_frame(order_WAARDE[rangindex]);tekenSchermOpnieuw(Focus);Terminal_invoer=&Windows_Lijst[uitvoer];
}
static void Paint_regio(int horizontalePositie,int Verticaal_functie,int breedtebereik,int tijdsduur_WAARDE){
    if(!pc_Weergave||!tekenbereikVanBord(&horizontalePositie,&Verticaal_functie,&breedtebereik,&tijdsduur_WAARDE))return;
    for(int invoerregel=Verticaal_functie;invoerregel<Verticaal_functie+tijdsduur_WAARDE;invoerregel+=32){
        int band_hoogte=Verticaal_functie+tijdsduur_WAARDE-invoerregel;if(band_hoogte>32)band_hoogte=32;
        if(Bord_START_tekening(horizontalePositie,invoerregel,breedtebereik,band_hoogte)){Tekenen_thema();Bord_Voltooien_tekening();}
    }
}
static void tekenOpnieuw(void){Paint_regio(0,0,bordschermbreedte(),Bord_scherm_hoogte());}
/* 서로 겹치지 않는 새 Venster 영역과 Vorige_item 자리의 네 띠를 복구한다. */
static void tekenVensterranden(int horizontalePositie,int Verticaal_functie,int breedtebereik,int tijdsduur_WAARDE,Terminal *Venster){
    int links=horizontalePositie>(int)Venster->x_coördinaat?horizontalePositie:(int)Venster->x_coördinaat;
    int bovenzijde=Verticaal_functie>(int)Venster->Y_coördinaat?Verticaal_functie:(int)Venster->Y_coördinaat;
    int recht=horizontalePositie+breedtebereik<(int)(Venster->x_coördinaat+Venster->breedte)?horizontalePositie+breedtebereik:(int)(Venster->x_coördinaat+Venster->breedte);
    int onderzijde=Verticaal_functie+tijdsduur_WAARDE<(int)(Venster->Y_coördinaat+Venster->hoogte_WAARDE)?Verticaal_functie+tijdsduur_WAARDE:(int)(Venster->Y_coördinaat+Venster->hoogte_WAARDE);
    Paint_regio(Venster->x_coördinaat,Venster->Y_coördinaat,Venster->breedte,Venster->hoogte_WAARDE);
    if(links>=recht||bovenzijde>=onderzijde){Paint_regio(horizontalePositie,Verticaal_functie,breedtebereik,tijdsduur_WAARDE);return;}
    Paint_regio(horizontalePositie,Verticaal_functie,breedtebereik,bovenzijde-Verticaal_functie);
    Paint_regio(horizontalePositie,onderzijde,breedtebereik,Verticaal_functie+tijdsduur_WAARDE-onderzijde);
    Paint_regio(horizontalePositie,bovenzijde,links-horizontalePositie,onderzijde-bovenzijde);
    Paint_regio(recht,bovenzijde,horizontalePositie+breedtebereik-recht,onderzijde-bovenzijde);
}
static void signaal_Focus(void){informatie_In_behandeling=(informatie_In_behandeling&~15u)|(unsigned)(Focus+1)|0x10000;}
void Terminal_invoer_MODUS(unsigned KoreaanseTaal){
    HangulInvoer=KoreaanseTaal!=0;
    /* Update title bars only: a mode switch must not erase an EL0 drawing. */
    if(Focus>=0){
        Terminal *venster_invoer=&Windows_Lijst[Focus];
        naam_tabel(venster_invoer->x_coördinaat+240,venster_invoer->Y_coördinaat+7,venster_invoer->breedte>=500?(HangulInvoer?"[NL] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(HangulInvoer?"[NL]":"[EN]"),0xffffff,0x905020);
    }
}
static void brengNaarVoorgrond(int id_WAARDE){if(id_WAARDE<0||id_WAARDE>=4||!Windows_Lijst[id_WAARDE].isNogActief)return;int actueel_functie=0;while(actueel_functie<invoer_AANTAL_8f7753a1&&order_WAARDE[actueel_functie]!=id_WAARDE)actueel_functie++;for(;actueel_functie+1<invoer_AANTAL_8f7753a1;actueel_functie++)order_WAARDE[actueel_functie]=order_WAARDE[actueel_functie+1];order_WAARDE[invoer_AANTAL_8f7753a1-1]=id_WAARDE;Focus=id_WAARDE;signaal_Focus();tekenOpnieuw();}
static void spatie(unsigned RIJ_functie){for(unsigned codepoint=0;codepoint<maximaalAantalKolommen;codepoint++){Terminal_invoer->tekencellen[RIJ_functie%Geschiedenis_lijn_AANTAL][codepoint]=0;Terminal_invoer->vormenlijst[RIJ_functie%Geschiedenis_lijn_AANTAL][codepoint]=Terminal_invoer->voorgrondkleur|(Terminal_invoer->achtergrondkleur<<4);}}
static void wissen_Inhoud(void){Terminal_invoer->RIJ_functie=Terminal_invoer->KOLOM_functie=Terminal_invoer->bovensteVermelding=Terminal_invoer->schuiven=0;for(unsigned teruggegevenWaarde=0;teruggegevenWaarde<Geschiedenis_lijn_AANTAL;teruggegevenWaarde++)spatie(teruggegevenWaarde);if(wordtGetoond())Inhoud_WAARDE();}
static int maken_invoer(void){
    if(!bordbeeldbuffer())return -19;int id_WAARDE=0;while(id_WAARDE<4&&Windows_Lijst[id_WAARDE].isNogActief)id_WAARDE++;if(id_WAARDE==4)return -28;
    pc_Weergave=1;Terminal_invoer=&Windows_Lijst[id_WAARDE];memset(Terminal_invoer,0,sizeof(*Terminal_invoer));Terminal_invoer->isNogActief=1;Terminal_invoer->breedte=568;Terminal_invoer->hoogte_WAARDE=360;Terminal_invoer->KOLOMMEN=68;Terminal_invoer->RIJ_AANTAL=19;Terminal_invoer->x_coördinaat=12+id_WAARDE*16;Terminal_invoer->Y_coördinaat=48+id_WAARDE*18;Terminal_invoer->voorgrondkleur=7;Terminal_invoer->invoercursorZichtbaar=1;
    for(unsigned teruggegevenWaarde=0;teruggegevenWaarde<Geschiedenis_lijn_AANTAL;teruggegevenWaarde++)spatie(teruggegevenWaarde);order_WAARDE[invoer_AANTAL_8f7753a1++]=id_WAARDE;Focus=id_WAARDE;informatie_In_behandeling|=1u<<(4+id_WAARDE);signaal_Focus();tekenOpnieuw();return id_WAARDE+1;
}
static void Sluiten_venster(int id_WAARDE){
    if(id_WAARDE<0||id_WAARDE>=4||!Windows_Lijst[id_WAARDE].isNogActief)return;Windows_Lijst[id_WAARDE].isNogActief=0;informatie_In_behandeling|=1u<<(8+id_WAARDE);
    int actueel_functie=0;while(actueel_functie<invoer_AANTAL_8f7753a1&&order_WAARDE[actueel_functie]!=id_WAARDE)actueel_functie++;for(;actueel_functie+1<invoer_AANTAL_8f7753a1;actueel_functie++)order_WAARDE[actueel_functie]=order_WAARDE[actueel_functie+1];invoer_AANTAL_8f7753a1--;
    if(Focus==id_WAARDE)Focus=invoer_AANTAL_8f7753a1?order_WAARDE[invoer_AANTAL_8f7753a1-1]:-1;signaal_Focus();tekenOpnieuw();
}
static void regeleinde(void){Terminal_invoer->KOLOM_functie=0;Terminal_invoer->RIJ_functie++;if(Terminal_invoer->RIJ_functie>=Terminal_invoer->bovensteVermelding+Terminal_invoer->RIJ_AANTAL){Terminal_invoer->bovensteVermelding++;spatie(Terminal_invoer->RIJ_functie);if(wordtGetoond())Inhoud_WAARDE();}}
static void codepoint_451f2815(unsigned codepoint){
    if(codepoint==13){Terminal_invoer->KOLOM_functie=0;return;}if(codepoint==10){regeleinde();return;}if(codepoint==8){if(Terminal_invoer->KOLOM_functie)Terminal_invoer->KOLOM_functie--;return;}
    if(codepoint==9){unsigned item_AANTAL=8-Terminal_invoer->KOLOM_functie%8;while(item_AANTAL--)codepoint_451f2815(' ');return;}if(codepoint<32||codepoint==127)return;
    unsigned aangevraagdeBreedte=breed_teken(codepoint);if(Terminal_invoer->KOLOM_functie+aangevraagdeBreedte>Terminal_invoer->KOLOMMEN)regeleinde();
    if(Terminal_invoer->tekencellen[Terminal_invoer->RIJ_functie%Geschiedenis_lijn_AANTAL][Terminal_invoer->KOLOM_functie]==0xffffffffu&&Terminal_invoer->KOLOM_functie){Terminal_invoer->tekencellen[Terminal_invoer->RIJ_functie%Geschiedenis_lijn_AANTAL][Terminal_invoer->KOLOM_functie-1]=' ';Paint_scherm(Terminal_invoer->RIJ_functie,Terminal_invoer->KOLOM_functie-1);}
    if(breed_teken(Terminal_invoer->tekencellen[Terminal_invoer->RIJ_functie%Geschiedenis_lijn_AANTAL][Terminal_invoer->KOLOM_functie])==2&&Terminal_invoer->KOLOM_functie+1<Terminal_invoer->KOLOMMEN){Terminal_invoer->tekencellen[Terminal_invoer->RIJ_functie%Geschiedenis_lijn_AANTAL][Terminal_invoer->KOLOM_functie+1]=' ';Paint_scherm(Terminal_invoer->RIJ_functie,Terminal_invoer->KOLOM_functie+1);}
    Terminal_invoer->tekencellen[Terminal_invoer->RIJ_functie%Geschiedenis_lijn_AANTAL][Terminal_invoer->KOLOM_functie]=codepoint;Terminal_invoer->vormenlijst[Terminal_invoer->RIJ_functie%Geschiedenis_lijn_AANTAL][Terminal_invoer->KOLOM_functie]=Terminal_invoer->voorgrondkleur|(Terminal_invoer->achtergrondkleur<<4);
    if(aangevraagdeBreedte==2)Terminal_invoer->tekencellen[Terminal_invoer->RIJ_functie%Geschiedenis_lijn_AANTAL][Terminal_invoer->KOLOM_functie+1]=0xffffffffu;
    Paint_scherm(Terminal_invoer->RIJ_functie,Terminal_invoer->KOLOM_functie);Terminal_invoer->KOLOM_functie+=aangevraagdeBreedte;
}
static void greep_controle_REEKS(unsigned codepoint){
    unsigned item_AANTAL=Terminal_invoer->parameter_WAARDE[0]?Terminal_invoer->parameter_WAARDE[0]:1;
    if(codepoint=='m')for(unsigned rangindex=0;rangindex<=Terminal_invoer->parameter_INDEX;rangindex++){unsigned gegevens_functie=Terminal_invoer->parameter_WAARDE[rangindex];if(!gegevens_functie){Terminal_invoer->voorgrondkleur=7;Terminal_invoer->achtergrondkleur=0;}if(gegevens_functie==1&&Terminal_invoer->voorgrondkleur<8)Terminal_invoer->voorgrondkleur+=8;if(gegevens_functie==7){unsigned behouden_WAARDE=Terminal_invoer->voorgrondkleur;Terminal_invoer->voorgrondkleur=Terminal_invoer->achtergrondkleur;Terminal_invoer->achtergrondkleur=behouden_WAARDE;}if(gegevens_functie>=30&&gegevens_functie<=37)Terminal_invoer->voorgrondkleur=gegevens_functie-30;if(gegevens_functie>=90&&gegevens_functie<=97)Terminal_invoer->voorgrondkleur=gegevens_functie-90+8;if(gegevens_functie>=40&&gegevens_functie<=47)Terminal_invoer->achtergrondkleur=gegevens_functie-40;if(gegevens_functie>=100&&gegevens_functie<=107)Terminal_invoer->achtergrondkleur=gegevens_functie-100+8;if(gegevens_functie==39)Terminal_invoer->voorgrondkleur=7;if(gegevens_functie==49)Terminal_invoer->achtergrondkleur=0;}
    if(codepoint=='J'&&(Terminal_invoer->parameter_WAARDE[0]==2||Terminal_invoer->parameter_WAARDE[0]==3))wissen_Inhoud();
    if(codepoint=='K'){unsigned vertrekpositie=Terminal_invoer->parameter_WAARDE[0]==2?0:Terminal_invoer->KOLOM_functie,aankomstpositie=Terminal_invoer->parameter_WAARDE[0]==1?Terminal_invoer->KOLOM_functie+1:Terminal_invoer->KOLOMMEN;if(Terminal_invoer->parameter_WAARDE[0]==1)vertrekpositie=0;for(unsigned rangindex=vertrekpositie;rangindex<aankomstpositie&&rangindex<Terminal_invoer->KOLOMMEN;rangindex++){
        unsigned RIJ_WAARDE=Terminal_invoer->RIJ_functie%Geschiedenis_lijn_AANTAL,teken_WAARDE=Terminal_invoer->tekencellen[RIJ_WAARDE][rangindex],vorm_WAARDE=Terminal_invoer->voorgrondkleur|(Terminal_invoer->achtergrondkleur<<4);
        /* 넓은 vi 화면에서도 이미 빈 칸의 lettertype_WAARDE 화소를 되풀이해 칠하지 않는다. */
        int isGewijzigd=(teken_WAARDE!=0&&teken_WAARDE!=' ')||Terminal_invoer->vormenlijst[RIJ_WAARDE][rangindex]!=vorm_WAARDE;
        Terminal_invoer->tekencellen[RIJ_WAARDE][rangindex]=' ';Terminal_invoer->vormenlijst[RIJ_WAARDE][rangindex]=vorm_WAARDE;
        if(isGewijzigd)Paint_scherm(Terminal_invoer->RIJ_functie,rangindex);
    }}
    if(codepoint=='D')Terminal_invoer->KOLOM_functie=item_AANTAL>Terminal_invoer->KOLOM_functie?0:Terminal_invoer->KOLOM_functie-item_AANTAL;if(codepoint=='C')Terminal_invoer->KOLOM_functie=Terminal_invoer->KOLOM_functie+item_AANTAL>=Terminal_invoer->KOLOMMEN?Terminal_invoer->KOLOMMEN-1:Terminal_invoer->KOLOM_functie+item_AANTAL;
    if(codepoint=='G')Terminal_invoer->KOLOM_functie=item_AANTAL>Terminal_invoer->KOLOMMEN?Terminal_invoer->KOLOMMEN-1:item_AANTAL-1;if(codepoint=='A')Terminal_invoer->RIJ_functie=item_AANTAL>Terminal_invoer->RIJ_functie-Terminal_invoer->bovensteVermelding?Terminal_invoer->bovensteVermelding:Terminal_invoer->RIJ_functie-item_AANTAL;
    if(codepoint=='B')Terminal_invoer->RIJ_functie=Terminal_invoer->RIJ_functie+item_AANTAL>=Terminal_invoer->bovensteVermelding+Terminal_invoer->RIJ_AANTAL?Terminal_invoer->bovensteVermelding+Terminal_invoer->RIJ_AANTAL-1:Terminal_invoer->RIJ_functie+item_AANTAL;
    if(codepoint=='H'||codepoint=='f'){Terminal_invoer->RIJ_functie=Terminal_invoer->bovensteVermelding+(item_AANTAL>Terminal_invoer->RIJ_AANTAL?Terminal_invoer->RIJ_AANTAL:item_AANTAL)-1;unsigned x_coördinaat=Terminal_invoer->parameter_WAARDE[1]?Terminal_invoer->parameter_WAARDE[1]:1;Terminal_invoer->KOLOM_functie=(x_coördinaat>Terminal_invoer->KOLOMMEN?Terminal_invoer->KOLOMMEN:x_coördinaat)-1;}
    if(codepoint=='s'){Terminal_invoer->bewaardeRij=Terminal_invoer->RIJ_functie;Terminal_invoer->bewaardeKolom=Terminal_invoer->KOLOM_functie;}if(codepoint=='u'){Terminal_invoer->RIJ_functie=Terminal_invoer->bewaardeRij;Terminal_invoer->KOLOM_functie=Terminal_invoer->bewaardeKolom<Terminal_invoer->KOLOMMEN?Terminal_invoer->bewaardeKolom:Terminal_invoer->KOLOMMEN-1;}
    if((codepoint=='h'||codepoint=='l')&&Terminal_invoer->parameter_WAARDE[0]==25)Terminal_invoer->invoercursorZichtbaar=codepoint=='h';
}
void Terminal_byte(unsigned SECONDE_WAARDE){
    Terminal_invoer=&Windows_Lijst[uitvoer];if(!Terminal_invoer->isNogActief)return;caret_teken_WAARDE(0);if(Terminal_invoer->schuiven){Terminal_invoer->schuiven=0;if(wordtGetoond())Inhoud_WAARDE();}
    if(Terminal_invoer->ontsnapping==1){Terminal_invoer->ontsnapping=SECONDE_WAARDE=='['?2:0;Terminal_invoer->parameter_INDEX=0;for(unsigned rangindex=0;rangindex<4;rangindex++)Terminal_invoer->parameter_WAARDE[rangindex]=0;}
    else if(Terminal_invoer->ontsnapping==2){if(SECONDE_WAARDE=='?'){}else if(SECONDE_WAARDE>='0'&&SECONDE_WAARDE<='9'){if(Terminal_invoer->parameter_WAARDE[Terminal_invoer->parameter_INDEX]<10000)Terminal_invoer->parameter_WAARDE[Terminal_invoer->parameter_INDEX]=Terminal_invoer->parameter_WAARDE[Terminal_invoer->parameter_INDEX]*10+SECONDE_WAARDE-'0';}else if(SECONDE_WAARDE==';'&&Terminal_invoer->parameter_INDEX<3)Terminal_invoer->parameter_INDEX++;else{greep_controle_REEKS(SECONDE_WAARDE);Terminal_invoer->ontsnapping=0;}}
    else if(SECONDE_WAARDE==27){Terminal_invoer->langeWaardeZonderTeken=0;Terminal_invoer->ontsnapping=1;}else{
        if(Terminal_invoer->langeWaardeZonderTeken&&(SECONDE_WAARDE&0xc0)!=0x80){Terminal_invoer->langeWaardeZonderTeken=0;codepoint_451f2815(0xfffd);}
        if(Terminal_invoer->langeWaardeZonderTeken){Terminal_invoer->resultaatZonderTeken=Terminal_invoer->resultaatZonderTeken*64+(SECONDE_WAARDE&63);if(--Terminal_invoer->langeWaardeZonderTeken==0)codepoint_451f2815(Terminal_invoer->resultaatZonderTeken<Terminal_invoer->KLEINSTE_WAARDE||Terminal_invoer->resultaatZonderTeken>0x10ffff||(Terminal_invoer->resultaatZonderTeken>=0xd800&&Terminal_invoer->resultaatZonderTeken<=0xdfff)?0xfffd:Terminal_invoer->resultaatZonderTeken);}
        else if(SECONDE_WAARDE<128)codepoint_451f2815(SECONDE_WAARDE);else if(SECONDE_WAARDE>=0xc2&&SECONDE_WAARDE<=0xf4){Terminal_invoer->langeWaardeZonderTeken=SECONDE_WAARDE<0xe0?1:SECONDE_WAARDE<0xf0?2:3;Terminal_invoer->resultaatZonderTeken=SECONDE_WAARDE&((1u<<(6-Terminal_invoer->langeWaardeZonderTeken))-1);Terminal_invoer->KLEINSTE_WAARDE=Terminal_invoer->langeWaardeZonderTeken==1?128:Terminal_invoer->langeWaardeZonderTeken==2?2048:65536;}else codepoint_451f2815(0xfffd);
    }caret_teken_WAARDE(1);
}
int Terminal_In_behandeling(void){return informatie_In_behandeling!=0;}
/* hoekwaarde INDEX: 1 좌상, 2 우상, 3 좌하, 4 우하. */
static int formaat_wijzigen_slepen=-1,vastgegrepenHoek,vastgegrepenX,vastgegrepenY,horizontaleBeginpositie,verticaleBeginpositie,beginbreedte,beginhoogte;
static int aangewezenVenster(int horizontalePositie,int Verticaal_functie) {
    for(int REEKS_WAARDE=invoer_AANTAL_8f7753a1-1;REEKS_WAARDE>=0;REEKS_WAARDE--){
        int id_WAARDE=order_WAARDE[REEKS_WAARDE];Terminal *Venster=&Windows_Lijst[id_WAARDE];
        if(horizontalePositie>=(int)Venster->x_coördinaat&&Verticaal_functie>=(int)Venster->Y_coördinaat&&
           horizontalePositie<(int)(Venster->x_coördinaat+Venster->breedte)&&Verticaal_functie<(int)(Venster->Y_coördinaat+Venster->hoogte_WAARDE))return id_WAARDE;
    }return -1;
}
static int zoekHoek(int id_WAARDE,int horizontalePositie,int Verticaal_functie) {
    if(id_WAARDE<0)return 0;Terminal *Venster=&Windows_Lijst[id_WAARDE];
    int links=horizontalePositie<(int)Venster->x_coördinaat+8,recht=horizontalePositie>=(int)(Venster->x_coördinaat+Venster->breedte)-8;
    int bovenzijde=Verticaal_functie<(int)Venster->Y_coördinaat+8,onderzijde=Verticaal_functie>=(int)(Venster->Y_coördinaat+Venster->hoogte_WAARDE)-8;
    return (links||recht)&&(bovenzijde||onderzijde)?1+recht+onderzijde*2:0;
}
static int scheidingsbalk_WAARDE(int WAARDE,int minimum,int maximum){return WAARDE<minimum?minimum:WAARDE>maximum?maximum:WAARDE;}
static void verplaatsen_formaat_wijzigen(int horizontalePositie,int Verticaal_functie) {
    Terminal *Venster=&Windows_Lijst[formaat_wijzigen_slepen];int links=horizontaleBeginpositie,bovenzijde=verticaleBeginpositie,recht=horizontaleBeginpositie+beginbreedte,onderzijde=verticaleBeginpositie+beginhoogte;
    if(vastgegrepenHoek==1||vastgegrepenHoek==3)links=scheidingsbalk_WAARDE(horizontaleBeginpositie+horizontalePositie-vastgegrepenX,0,recht-360);
    else recht=scheidingsbalk_WAARDE(horizontaleBeginpositie+beginbreedte+horizontalePositie-vastgegrepenX,links+360,bordschermbreedte());
    if(vastgegrepenHoek<=2)bovenzijde=scheidingsbalk_WAARDE(verticaleBeginpositie+Verticaal_functie-vastgegrepenY,34,onderzijde-216);
    else onderzijde=scheidingsbalk_WAARDE(verticaleBeginpositie+beginhoogte+Verticaal_functie-vastgegrepenY,bovenzijde+216,Bord_scherm_hoogte());
    unsigned KOLOMMEN=(recht-links-24)/8,RIJ_AANTAL=(onderzijde-bovenzijde-56)/16;
    if(Venster->KOLOMMEN!=KOLOMMEN||Venster->RIJ_AANTAL!=RIJ_AANTAL){
        Venster->werdInGrootteGewijzigd=1;Venster->KOLOMMEN=KOLOMMEN;Venster->RIJ_AANTAL=RIJ_AANTAL;
        if(Venster->KOLOM_functie>=KOLOMMEN)Venster->KOLOM_functie=KOLOMMEN-1;
        if(Venster->RIJ_functie>=Venster->bovensteVermelding+RIJ_AANTAL)Venster->bovensteVermelding=Venster->RIJ_functie-RIJ_AANTAL+1;
        unsigned capaciteitslimiet=Venster->bovensteVermelding;if(capaciteitslimiet>Geschiedenis_lijn_AANTAL-RIJ_AANTAL)capaciteitslimiet=Geschiedenis_lijn_AANTAL-RIJ_AANTAL;
        if(Venster->schuiven>capaciteitslimiet)Venster->schuiven=capaciteitslimiet;
    }
    int oudeHorizontalePositie=Venster->x_coördinaat,oudeVerticalePositie=Venster->Y_coördinaat,oudeBreedte=Venster->breedte,oudeLengte=Venster->hoogte_WAARDE;
    if(oudeHorizontalePositie==links&&oudeVerticalePositie==bovenzijde&&oudeBreedte==recht-links&&oudeLengte==onderzijde-bovenzijde)return;
    Venster->x_coördinaat=links;Venster->Y_coördinaat=bovenzijde;Venster->breedte=recht-links;Venster->hoogte_WAARDE=onderzijde-bovenzijde;
    tekenVensterranden(oudeHorizontalePositie,oudeVerticalePositie,oudeBreedte,oudeLengte,Venster);
}
void Terminal_wijzer(unsigned Volgende_item,int x_coördinaat,int Y_coördinaat){
    unsigned isIngedrukt=Volgende_item&~knoppen;knoppen=Volgende_item;
    if(!pc_Weergave){slepen_WAARDE=-1;formaat_wijzigen_slepen=-1;Bord_wijzer(x_coördinaat,Y_coördinaat,1);return;}
    if(!(Volgende_item&1)){slepen_WAARDE=-1;formaat_wijzigen_slepen=-1;}
    if(formaat_wijzigen_slepen>=0&&!Windows_Lijst[formaat_wijzigen_slepen].isNogActief)formaat_wijzigen_slepen=-1;
    if(slepen_WAARDE>=0&&!Windows_Lijst[slepen_WAARDE].isNogActief)slepen_WAARDE=-1;
    if(formaat_wijzigen_slepen>=0){
        verplaatsen_formaat_wijzigen(x_coördinaat,Y_coördinaat);Bord_wijzer(x_coördinaat,Y_coördinaat,vastgegrepenHoek==1||vastgegrepenHoek==4?2:3);return;
    }
    Bord_wijzer(x_coördinaat,Y_coördinaat,1);
    if(slepen_WAARDE>=0){
        Terminal *Venster=&Windows_Lijst[slepen_WAARDE];
        int oudeHorizontalePositie=Venster->x_coördinaat,oudeVerticalePositie=Venster->Y_coördinaat;
        Venster->x_coördinaat=scheidingsbalk_WAARDE(x_coördinaat-slepen_X,0,bordschermbreedte()-Venster->breedte);
        Venster->Y_coördinaat=scheidingsbalk_WAARDE(Y_coördinaat-slepen_Y,34,Bord_scherm_hoogte()-Venster->hoogte_WAARDE);
        if(oudeHorizontalePositie!=(int)Venster->x_coördinaat||oudeVerticalePositie!=(int)Venster->Y_coördinaat)tekenVensterranden(oudeHorizontalePositie,oudeVerticalePositie,Venster->breedte,Venster->hoogte_WAARDE,Venster);
        return;
    }
    extern int scherm_overlay(int,int,int);
    if(scherm_overlay(Focus,x_coördinaat,Y_coördinaat)){scherm_wijzer(Focus,isIngedrukt,x_coördinaat,Y_coördinaat);return;}
    int id_WAARDE=aangewezenVenster(x_coördinaat,Y_coördinaat),hoekwaarde=zoekHoek(id_WAARDE,x_coördinaat,Y_coördinaat);
    if(hoekwaarde)Bord_wijzer(x_coördinaat,Y_coördinaat,hoekwaarde==1||hoekwaarde==4?2:3);
    if(isIngedrukt&1){
        if(hoekwaarde){
            Terminal *Venster=&Windows_Lijst[id_WAARDE];formaat_wijzigen_slepen=id_WAARDE;vastgegrepenHoek=hoekwaarde;vastgegrepenX=x_coördinaat;vastgegrepenY=Y_coördinaat;
            horizontaleBeginpositie=Venster->x_coördinaat;verticaleBeginpositie=Venster->Y_coördinaat;beginbreedte=Venster->breedte;beginhoogte=Venster->hoogte_WAARDE;
            if(id_WAARDE!=Focus)brengNaarVoorgrond(id_WAARDE);return;
        }
        if(Y_coördinaat<32&&x_coördinaat>=6&&x_coördinaat<142){maken_invoer();return;}
        if(Y_coördinaat<32&&x_coördinaat>=154&&x_coördinaat<602){brengNaarVoorgrond((x_coördinaat-154)/112);return;}
        if(id_WAARDE>=0){
            Terminal *Venster=&Windows_Lijst[id_WAARDE];
            if(Y_coördinaat<(int)Venster->Y_coördinaat+30&&x_coördinaat>=(int)(Venster->x_coördinaat+Venster->breedte)-32){Sluiten_venster(id_WAARDE);return;}
            if(id_WAARDE!=Focus)brengNaarVoorgrond(id_WAARDE);
            if(Y_coördinaat<(int)Venster->Y_coördinaat+30){slepen_WAARDE=id_WAARDE;slepen_X=x_coördinaat-Venster->x_coördinaat;slepen_Y=Y_coördinaat-Venster->Y_coördinaat;}return;
        }
    }
    if(Focus>=0&&(isIngedrukt&(8|16))){Terminal_invoer=&Windows_Lijst[Focus];if(isIngedrukt&8){unsigned capaciteitslimiet=Terminal_invoer->bovensteVermelding;if(capaciteitslimiet>Geschiedenis_lijn_AANTAL-Terminal_invoer->RIJ_AANTAL)capaciteitslimiet=Geschiedenis_lijn_AANTAL-Terminal_invoer->RIJ_AANTAL;Terminal_invoer->schuiven=Terminal_invoer->schuiven+9>capaciteitslimiet?capaciteitslimiet:Terminal_invoer->schuiven+9;}else Terminal_invoer->schuiven=Terminal_invoer->schuiven<9?0:Terminal_invoer->schuiven-9;tekenOpnieuw();}
}
void terminalsneltoets(unsigned ingedrukteWaarde){if(ingedrukteWaarde==1)maken_invoer();if(ingedrukteWaarde==2&&invoer_AANTAL_8f7753a1)brengNaarVoorgrond(order_WAARDE[0]);if(ingedrukteWaarde==3)Sluiten_venster(Focus);}
machine_Word Bord_Terminal(machine_Word Actie){
    if(Actie==300){if(!Windows_Lijst[uitvoer].isNogActief)return maken_invoer();pc_Weergave=1;tekenOpnieuw();return 0;}
    if(Actie==0){Sluiten_venster(Focus);return 0;}if(Actie==1)return (uint32_t)maken_invoer();if(Actie==2)return Focus>=0;
    if(Actie==9){pc_Weergave=0;return 0;}if(Actie==7)return invoer_AANTAL_8f7753a1;if(Actie==10)return Focus+1;if(Actie==11)return uitvoer;
    if(Actie==13){Terminal *Venster=&Windows_Lijst[uitvoer];return Venster->isNogActief?(Venster->RIJ_AANTAL<<16)|Venster->KOLOMMEN:(19<<16)|68;}
    if(Actie==14){unsigned WAARDE=Windows_Lijst[uitvoer].werdInGrootteGewijzigd;Windows_Lijst[uitvoer].werdInGrootteGewijzigd=0;return WAARDE;}
    if(Actie==12){unsigned WAARDE=informatie_In_behandeling;informatie_In_behandeling=0;return WAARDE;}
    if(Actie>=20&&Actie<24)return Windows_Lijst[Actie-20].isNogActief;
    if(Actie>=100&&Actie<104){uitvoer=Actie-100;Terminal_invoer=&Windows_Lijst[uitvoer];return 0;}
    if(Actie>=200&&Actie<204){brengNaarVoorgrond(Actie-200);return 0;}
    if(Actie==3){tekenOpnieuw();return 0;}Terminal_invoer=&Windows_Lijst[uitvoer];if(!Terminal_invoer->isNogActief)return 0;
    if(Actie==4)wissen_Inhoud();if(Actie==5||Actie==6){unsigned Vorige_item=knoppen;Terminal_wijzer(Actie==5?8:16,0,0);knoppen=Vorige_item;}return 1;
}

extern __typeof__(Bord_Terminal) board_terminal __attribute__((alias("Bord_Terminal")));
extern __typeof__(Terminal_In_behandeling) terminal_pending __attribute__((alias("Terminal_In_behandeling")));
extern __typeof__(Terminal_byte) terminal_byte __attribute__((alias("Terminal_byte")));
extern __typeof__(Terminal_invoer_MODUS) terminal_input_mode __attribute__((alias("Terminal_invoer_MODUS")));
extern __typeof__(Terminal_symbool) terminal_glyph __attribute__((alias("Terminal_symbool")));
extern __typeof__(Terminal_wijzer) terminal_pointer __attribute__((alias("Terminal_wijzer")));
extern __typeof__(terminalsneltoets) terminal_hotkey __attribute__((alias("terminalsneltoets")));
