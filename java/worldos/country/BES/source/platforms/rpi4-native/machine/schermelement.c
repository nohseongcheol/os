#include "../naamgeving/koppelnamenVanMachinecode.h"
#include "scherm_info.h"
/* Small native peer layer for the explicitly supported Swing subset. */
#include <stdint.h>
#include <stddef.h>
extern uintptr_t Bord_pixel(uintptr_t,uintptr_t,uintptr_t),Bord_Terminal(uintptr_t);
extern void Terminal_symbool(unsigned,unsigned,unsigned,unsigned,unsigned);
extern void *memset(void *,int,size_t);
typedef struct { int gebied_WAARDE,bovenliggend,x_coördinaat,Y_coördinaat,aangevraagdeBreedte,aangevraagd_hoogte_WAARDE,wordtGetoond,handmatig_Indeling,Indeling_Policy;unsigned tekst[128],tijdsduur_WAARDE; } widget_Status;
static widget_Status knopen[4][32];
static int Prioriteit[4],gebeurtenis_Lijst[4][16];static unsigned eersteVermelding[4],invoer_AANTAL_8f7753a1[4],resultaatZonderTeken[4],langeWaardeZonderTeken[4];
static void Gebeurtenis(int eigenaar_object,int WAARDE){if(invoer_AANTAL_8f7753a1[eigenaar_object]<16){gebeurtenis_Lijst[eigenaar_object][(eersteVermelding[eigenaar_object]+invoer_AANTAL_8f7753a1[eigenaar_object])%16]=WAARDE;invoer_AANTAL_8f7753a1[eigenaar_object]++;}}
static widget_Status *element_WAARDE(int eigenaar_object,int id_WAARDE){return eigenaar_object>=0&&eigenaar_object<4&&id_WAARDE>0&&id_WAARDE<=32&&knopen[eigenaar_object][id_WAARDE-1].gebied_WAARDE?&knopen[eigenaar_object][id_WAARDE-1]:0;}
static void rechthoekigGebied(int x_coördinaat,int Y_coördinaat,int aangevraagdeBreedte,int aangevraagd_hoogte_WAARDE,unsigned pixelkleur){Bord_rechthoek_vullen(x_coördinaat,Y_coördinaat,aangevraagdeBreedte,aangevraagd_hoogte_WAARDE,pixelkleur);}
int schermZichtbaar(int eigenaar_object){if(eigenaar_object<0||eigenaar_object>=4)return 0;for(int rangindex=0;rangindex<32;rangindex++)if(knopen[eigenaar_object][rangindex].gebied_WAARDE==1&&knopen[eigenaar_object][rangindex].wordtGetoond)return 1;return 0;}
void initialiseren_scherm(int eigenaar_object){memset(knopen[eigenaar_object],0,sizeof(knopen[eigenaar_object]));invoer_AANTAL_8f7753a1[eigenaar_object]=eersteVermelding[eigenaar_object]=Prioriteit[eigenaar_object]=langeWaardeZonderTeken[eigenaar_object]=0;}
static void positie(int eigenaar_object,widget_Status *aangevraagdeBreedte,int *x_coördinaat,int *Y_coördinaat){*x_coördinaat=aangevraagdeBreedte->x_coördinaat;*Y_coördinaat=aangevraagdeBreedte->Y_coördinaat;int gegevens_functie=aangevraagdeBreedte->bovenliggend;for(int item_AANTAL=0;gegevens_functie&&item_AANTAL<32;item_AANTAL++){widget_Status *bovenzijde=element_WAARDE(eigenaar_object,gegevens_functie);if(!bovenzijde)break;*x_coördinaat+=bovenzijde->x_coördinaat;*Y_coördinaat+=bovenzijde->Y_coördinaat+(bovenzijde->gebied_WAARDE==1?30:0);gegevens_functie=bovenzijde->bovenliggend;}}
static int wordtWeergegeven(int eigenaar_object,widget_Status *aangevraagdeBreedte){for(int item_AANTAL=0;item_AANTAL<32;item_AANTAL++){if(!aangevraagdeBreedte->wordtGetoond)return 0;if(aangevraagdeBreedte->gebied_WAARDE==1)return 1;aangevraagdeBreedte=element_WAARDE(eigenaar_object,aangevraagdeBreedte->bovenliggend);if(!aangevraagdeBreedte)return 0;}return 0;}
static void tekst(int x_coördinaat,int Y_coördinaat,widget_Status *aangevraagdeBreedte,int maximaleGegevens,unsigned pixelkleur,unsigned achtergrondkleur){int actueel_functie=0;for(unsigned rangindex=0;rangindex<aangevraagdeBreedte->tijdsduur_WAARDE;rangindex++){unsigned tekencodering=aangevraagdeBreedte->tekst[rangindex],breedte=tekencodering>=256?16:8;if(actueel_functie+(int)breedte>maximaleGegevens)break;Terminal_symbool(x_coördinaat+actueel_functie,Y_coördinaat,tekencodering,pixelkleur,achtergrondkleur);actueel_functie+=breedte;}}
void tekenSchermOpnieuw(int eigenaar_object){
    if(!schermZichtbaar(eigenaar_object))return;
    for(int verwerking_order=1;verwerking_order<=5;verwerking_order++)for(int rangindex=0;rangindex<32;rangindex++){
        widget_Status *aangevraagdeBreedte=&knopen[eigenaar_object][rangindex];if(aangevraagdeBreedte->gebied_WAARDE!=verwerking_order||!wordtWeergegeven(eigenaar_object,aangevraagdeBreedte))continue;int x_coördinaat,Y_coördinaat;positie(eigenaar_object,aangevraagdeBreedte,&x_coördinaat,&Y_coördinaat);
        if(verwerking_order==1){rechthoekigGebied(x_coördinaat,Y_coördinaat,aangevraagdeBreedte->aangevraagdeBreedte,aangevraagdeBreedte->aangevraagd_hoogte_WAARDE,0xeee9e0);rechthoekigGebied(x_coördinaat,Y_coördinaat,aangevraagdeBreedte->aangevraagdeBreedte,30,0x905020);tekst(x_coördinaat+10,Y_coördinaat+7,aangevraagdeBreedte,aangevraagdeBreedte->aangevraagdeBreedte-50,0xffffff,0x905020);rechthoekigGebied(x_coördinaat+aangevraagdeBreedte->aangevraagdeBreedte-28,Y_coördinaat+4,24,22,0x5555b8);Terminal_symbool(x_coördinaat+aangevraagdeBreedte->aangevraagdeBreedte-20,Y_coördinaat+7,'X',0xffffff,0x5555b8);}
        if(verwerking_order==2)rechthoekigGebied(x_coördinaat,Y_coördinaat,aangevraagdeBreedte->aangevraagdeBreedte,aangevraagdeBreedte->aangevraagd_hoogte_WAARDE,0xeee9e0);
        if(verwerking_order>=3){unsigned achtergrondkleur=verwerking_order==4?0xc0ab86:verwerking_order==5?0xffffff:0xeee9e0;if(verwerking_order!=3)rechthoekigGebied(x_coördinaat,Y_coördinaat,aangevraagdeBreedte->aangevraagdeBreedte,aangevraagdeBreedte->aangevraagd_hoogte_WAARDE,achtergrondkleur);tekst(x_coördinaat+4,Y_coördinaat+4,aangevraagdeBreedte,aangevraagdeBreedte->aangevraagdeBreedte-8,0x201a15,achtergrondkleur);if(verwerking_order==5&&Prioriteit[eigenaar_object]==rangindex+1)rechthoekigGebied(x_coördinaat,Y_coördinaat+aangevraagdeBreedte->aangevraagd_hoogte_WAARDE-2,aangevraagdeBreedte->aangevraagdeBreedte,2,0x905020);}
    }
}
int scherm_overlay(int eigenaar_object,int x_coördinaat,int Y_coördinaat){
    if(!schermZichtbaar(eigenaar_object))return 0;
    for(int rangindex=0;rangindex<32;rangindex++){
        widget_Status *Venster=&knopen[eigenaar_object][rangindex];
        if(Venster->gebied_WAARDE==1&&Venster->wordtGetoond&&x_coördinaat>=Venster->x_coördinaat&&Y_coördinaat>=Venster->Y_coördinaat&&
           x_coördinaat<Venster->x_coördinaat+Venster->aangevraagdeBreedte&&Y_coördinaat<Venster->Y_coördinaat+Venster->aangevraagd_hoogte_WAARDE)return 1;
    }return 0;
}
int scherm_wijzer(int eigenaar_object,unsigned isIngedrukt,int x_coördinaat,int Y_coördinaat){
    if(!schermZichtbaar(eigenaar_object))return 0;
    if(isIngedrukt&1)for(int rangindex=31;rangindex>=0;rangindex--){widget_Status *aangevraagdeBreedte=&knopen[eigenaar_object][rangindex];if(!aangevraagdeBreedte->gebied_WAARDE||!wordtWeergegeven(eigenaar_object,aangevraagdeBreedte))continue;int venster_X,venster_Y;positie(eigenaar_object,aangevraagdeBreedte,&venster_X,&venster_Y);
        if(x_coördinaat<venster_X||Y_coördinaat<venster_Y||x_coördinaat>=venster_X+aangevraagdeBreedte->aangevraagdeBreedte||Y_coördinaat>=venster_Y+aangevraagdeBreedte->aangevraagd_hoogte_WAARDE)continue;
        if(aangevraagdeBreedte->gebied_WAARDE==1&&Y_coördinaat<venster_Y+30&&x_coördinaat>=venster_X+aangevraagdeBreedte->aangevraagdeBreedte-28){if(aangevraagdeBreedte->Indeling_Policy!=0)aangevraagdeBreedte->wordtGetoond=0;Gebeurtenis(eigenaar_object,0x10000+rangindex+1);Bord_Terminal(3);return 1;}
        if(aangevraagdeBreedte->gebied_WAARDE==4){Gebeurtenis(eigenaar_object,rangindex+1);return 1;}if(aangevraagdeBreedte->gebied_WAARDE==5){Prioriteit[eigenaar_object]=rangindex+1;Bord_Terminal(3);return 1;}
        if(aangevraagdeBreedte->gebied_WAARDE==1)return 1;
    }return 0;
}
void drukOpScherm(int eigenaar_object,unsigned SECONDE_WAARDE){
    widget_Status *aangevraagdeBreedte=element_WAARDE(eigenaar_object,Prioriteit[eigenaar_object]);if(!aangevraagdeBreedte||aangevraagdeBreedte->gebied_WAARDE!=5)return;
    if(SECONDE_WAARDE==13||SECONDE_WAARDE==10){Gebeurtenis(eigenaar_object,Prioriteit[eigenaar_object]);return;}
    if(SECONDE_WAARDE==8||SECONDE_WAARDE==127){if(aangevraagdeBreedte->tijdsduur_WAARDE)aangevraagdeBreedte->tijdsduur_WAARDE--;langeWaardeZonderTeken[eigenaar_object]=0;}
    else{
        unsigned tekencodering=SECONDE_WAARDE;
        if(langeWaardeZonderTeken[eigenaar_object]){if((SECONDE_WAARDE&192)!=128){langeWaardeZonderTeken[eigenaar_object]=0;return;}resultaatZonderTeken[eigenaar_object]=(resultaatZonderTeken[eigenaar_object]<<6)|(SECONDE_WAARDE&63);if(--langeWaardeZonderTeken[eigenaar_object])return;tekencodering=resultaatZonderTeken[eigenaar_object];}
        else if(SECONDE_WAARDE>=0xc2&&SECONDE_WAARDE<=0xf4){langeWaardeZonderTeken[eigenaar_object]=SECONDE_WAARDE<0xe0?1:SECONDE_WAARDE<0xf0?2:3;resultaatZonderTeken[eigenaar_object]=SECONDE_WAARDE&((1u<<(6-langeWaardeZonderTeken[eigenaar_object]))-1);return;}
        else if(SECONDE_WAARDE<32||SECONDE_WAARDE>=128)return;
        if(tekencodering>0x10ffff||(tekencodering>=0xd800&&tekencodering<=0xdfff))return;if(aangevraagdeBreedte->tijdsduur_WAARDE<127)aangevraagdeBreedte->tekst[aangevraagdeBreedte->tijdsduur_WAARDE++]=tekencodering;
    }
    Bord_Terminal(3);
}
int roepSchermAan(int eigenaar_object,unsigned Actie,int id_WAARDE,int eersteWaarde,int SECONDE_WAARDE,int codepoint,int doel_gegevens){
    if(eigenaar_object<0||eigenaar_object>=4)return -22;widget_Status *aangevraagdeBreedte=element_WAARDE(eigenaar_object,id_WAARDE);
    if(Actie==0){if(id_WAARDE<1||id_WAARDE>5)return -22;for(int rangindex=0;rangindex<32;rangindex++)if(knopen[eigenaar_object][rangindex].gebied_WAARDE==0){aangevraagdeBreedte=&knopen[eigenaar_object][rangindex];memset(aangevraagdeBreedte,0,sizeof(*aangevraagdeBreedte));aangevraagdeBreedte->gebied_WAARDE=id_WAARDE;aangevraagdeBreedte->wordtGetoond=id_WAARDE!=1;aangevraagdeBreedte->aangevraagdeBreedte=id_WAARDE==1?380:220;aangevraagdeBreedte->aangevraagd_hoogte_WAARDE=id_WAARDE==1?240:28;aangevraagdeBreedte->Indeling_Policy=1;aangevraagdeBreedte->x_coördinaat=id_WAARDE==1?130:16;aangevraagdeBreedte->Y_coördinaat=id_WAARDE==1?110:16;return rangindex+1;}return -28;}
    if(Actie==5){if(!invoer_AANTAL_8f7753a1[eigenaar_object])return 0;int teruggegevenWaarde=gebeurtenis_Lijst[eigenaar_object][eersteVermelding[eigenaar_object]];eersteVermelding[eigenaar_object]=(eersteVermelding[eigenaar_object]+1)%16;invoer_AANTAL_8f7753a1[eigenaar_object]--;return teruggegevenWaarde;}
    if(Actie==6)return schermZichtbaar(eigenaar_object);
    if(!aangevraagdeBreedte)return -9;
    int werdGetoond=wordtWeergegeven(eigenaar_object,aangevraagdeBreedte);
    if(Actie==1){int achtergrondbreedte=bordschermbreedte(),Achtergrond_hoogte=Bord_scherm_hoogte();if(eersteWaarde<0||SECONDE_WAARDE<0||codepoint<1||doel_gegevens<1||eersteWaarde>achtergrondbreedte||SECONDE_WAARDE>Achtergrond_hoogte||codepoint>achtergrondbreedte-eersteWaarde||doel_gegevens>Achtergrond_hoogte-SECONDE_WAARDE)return -22;aangevraagdeBreedte->x_coördinaat=eersteWaarde;aangevraagdeBreedte->Y_coördinaat=SECONDE_WAARDE;aangevraagdeBreedte->aangevraagdeBreedte=codepoint;aangevraagdeBreedte->aangevraagd_hoogte_WAARDE=doel_gegevens;aangevraagdeBreedte->handmatig_Indeling=1;}
    else if(Actie==2){widget_Status *onderliggend=element_WAARDE(eigenaar_object,eersteWaarde);if(!onderliggend||onderliggend==aangevraagdeBreedte||onderliggend->gebied_WAARDE==1)return -22;int gegevens_functie=id_WAARDE;for(int nestingsdiepte=0;gegevens_functie&&nestingsdiepte<32;nestingsdiepte++){if(gegevens_functie==eersteWaarde)return -22;widget_Status *bovenzijde=element_WAARDE(eigenaar_object,gegevens_functie);gegevens_functie=bovenzijde?bovenzijde->bovenliggend:0;}onderliggend->bovenliggend=id_WAARDE;if(!onderliggend->handmatig_Indeling){int nevengeschikteElementen=0;for(int rangindex=0;rangindex<32;rangindex++)if(&knopen[eigenaar_object][rangindex]!=onderliggend&&knopen[eigenaar_object][rangindex].bovenliggend==id_WAARDE)nevengeschikteElementen++;onderliggend->Y_coördinaat=16+nevengeschikteElementen*36;}}
    else if(Actie==3)aangevraagdeBreedte->wordtGetoond=eersteWaarde!=0;
    else if(Actie==4)aangevraagdeBreedte->wordtGetoond=0;
    else if(Actie==7)aangevraagdeBreedte->Indeling_Policy=eersteWaarde;
    else if(Actie==8)return aangevraagdeBreedte->tijdsduur_WAARDE;
    else if(Actie==9)return eersteWaarde>=0&&(unsigned)eersteWaarde<aangevraagdeBreedte->tijdsduur_WAARDE?aangevraagdeBreedte->tekst[eersteWaarde]:-22;
    else return -22;
    if(werdGetoond||wordtWeergegeven(eigenaar_object,aangevraagdeBreedte))Bord_Terminal(3);return 0;
}
int scherm_sms(int eigenaar_object,int id_WAARDE,const uint32_t *gegevens,unsigned item_AANTAL){widget_Status *aangevraagdeBreedte=element_WAARDE(eigenaar_object,id_WAARDE);if(!aangevraagdeBreedte)return -9;if(item_AANTAL>127)return -22;for(unsigned rangindex=0;rangindex<item_AANTAL;rangindex++){unsigned tekencodering=gegevens[rangindex];if(tekencodering>0x10ffff||(tekencodering>=0xd800&&tekencodering<=0xdfff))return -22;}for(unsigned rangindex=0;rangindex<item_AANTAL;rangindex++)aangevraagdeBreedte->tekst[rangindex]=gegevens[rangindex];aangevraagdeBreedte->tijdsduur_WAARDE=item_AANTAL;if(wordtWeergegeven(eigenaar_object,aangevraagdeBreedte))Bord_Terminal(3);return 0;}

extern __typeof__(initialiseren_scherm) gui_reset __attribute__((alias("initialiseren_scherm")));
extern __typeof__(scherm_sms) gui_text __attribute__((alias("scherm_sms")));
extern __typeof__(scherm_wijzer) gui_pointer __attribute__((alias("scherm_wijzer")));
extern __typeof__(drukOpScherm) gui_key __attribute__((alias("drukOpScherm")));
extern __typeof__(tekenSchermOpnieuw) gui_redraw __attribute__((alias("tekenSchermOpnieuw")));
extern __typeof__(schermZichtbaar) gui_visible __attribute__((alias("schermZichtbaar")));
extern __typeof__(roepSchermAan) gui_call __attribute__((alias("roepSchermAan")));
