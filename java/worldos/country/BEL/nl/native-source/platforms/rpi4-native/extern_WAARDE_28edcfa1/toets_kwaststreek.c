#include "extern_WAARDE_28edcfa1.h"
#include <string.h>
#include "tabelVoorTweedeligeToetsenbordindeling.h"
static unsigned controle_WAARDE,SHIFT_toets,HangulTekst;
typedef struct {unsigned eersteElement,midden,einde;} samenstelling_Status;
static samenstelling_Status samenstelling_WAARDE,LOG_RECORD[16];
static unsigned LOG_AANTAL;
void doorvoeren_extern_toets(void){memset(&samenstelling_WAARDE,0,sizeof(samenstelling_WAARDE));LOG_AANTAL=0;}
void initialiseren_extern_toets_kwaststreek(void){controle_WAARDE=SHIFT_toets=HangulTekst=0;doorvoeren_extern_toets();}
static void voegTekstIn(unsigned WAARDE){
    unsigned char tekst[4];unsigned nummer;
    if(WAARDE<128){tekst[0]=WAARDE;nummer=1;}else if(WAARDE<2048){tekst[0]=0xc0|(WAARDE>>6);tekst[1]=0x80|(WAARDE&63);nummer=2;}
    else if(WAARDE<65536){tekst[0]=0xe0|(WAARDE>>12);tekst[1]=0x80|((WAARDE>>6)&63);tekst[2]=0x80|(WAARDE&63);nummer=3;}
    else{tekst[0]=0xf0|(WAARDE>>18);tekst[1]=0x80|((WAARDE>>12)&63);tekst[2]=0x80|((WAARDE>>6)&63);tekst[3]=0x80|(WAARDE&63);nummer=4;}
    feed_extern_invoer(tekst,nummer);
}
static int Zoeken_invoer(const unsigned *invoer_Lijst_f07b3200,unsigned nummer,unsigned WAARDE){for(unsigned rangindex=0;rangindex<nummer;rangindex++)if(invoer_Lijst_f07b3200[rangindex]==WAARDE)return rangindex;return -1;}
static unsigned Zoeken_duplicaat(const unsigned opzoektabel[][3],unsigned nummer,unsigned eersteOperand,unsigned SECONDE_operand){for(unsigned rangindex=0;rangindex<nummer;rangindex++)if(opzoektabel[rangindex][0]==eersteOperand&&opzoektabel[rangindex][1]==SECONDE_operand)return opzoektabel[rangindex][2];return 0;}
static unsigned samengesteldeTekst(void){
    if(samenstelling_WAARDE.eersteElement&&samenstelling_WAARDE.midden)return 0xac00+(Zoeken_invoer(tabelMetInitiëleJamo,19,samenstelling_WAARDE.eersteElement)*21+Zoeken_invoer(tabelMetMedialeJamo,21,samenstelling_WAARDE.midden))*28+(samenstelling_WAARDE.einde?Zoeken_invoer(tabelMetFinaleJamo,28,samenstelling_WAARDE.einde):0);
    return samenstelling_WAARDE.eersteElement?samenstelling_WAARDE.eersteElement:samenstelling_WAARDE.midden;
}
static int voerHangultekenIn(unsigned toets_kwaststreek){
    unsigned jamowaarde=0;for(unsigned rangindex=0;rangindex<sizeof(toets_Indeling)/sizeof(toets_Indeling[0]);rangindex++)if(toets_Indeling[rangindex][0]==toets_kwaststreek)jamowaarde=toets_Indeling[rangindex][1];
    if(!jamowaarde&&toets_kwaststreek>='A'&&toets_kwaststreek<='Z')return voerHangultekenIn(toets_kwaststreek+32);if(!jamowaarde)return 0;
    unsigned Vorige_item=samengesteldeTekst(),doorvoeren_WAARDE=0;samenstelling_Status waardeErvoor=samenstelling_WAARDE;
    if(LOG_AANTAL<16)LOG_RECORD[LOG_AANTAL++]=waardeErvoor;
    if(Zoeken_invoer(tabelMetInitiëleJamo,19,jamowaarde)>=0){
        if(samenstelling_WAARDE.eersteElement&&samenstelling_WAARDE.midden&&!samenstelling_WAARDE.einde&&Zoeken_invoer(tabelMetFinaleJamo,28,jamowaarde)>=0)samenstelling_WAARDE.einde=jamowaarde;
        else{unsigned overlay_WAARDE=Zoeken_duplicaat(samengesteldeFinaleJamo,11,samenstelling_WAARDE.einde,jamowaarde);if(samenstelling_WAARDE.einde&&overlay_WAARDE)samenstelling_WAARDE.einde=overlay_WAARDE;
            else{doorvoeren_WAARDE=Vorige_item;doorvoeren_extern_toets();samenstelling_WAARDE.eersteElement=jamowaarde;LOG_AANTAL=1;memset(LOG_RECORD,0,sizeof(samenstelling_Status));}}
    }else if(samenstelling_WAARDE.einde){
        unsigned links=0,recht=samenstelling_WAARDE.einde;for(unsigned rangindex=0;rangindex<11;rangindex++)if(samengesteldeFinaleJamo[rangindex][2]==samenstelling_WAARDE.einde){links=samengesteldeFinaleJamo[rangindex][0];recht=samengesteldeFinaleJamo[rangindex][1];break;}
        samenstelling_WAARDE.einde=links;doorvoeren_WAARDE=samengesteldeTekst();doorvoeren_extern_toets();samenstelling_WAARDE.eersteElement=recht;samenstelling_WAARDE.midden=jamowaarde;LOG_AANTAL=2;
        memset(LOG_RECORD,0,2*sizeof(samenstelling_Status));LOG_RECORD[1].eersteElement=recht;
    }else if(samenstelling_WAARDE.midden){unsigned overlay_WAARDE=Zoeken_duplicaat(samengesteldeMedialeJamo,7,samenstelling_WAARDE.midden,jamowaarde);
        if(overlay_WAARDE)samenstelling_WAARDE.midden=overlay_WAARDE;else{doorvoeren_WAARDE=Vorige_item;doorvoeren_extern_toets();samenstelling_WAARDE.midden=jamowaarde;LOG_AANTAL=1;memset(LOG_RECORD,0,sizeof(samenstelling_Status));}
    }else samenstelling_WAARDE.midden=jamowaarde;
    if(Vorige_item)voegTekstIn(127);if(doorvoeren_WAARDE)voegTekstIn(doorvoeren_WAARDE);unsigned NU_WAARDE=samengesteldeTekst();if(NU_WAARDE)voegTekstIn(NU_WAARDE);return 1;
}
void extern_toets_kwaststreek(unsigned symbool,int indrukwaarde){
    if(symbool==0xffe3||symbool==0xffe4){controle_WAARDE=indrukwaarde;return;}
    if(symbool==0xffe1||symbool==0xffe2){SHIFT_toets=indrukwaarde;return;}
    if(!indrukwaarde)return;
    if(symbool==0xffc6||symbool==0xff31||(symbool==32&&SHIFT_toets&&!controle_WAARDE)){
        doorvoeren_extern_toets();HangulTekst=!HangulTekst;unsigned char Gebeurtenis[]={30,3,HangulTekst,0,0,0,0};feed_extern_invoer(Gebeurtenis,7);return;
    }
    if(symbool==0xff08&&HangulTekst&&!controle_WAARDE&&LOG_AANTAL){samenstelling_WAARDE=LOG_RECORD[--LOG_AANTAL];voegTekstIn(127);unsigned tekst=samengesteldeTekst();if(tekst)voegTekstIn(tekst);return;}
    if(HangulTekst&&!controle_WAARDE&&symbool<128&&voerHangultekenIn(symbool))return;
    doorvoeren_extern_toets();
    if((controle_WAARDE&&SHIFT_toets&&(symbool=='t'||symbool=='T'))||symbool==0xffc3||symbool==0xffc9){unsigned char Gebeurtenis[]={30,2,symbool==0xffc3?2:symbool==0xffc9?3:1,0,0,0,0};feed_extern_invoer(Gebeurtenis,7);return;}
    const char *bijzondereWaarde=symbool==0xff08?"\177":symbool==0xff09?"\t":symbool==0xff0d?"\r":symbool==0xff1b?"\033":
        symbool==0xffff?"\033[3~":symbool==0xff50?"\033[H":symbool==0xff57?"\033[F":symbool==0xff51?"\033[D":
        symbool==0xff52?"\033[A":symbool==0xff53?"\033[C":symbool==0xff54?"\033[B":symbool==0xff55?"\033[5~":symbool==0xff56?"\033[6~":0;
    if(bijzondereWaarde){feed_extern_invoer((const unsigned char*)bijzondereWaarde,strlen(bijzondereWaarde));return;}
    unsigned WAARDE=(symbool&0xff000000)==0x01000000?symbool&0xffffff:symbool;
    if(WAARDE>0x10ffff||(WAARDE>=0xd800&&WAARDE<=0xdfff)||(symbool>=0xff00&&symbool<0x1000000))return;
    if(controle_WAARDE){if(WAARDE>='a'&&WAARDE<='z')WAARDE-=96;else if(WAARDE>='A'&&WAARDE<='Z')WAARDE-=64;}
    voegTekstIn(WAARDE);
}
