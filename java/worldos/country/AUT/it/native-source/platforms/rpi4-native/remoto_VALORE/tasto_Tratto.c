#include "remoto_VALORE.h"
#include <string.h>
#include "TabellaTastieraDubeolsik.h"
static unsigned controllo_VALORE,tasto_MAIUSC,testoInHangul;
typedef struct {unsigned primoElemento,mezzo,estremoFinale;} composizione_Stato;
static composizione_Stato composizione_VALORE,LOG_riga[16];
static unsigned LOG_CONTA_NUMERI;
void commit_remoto_tasto(void){memset(&composizione_VALORE,0,sizeof(composizione_VALORE));LOG_CONTA_NUMERI=0;}
void inizializzare_remoto_tasto_Tratto(void){controllo_VALORE=tasto_MAIUSC=testoInHangul=0;commit_remoto_tasto();}
static void inserisciTesto(unsigned VALORE){
    unsigned char testo[4];unsigned numero;
    if(VALORE<128){testo[0]=VALORE;numero=1;}else if(VALORE<2048){testo[0]=0xc0|(VALORE>>6);testo[1]=0x80|(VALORE&63);numero=2;}
    else if(VALORE<65536){testo[0]=0xe0|(VALORE>>12);testo[1]=0x80|((VALORE>>6)&63);testo[2]=0x80|(VALORE&63);numero=3;}
    else{testo[0]=0xf0|(VALORE>>18);testo[1]=0x80|((VALORE>>12)&63);testo[2]=0x80|((VALORE>>6)&63);testo[3]=0x80|(VALORE&63);numero=4;}
    feed_remoto_input(testo,numero);
}
static int TROVA_voce(const unsigned *voce_elenco,unsigned numero,unsigned VALORE){for(unsigned indiceOrdinale=0;indiceOrdinale<numero;indiceOrdinale++)if(voce_elenco[indiceOrdinale]==VALORE)return indiceOrdinale;return -1;}
static unsigned TROVA_Duplica(const unsigned tabella_di_ricerca[][3],unsigned numero,unsigned primoOperando,unsigned SECONDO_operando){for(unsigned indiceOrdinale=0;indiceOrdinale<numero;indiceOrdinale++)if(tabella_di_ricerca[indiceOrdinale][0]==primoOperando&&tabella_di_ricerca[indiceOrdinale][1]==SECONDO_operando)return tabella_di_ricerca[indiceOrdinale][2];return 0;}
static unsigned testoComposto(void){
    if(composizione_VALORE.primoElemento&&composizione_VALORE.mezzo)return 0xac00+(TROVA_voce(tabellaDelleConsonantiInizialiHangul,19,composizione_VALORE.primoElemento)*21+TROVA_voce(tabellaDelleVocaliMedianeHangul,21,composizione_VALORE.mezzo))*28+(composizione_VALORE.estremoFinale?TROVA_voce(tabellaDelleConsonantiFinaliHangul,28,composizione_VALORE.estremoFinale):0);
    return composizione_VALORE.primoElemento?composizione_VALORE.primoElemento:composizione_VALORE.mezzo;
}
static int inserisciHangul(unsigned tasto_Tratto){
    unsigned valoreDelJamo=0;for(unsigned indiceOrdinale=0;indiceOrdinale<sizeof(tasto_Layout)/sizeof(tasto_Layout[0]);indiceOrdinale++)if(tasto_Layout[indiceOrdinale][0]==tasto_Tratto)valoreDelJamo=tasto_Layout[indiceOrdinale][1];
    if(!valoreDelJamo&&tasto_Tratto>='A'&&tasto_Tratto<='Z')return inserisciHangul(tasto_Tratto+32);if(!valoreDelJamo)return 0;
    unsigned Indietro_articolo=testoComposto(),commit_VALORE=0;composizione_Stato valoreAntecedente=composizione_VALORE;
    if(LOG_CONTA_NUMERI<16)LOG_riga[LOG_CONTA_NUMERI++]=valoreAntecedente;
    if(TROVA_voce(tabellaDelleConsonantiInizialiHangul,19,valoreDelJamo)>=0){
        if(composizione_VALORE.primoElemento&&composizione_VALORE.mezzo&&!composizione_VALORE.estremoFinale&&TROVA_voce(tabellaDelleConsonantiFinaliHangul,28,valoreDelJamo)>=0)composizione_VALORE.estremoFinale=valoreDelJamo;
        else{unsigned sovrimpressione_VALORE=TROVA_Duplica(consonanteFinaleCompostaHangul,11,composizione_VALORE.estremoFinale,valoreDelJamo);if(composizione_VALORE.estremoFinale&&sovrimpressione_VALORE)composizione_VALORE.estremoFinale=sovrimpressione_VALORE;
            else{commit_VALORE=Indietro_articolo;commit_remoto_tasto();composizione_VALORE.primoElemento=valoreDelJamo;LOG_CONTA_NUMERI=1;memset(LOG_riga,0,sizeof(composizione_Stato));}}
    }else if(composizione_VALORE.estremoFinale){
        unsigned sinistro=0,DESTRA=composizione_VALORE.estremoFinale;for(unsigned indiceOrdinale=0;indiceOrdinale<11;indiceOrdinale++)if(consonanteFinaleCompostaHangul[indiceOrdinale][2]==composizione_VALORE.estremoFinale){sinistro=consonanteFinaleCompostaHangul[indiceOrdinale][0];DESTRA=consonanteFinaleCompostaHangul[indiceOrdinale][1];break;}
        composizione_VALORE.estremoFinale=sinistro;commit_VALORE=testoComposto();commit_remoto_tasto();composizione_VALORE.primoElemento=DESTRA;composizione_VALORE.mezzo=valoreDelJamo;LOG_CONTA_NUMERI=2;
        memset(LOG_riga,0,2*sizeof(composizione_Stato));LOG_riga[1].primoElemento=DESTRA;
    }else if(composizione_VALORE.mezzo){unsigned sovrimpressione_VALORE=TROVA_Duplica(vocaleMedianaCompostaHangul,7,composizione_VALORE.mezzo,valoreDelJamo);
        if(sovrimpressione_VALORE)composizione_VALORE.mezzo=sovrimpressione_VALORE;else{commit_VALORE=Indietro_articolo;commit_remoto_tasto();composizione_VALORE.mezzo=valoreDelJamo;LOG_CONTA_NUMERI=1;memset(LOG_riga,0,sizeof(composizione_Stato));}
    }else composizione_VALORE.mezzo=valoreDelJamo;
    if(Indietro_articolo)inserisciTesto(127);if(commit_VALORE)inserisciTesto(commit_VALORE);unsigned ADESSO_VALORE=testoComposto();if(ADESSO_VALORE)inserisciTesto(ADESSO_VALORE);return 1;
}
void remoto_tasto_Tratto(unsigned simbolo,int pressioneDelTasto){
    if(simbolo==0xffe3||simbolo==0xffe4){controllo_VALORE=pressioneDelTasto;return;}
    if(simbolo==0xffe1||simbolo==0xffe2){tasto_MAIUSC=pressioneDelTasto;return;}
    if(!pressioneDelTasto)return;
    if(simbolo==0xffc6||simbolo==0xff31||(simbolo==32&&tasto_MAIUSC&&!controllo_VALORE)){
        commit_remoto_tasto();testoInHangul=!testoInHangul;unsigned char Evento[]={30,3,testoInHangul,0,0,0,0};feed_remoto_input(Evento,7);return;
    }
    if(simbolo==0xff08&&testoInHangul&&!controllo_VALORE&&LOG_CONTA_NUMERI){composizione_VALORE=LOG_riga[--LOG_CONTA_NUMERI];inserisciTesto(127);unsigned testo=testoComposto();if(testo)inserisciTesto(testo);return;}
    if(testoInHangul&&!controllo_VALORE&&simbolo<128&&inserisciHangul(simbolo))return;
    commit_remoto_tasto();
    if((controllo_VALORE&&tasto_MAIUSC&&(simbolo=='t'||simbolo=='T'))||simbolo==0xffc3||simbolo==0xffc9){unsigned char Evento[]={30,2,simbolo==0xffc3?2:simbolo==0xffc9?3:1,0,0,0,0};feed_remoto_input(Evento,7);return;}
    const char *valoreSpeciale=simbolo==0xff08?"\177":simbolo==0xff09?"\t":simbolo==0xff0d?"\r":simbolo==0xff1b?"\033":
        simbolo==0xffff?"\033[3~":simbolo==0xff50?"\033[H":simbolo==0xff57?"\033[F":simbolo==0xff51?"\033[D":
        simbolo==0xff52?"\033[A":simbolo==0xff53?"\033[C":simbolo==0xff54?"\033[B":simbolo==0xff55?"\033[5~":simbolo==0xff56?"\033[6~":0;
    if(valoreSpeciale){feed_remoto_input((const unsigned char*)valoreSpeciale,strlen(valoreSpeciale));return;}
    unsigned VALORE=(simbolo&0xff000000)==0x01000000?simbolo&0xffffff:simbolo;
    if(VALORE>0x10ffff||(VALORE>=0xd800&&VALORE<=0xdfff)||(simbolo>=0xff00&&simbolo<0x1000000))return;
    if(controllo_VALORE){if(VALORE>='a'&&VALORE<='z')VALORE-=96;else if(VALORE>='A'&&VALORE<='Z')VALORE-=64;}
    inserisciTesto(VALORE);
}
