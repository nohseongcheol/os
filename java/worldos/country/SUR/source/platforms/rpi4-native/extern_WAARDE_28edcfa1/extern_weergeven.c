/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 Verbinden, 제한된 invoer_WAARDE tijdsduur_WAARDE, 비동기 e_mailen_WAARDE, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 scherm gegevens 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "extern_WAARDE_28edcfa1.h"
#include "cryptografie_steun.h"
#include "Profiel.h"
#include "../net_stack/net_stack.h"
#include "../machine/scherm_info.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(scherm_wachtwoord)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t leesBordmilliseconden(void);
extern uintptr_t Bord_Terminal(uintptr_t);
void extern_toets_kwaststreek(unsigned,int);
void initialiseren_extern_toets_kwaststreek(void);
void doorvoeren_extern_toets(void);
static int Luisteren_eindpunt=-1,peer_WAARDE=-1,fase_WAARDE,wordtGesloten;
static uintptr_t verbinding_TIJD,bijNieuweOntvangst;
static unsigned char invoer_WAARDE[8192],tekstuitvoer[4096],vraag_WAARDE[16];
static unsigned invoer_AANTAL,uitvoer_AANTAL,verzondenAantal;
static unsigned breedte,hoogte_WAARDE,pixel_formaat_wijzigen=4,big_endian_WAARDE,maximaleRoodwaarde=255,maximaleGroenwaarde=255,maximaleBlauwwaarde=255,rood_verplaatsen=16,groen_verplaatsen=8,blauw_verplaatsen;
static uint32_t Vorige_samenvatting[60*68];
static unsigned short gewijzigdeTegel[60*68];
static unsigned deel_AANTAL,deel_functie,aangevraagd_X,aangevraagd_Y,aangevraagdBereik,aangevraagd_hoogte;
static unsigned lees16Bits(const unsigned char *gegevens_functie){return(unsigned)gegevens_functie[0]*256+gegevens_functie[1];}
static uint32_t lees32Bits(const unsigned char *gegevens_functie){return(uint32_t)gegevens_functie[0]<<24|(uint32_t)gegevens_functie[1]<<16|(uint32_t)gegevens_functie[2]<<8|gegevens_functie[3];}
static void schrijven_16(unsigned char *gegevens_functie,unsigned WAARDE){gegevens_functie[0]=WAARDE>>8;gegevens_functie[1]=WAARDE;}
static void schrijven_32(unsigned char *gegevens_functie,uint32_t WAARDE){gegevens_functie[0]=WAARDE>>24;gegevens_functie[1]=WAARDE>>16;gegevens_functie[2]=WAARDE>>8;gegevens_functie[3]=WAARDE;}
static void Sluiten(void){if(peer_WAARDE>=0)Sluiten_net(peer_WAARDE);peer_WAARDE=-1;fase_WAARDE=0;invoer_AANTAL=uitvoer_AANTAL=verzondenAantal=0;deel_AANTAL=deel_functie=0;wordtGesloten=0;initialiseren_extern_toets_kwaststreek();bijNieuweOntvangst=leesBordmilliseconden()+500;}
static void geefWaardeUit(const void *gegevens,unsigned nummer){memcpy(tekstuitvoer,gegevens,nummer);uitvoer_AANTAL=nummer;verzondenAantal=0;}
static void gebruiken_WAARDE(unsigned nummer){invoer_AANTAL-=nummer;memmove(invoer_WAARDE,invoer_WAARDE+nummer,invoer_AANTAL);}
int controle_extern_weergeven(unsigned Actie){
    if(Actie==0){Sluiten();if(Luisteren_eindpunt>=0)Sluiten_net(Luisteren_eindpunt);Luisteren_eindpunt=-1;return 0;}
    if(Actie!=1)return Luisteren_eindpunt>=0;
    if(Luisteren_eindpunt>=0)return 0;
    int poort_WAARDE=maken_socket_eindpunt(1);if(poort_WAARDE<0)return poort_WAARDE;hergebruikSocketadres(poort_WAARDE);
    int resultaat=NET_BIND(poort_WAARDE,0,5900);if(!resultaat)resultaat=luisterOpNetwerk(poort_WAARDE);
    if(resultaat<0){Sluiten_net(poort_WAARDE);return resultaat;}Luisteren_eindpunt=poort_WAARDE;return 0;
}
static uint32_t deel_samenvatting(unsigned horizontalePositie,unsigned Verticaal_functie){
    uint32_t WAARDE=2166136261u;
    for(unsigned Y_coördinaat=Verticaal_functie;Y_coördinaat<Verticaal_functie+16&&Y_coördinaat<hoogte_WAARDE;Y_coördinaat++)for(unsigned x_coördinaat=horizontalePositie;x_coördinaat<horizontalePositie+32&&x_coördinaat<breedte;x_coördinaat++)WAARDE=(WAARDE^leesBordscherm(x_coördinaat,Y_coördinaat))*16777619u;
    return WAARDE;
}
static void scherm_aanvraag(const unsigned char *gegevens_functie){
    aangevraagd_X=lees16Bits(gegevens_functie+2);aangevraagd_Y=lees16Bits(gegevens_functie+4);aangevraagdBereik=lees16Bits(gegevens_functie+6);aangevraagd_hoogte=lees16Bits(gegevens_functie+8);
    if(aangevraagd_X>=breedte||aangevraagd_Y>=hoogte_WAARDE)aangevraagdBereik=aangevraagd_hoogte=0;
    if(aangevraagdBereik>breedte-aangevraagd_X&&aangevraagd_X<breedte)aangevraagdBereik=breedte-aangevraagd_X;
    if(aangevraagd_hoogte>hoogte_WAARDE-aangevraagd_Y&&aangevraagd_Y<hoogte_WAARDE)aangevraagd_hoogte=hoogte_WAARDE-aangevraagd_Y;
    deel_AANTAL=deel_functie=0;
    if(aangevraagdBereik&&aangevraagd_hoogte)for(unsigned Y_coördinaat=aangevraagd_Y/16;Y_coördinaat<=(aangevraagd_Y+aangevraagd_hoogte-1)/16;Y_coördinaat++)for(unsigned x_coördinaat=aangevraagd_X/32;x_coördinaat<=(aangevraagd_X+aangevraagdBereik-1)/32;x_coördinaat++){
        unsigned plaatsingsindex=Y_coördinaat*60+x_coördinaat;uint32_t samenvatting_WAARDE=deel_samenvatting(x_coördinaat*32,Y_coördinaat*16);
        if(!gegevens_functie[1]||Vorige_samenvatting[plaatsingsindex]!=samenvatting_WAARDE)gewijzigdeTegel[deel_AANTAL++]=plaatsingsindex;
    }
    tekstuitvoer[0]=tekstuitvoer[1]=0;schrijven_16(tekstuitvoer+2,deel_AANTAL);uitvoer_AANTAL=4;verzondenAantal=0;
}
static void e_mailen_deel(void){
    unsigned plaatsingsindex=gewijzigdeTegel[deel_functie++],horizontalePositie=(plaatsingsindex%60)*32,Verticaal_functie=(plaatsingsindex/60)*16;
    unsigned beëindigen_X=horizontalePositie+32,beëindigen_Y=Verticaal_functie+16;if(beëindigen_X>breedte)beëindigen_X=breedte;if(beëindigen_Y>hoogte_WAARDE)beëindigen_Y=hoogte_WAARDE;
    /* deelwaarde 타일 aanvraag 뒤에도 restNaDeling 화소를 보낸 것으로 처리하지 않는다. */
    int alleWaarden=horizontalePositie>=aangevraagd_X&&Verticaal_functie>=aangevraagd_Y&&beëindigen_X<=aangevraagd_X+aangevraagdBereik&&beëindigen_Y<=aangevraagd_Y+aangevraagd_hoogte;
    if(alleWaarden)Vorige_samenvatting[plaatsingsindex]=deel_samenvatting(horizontalePositie,Verticaal_functie);
    if(horizontalePositie<aangevraagd_X)horizontalePositie=aangevraagd_X;if(Verticaal_functie<aangevraagd_Y)Verticaal_functie=aangevraagd_Y;
    if(beëindigen_X>aangevraagd_X+aangevraagdBereik)beëindigen_X=aangevraagd_X+aangevraagdBereik;if(beëindigen_Y>aangevraagd_Y+aangevraagd_hoogte)beëindigen_Y=aangevraagd_Y+aangevraagd_hoogte;
    schrijven_16(tekstuitvoer,horizontalePositie);schrijven_16(tekstuitvoer+2,Verticaal_functie);schrijven_16(tekstuitvoer+4,beëindigen_X-horizontalePositie);schrijven_16(tekstuitvoer+6,beëindigen_Y-Verticaal_functie);schrijven_32(tekstuitvoer+8,0);
    uitvoer_AANTAL=12;verzondenAantal=0;
    for(unsigned Y_coördinaat=Verticaal_functie;Y_coördinaat<beëindigen_Y;Y_coördinaat++)for(unsigned x_coördinaat=horizontalePositie;x_coördinaat<beëindigen_X;x_coördinaat++){
        uint32_t kleur=leesBordscherm(x_coördinaat,Y_coördinaat),WAARDE=(((kleur>>16)&255)*maximaleRoodwaarde/255)<<rood_verplaatsen|
            (((kleur>>8)&255)*maximaleGroenwaarde/255)<<groen_verplaatsen|((kleur&255)*maximaleBlauwwaarde/255)<<blauw_verplaatsen;
        for(unsigned rangindex=0;rangindex<pixel_formaat_wijzigen;rangindex++)tekstuitvoer[uitvoer_AANTAL++]=WAARDE>>(8*(big_endian_WAARDE?pixel_formaat_wijzigen-1-rangindex:rangindex));
    }
}
void inspecteerSchermOpAfstand(void){
    if(Luisteren_eindpunt<0)return;
    if(peer_WAARDE<0){if(leesBordmilliseconden()<bijNieuweOntvangst)return;peer_WAARDE=NET_accepteren(Luisteren_eindpunt);if(peer_WAARDE<0)return;
        verbinding_TIJD=leesBordmilliseconden();fase_WAARDE=1;geefWaardeUit("RFB 003.008\n",12);memset(Vorige_samenvatting,0,sizeof(Vorige_samenvatting));
        pixel_formaat_wijzigen=4;big_endian_WAARDE=0;maximaleRoodwaarde=maximaleGroenwaarde=maximaleBlauwwaarde=255;rood_verplaatsen=16;groen_verplaatsen=8;blauw_verplaatsen=0;}
    if(fase_WAARDE<5&&leesBordmilliseconden()-verbinding_TIJD>15000){Sluiten();return;}
    if(uitvoer_AANTAL){int nummer=NET_schrijven(peer_WAARDE,tekstuitvoer+verzondenAantal,uitvoer_AANTAL-verzondenAantal);if(nummer>0){verzondenAantal+=nummer;if(verzondenAantal==uitvoer_AANTAL)uitvoer_AANTAL=verzondenAantal=0;}else if(nummer!=-11){Sluiten();return;}}
    if(!uitvoer_AANTAL&&wordtGesloten){Sluiten();return;}
    if(!uitvoer_AANTAL&&deel_functie<deel_AANTAL)e_mailen_deel();
    if(invoer_AANTAL==sizeof(invoer_WAARDE)){Sluiten();return;}
    int OPBRENGST_AANTAL=leesNetwerk(peer_WAARDE,invoer_WAARDE+invoer_AANTAL,sizeof(invoer_WAARDE)-invoer_AANTAL);
    if(OPBRENGST_AANTAL==0||(OPBRENGST_AANTAL<0&&OPBRENGST_AANTAL!=-11)){Sluiten();return;}if(OPBRENGST_AANTAL>0)invoer_AANTAL+=OPBRENGST_AANTAL;
    if(uitvoer_AANTAL||deel_functie<deel_AANTAL)return;
    if(fase_WAARDE==1&&invoer_AANTAL>=12){if(memcmp(invoer_WAARDE,"RFB 003.008\n",12)){Sluiten();return;}gebruiken_WAARDE(12);const unsigned char verificatiemethode[]={1,2};geefWaardeUit(verificatiemethode,2);fase_WAARDE=2;return;}
    if(fase_WAARDE==2&&invoer_AANTAL){if(invoer_WAARDE[0]!=2||extern_willekeurig(vraag_WAARDE,16)){Sluiten();return;}gebruiken_WAARDE(1);geefWaardeUit(vraag_WAARDE,16);fase_WAARDE=3;return;}
    if(fase_WAARDE==3&&invoer_AANTAL>=16){unsigned char sleutelgegevens[8],juistAntwoord[16];br_des_ct_cbcenc_keys wachtwoord_WAARDE;
        for(unsigned rangindex=0;rangindex<8;rangindex++){unsigned WAARDE=scherm_wachtwoord[rangindex],isOmgekeerd=0;for(unsigned internVolgnummer=0;internVolgnummer<8;internVolgnummer++){isOmgekeerd=(isOmgekeerd<<1)|(WAARDE&1);WAARDE>>=1;}sleutelgegevens[rangindex]=isOmgekeerd;}
        br_des_ct_cbcenc_init(&wachtwoord_WAARDE,sleutelgegevens,8);memcpy(juistAntwoord,vraag_WAARDE,16);
        for(unsigned rangindex=0;rangindex<16;rangindex+=8){unsigned char vector_WAARDE[8]={0};br_des_ct_cbcenc_run(&wachtwoord_WAARDE,vector_WAARDE,juistAntwoord+rangindex,8);memset(vector_WAARDE,0,8);}
        unsigned verschil=0;for(unsigned rangindex=0;rangindex<16;rangindex++)verschil|=juistAntwoord[rangindex]^invoer_WAARDE[rangindex];gebruiken_WAARDE(16);memset(&wachtwoord_WAARDE,0,sizeof(wachtwoord_WAARDE));memset(sleutelgegevens,0,8);memset(juistAntwoord,0,16);memset(vraag_WAARDE,0,16);
        schrijven_32(tekstuitvoer,verschil?1:0);uitvoer_AANTAL=4;verzondenAantal=0;
        if(verschil){schrijven_32(tekstuitvoer+4,19);memcpy(tekstuitvoer+8,"Authentication fail",19);uitvoer_AANTAL=27;wordtGesloten=1;}else fase_WAARDE=4;return;}
    if(fase_WAARDE==4&&invoer_AANTAL){gebruiken_WAARDE(1);breedte=bordschermbreedte();hoogte_WAARDE=Bord_scherm_hoogte();if(!breedte||!hoogte_WAARDE||breedte>1920||hoogte_WAARDE>1080){Sluiten();return;}
        if(!Bord_Terminal(7)){const unsigned char Gebeurtenis[]={30,2,1,0,0,0,0};feed_extern_invoer(Gebeurtenis,7);}
        memset(tekstuitvoer,0,40);schrijven_16(tekstuitvoer,breedte);schrijven_16(tekstuitvoer+2,hoogte_WAARDE);tekstuitvoer[4]=32;tekstuitvoer[5]=24;tekstuitvoer[7]=1;
        schrijven_16(tekstuitvoer+8,255);schrijven_16(tekstuitvoer+10,255);schrijven_16(tekstuitvoer+12,255);tekstuitvoer[14]=16;tekstuitvoer[15]=8;
        const char *Naam="jkoros native";schrijven_32(tekstuitvoer+20,strlen(Naam));memcpy(tekstuitvoer+24,Naam,strlen(Naam));uitvoer_AANTAL=24+strlen(Naam);verzondenAantal=0;fase_WAARDE=5;return;}
    if(fase_WAARDE!=5||!invoer_AANTAL)return;
    unsigned TYPE_gebied=invoer_WAARDE[0],benodigdeWaarde=TYPE_gebied==0?20:TYPE_gebied==2?4:TYPE_gebied==3?10:TYPE_gebied==4?8:TYPE_gebied==5?6:TYPE_gebied==6?8:0;
    if(!benodigdeWaarde){Sluiten();return;}if(invoer_AANTAL<benodigdeWaarde)return;
    if(TYPE_gebied==2){unsigned nummer=lees16Bits(invoer_WAARDE+2);if(nummer>128){Sluiten();return;}benodigdeWaarde+=nummer*4;}
    if(TYPE_gebied==6){unsigned nummer=lees32Bits(invoer_WAARDE+4);if(nummer>4096){Sluiten();return;}benodigdeWaarde+=nummer;}
    if(invoer_AANTAL<benodigdeWaarde)return;
    if(TYPE_gebied==0){unsigned bit_WAARDE=invoer_WAARDE[4],maximumVanRoodkanaal=lees16Bits(invoer_WAARDE+8),seconde=lees16Bits(invoer_WAARDE+10),maximumVanBlauwkanaal=lees16Bits(invoer_WAARDE+12),rood_Kanaal_verplaatsen=invoer_WAARDE[14],groen_Kanaal_verplaatsen=invoer_WAARDE[15],blauw_Kanaal_verplaatsen=invoer_WAARDE[16];
        if((bit_WAARDE!=16&&bit_WAARDE!=32)||!invoer_WAARDE[7]||invoer_WAARDE[6]>1||!maximumVanRoodkanaal||!seconde||!maximumVanBlauwkanaal||maximumVanRoodkanaal>255||seconde>255||maximumVanBlauwkanaal>255||rood_Kanaal_verplaatsen>24||groen_Kanaal_verplaatsen>24||blauw_Kanaal_verplaatsen>24||
           ((uint64_t)maximumVanRoodkanaal<<rood_Kanaal_verplaatsen)>((1ull<<bit_WAARDE)-1)||((uint64_t)seconde<<groen_Kanaal_verplaatsen)>((1ull<<bit_WAARDE)-1)||((uint64_t)maximumVanBlauwkanaal<<blauw_Kanaal_verplaatsen)>((1ull<<bit_WAARDE)-1)){Sluiten();return;}
        pixel_formaat_wijzigen=bit_WAARDE/8;big_endian_WAARDE=invoer_WAARDE[6];maximaleRoodwaarde=maximumVanRoodkanaal;maximaleGroenwaarde=seconde;maximaleBlauwwaarde=maximumVanBlauwkanaal;rood_verplaatsen=rood_Kanaal_verplaatsen;groen_verplaatsen=groen_Kanaal_verplaatsen;blauw_verplaatsen=blauw_Kanaal_verplaatsen;memset(Vorige_samenvatting,0,sizeof(Vorige_samenvatting));
    }else if(TYPE_gebied==3)scherm_aanvraag(invoer_WAARDE);
    else if(TYPE_gebied==4)extern_toets_kwaststreek(lees32Bits(invoer_WAARDE+4),invoer_WAARDE[1]!=0);
    else if(TYPE_gebied==5){unsigned x_coördinaat=lees16Bits(invoer_WAARDE+2),Y_coördinaat=lees16Bits(invoer_WAARDE+4);if(x_coördinaat>=breedte)x_coördinaat=breedte-1;if(Y_coördinaat>=hoogte_WAARDE)Y_coördinaat=hoogte_WAARDE-1;
        if(invoer_WAARDE[1])doorvoeren_extern_toets();
        unsigned char Gebeurtenis[]={30,1,invoer_WAARDE[1],x_coördinaat&255,x_coördinaat>>8,Y_coördinaat&255,Y_coördinaat>>8};feed_extern_invoer(Gebeurtenis,sizeof(Gebeurtenis));}
    gebruiken_WAARDE(benodigdeWaarde);
}
