/* RFB 3.8 / VNC authentication / Raw true-colour rectangles.
 * 한 Connetti, 제한된 input_VALORE durata_VALORE, 비동기 inviare_VALORE, 요청한 영역의 변경된 타일만 전송한다.
 * VNC의 schermata dati 자체는 암호화되지 않는다. SSH와 별도의 TCP 5900 서비스다. */
#include "remoto_VALORE.h"
#include "crittografia_Supporto.h"
#include "Profilo.h"
#include "../rete_Pila/rete_Pila.h"
#include "../computer/schermata_info.h"
#include <string.h>
#include <bearssl_block.h>
_Static_assert(sizeof(schermata_password)==8, "VNC authentication requires a padded eight-byte key");
extern uintptr_t millisecondiDellaScheda(void);
extern uintptr_t scheda_Terminale(uintptr_t);
void remoto_tasto_Tratto(unsigned,int);
void inizializzare_remoto_tasto_Tratto(void);
void commit_remoto_tasto(void);
static int In_ascolto_endpoint=-1,peer_VALORE=-1,area_VALORE_29ee1bb7,inChiusura;
static uintptr_t connessione_time,allaNuovaRicezione;
static unsigned char input_VALORE[8192],uscitaTesto[4096],test_VALORE[16];
static unsigned input_CONTA_NUMERI,output_CONTA_NUMERI,quantitàInviata;
static unsigned larghezza,altezza_VALORE,pixel_ridimensionare=4,big_endian_VALORE,massimoRosso=255,massimoVerde=255,massimoBlu=255,rosso_scorrere=16,verde_scorrere=8,blu_scorrere;
static uint32_t Indietro_riepilogo[60*68];
static unsigned short riquadroModificato[60*68];
static unsigned parte_CONTA_NUMERI,parte_funzione,richiesto_X,richiesto_Y,estensioneRichiesta,richiesto_altezza;
static unsigned leggi16Bit(const unsigned char *dati_funzione){return(unsigned)dati_funzione[0]*256+dati_funzione[1];}
static uint32_t leggi32Bit(const unsigned char *dati_funzione){return(uint32_t)dati_funzione[0]<<24|(uint32_t)dati_funzione[1]<<16|(uint32_t)dati_funzione[2]<<8|dati_funzione[3];}
static void scrivere_16(unsigned char *dati_funzione,unsigned VALORE){dati_funzione[0]=VALORE>>8;dati_funzione[1]=VALORE;}
static void scrivere_32(unsigned char *dati_funzione,uint32_t VALORE){dati_funzione[0]=VALORE>>24;dati_funzione[1]=VALORE>>16;dati_funzione[2]=VALORE>>8;dati_funzione[3]=VALORE;}
static void Chiudi(void){if(peer_VALORE>=0)Chiudi_rete(peer_VALORE);peer_VALORE=-1;area_VALORE_29ee1bb7=0;input_CONTA_NUMERI=output_CONTA_NUMERI=quantitàInviata=0;parte_CONTA_NUMERI=parte_funzione=0;inChiusura=0;inizializzare_remoto_tasto_Tratto();allaNuovaRicezione=millisecondiDellaScheda()+500;}
static void emettiValore(const void *dati,unsigned numero){memcpy(uscitaTesto,dati,numero);output_CONTA_NUMERI=numero;quantitàInviata=0;}
static void consumo_VALORE(unsigned numero){input_CONTA_NUMERI-=numero;memmove(input_VALORE,input_VALORE+numero,input_CONTA_NUMERI);}
int controllo_remoto_display(unsigned Azione){
    if(Azione==0){Chiudi();if(In_ascolto_endpoint>=0)Chiudi_rete(In_ascolto_endpoint);In_ascolto_endpoint=-1;return 0;}
    if(Azione!=1)return In_ascolto_endpoint>=0;
    if(In_ascolto_endpoint>=0)return 0;
    int porta_VALORE=Crea_socket_endpoint(1);if(porta_VALORE<0)return porta_VALORE;riusaIndirizzoDelSocket(porta_VALORE);
    int risultato=NET_BIND(porta_VALORE,0,5900);if(!risultato)risultato=NET_essere_in_ascolto(porta_VALORE);
    if(risultato<0){Chiudi_rete(porta_VALORE);return risultato;}In_ascolto_endpoint=porta_VALORE;return 0;
}
static uint32_t parte_riepilogo(unsigned posizioneOrizzontale,unsigned Verticale_funzione){
    uint32_t VALORE=2166136261u;
    for(unsigned Y_coordinata=Verticale_funzione;Y_coordinata<Verticale_funzione+16&&Y_coordinata<altezza_VALORE;Y_coordinata++)for(unsigned coordinata_x=posizioneOrizzontale;coordinata_x<posizioneOrizzontale+32&&coordinata_x<larghezza;coordinata_x++)VALORE=(VALORE^leggiSchermoDellaScheda(coordinata_x,Y_coordinata))*16777619u;
    return VALORE;
}
static void schermata_richiesta(const unsigned char *dati_funzione){
    richiesto_X=leggi16Bit(dati_funzione+2);richiesto_Y=leggi16Bit(dati_funzione+4);estensioneRichiesta=leggi16Bit(dati_funzione+6);richiesto_altezza=leggi16Bit(dati_funzione+8);
    if(richiesto_X>=larghezza||richiesto_Y>=altezza_VALORE)estensioneRichiesta=richiesto_altezza=0;
    if(estensioneRichiesta>larghezza-richiesto_X&&richiesto_X<larghezza)estensioneRichiesta=larghezza-richiesto_X;
    if(richiesto_altezza>altezza_VALORE-richiesto_Y&&richiesto_Y<altezza_VALORE)richiesto_altezza=altezza_VALORE-richiesto_Y;
    parte_CONTA_NUMERI=parte_funzione=0;
    if(estensioneRichiesta&&richiesto_altezza)for(unsigned Y_coordinata=richiesto_Y/16;Y_coordinata<=(richiesto_Y+richiesto_altezza-1)/16;Y_coordinata++)for(unsigned coordinata_x=richiesto_X/32;coordinata_x<=(richiesto_X+estensioneRichiesta-1)/32;coordinata_x++){
        unsigned funzione_INDICE=Y_coordinata*60+coordinata_x;uint32_t riepilogo_VALORE=parte_riepilogo(coordinata_x*32,Y_coordinata*16);
        if(!dati_funzione[1]||Indietro_riepilogo[funzione_INDICE]!=riepilogo_VALORE)riquadroModificato[parte_CONTA_NUMERI++]=funzione_INDICE;
    }
    uscitaTesto[0]=uscitaTesto[1]=0;scrivere_16(uscitaTesto+2,parte_CONTA_NUMERI);output_CONTA_NUMERI=4;quantitàInviata=0;
}
static void inviare_parte(void){
    unsigned funzione_INDICE=riquadroModificato[parte_funzione++],posizioneOrizzontale=(funzione_INDICE%60)*32,Verticale_funzione=(funzione_INDICE/60)*16;
    unsigned chiudere_X=posizioneOrizzontale+32,chiudere_Y=Verticale_funzione+16;if(chiudere_X>larghezza)chiudere_X=larghezza;if(chiudere_Y>altezza_VALORE)chiudere_Y=altezza_VALORE;
    /* sottoparte 타일 richiesta 뒤에도 valoreDelResto 화소를 보낸 것으로 처리하지 않는다. */
    int tuttiIValori=posizioneOrizzontale>=richiesto_X&&Verticale_funzione>=richiesto_Y&&chiudere_X<=richiesto_X+estensioneRichiesta&&chiudere_Y<=richiesto_Y+richiesto_altezza;
    if(tuttiIValori)Indietro_riepilogo[funzione_INDICE]=parte_riepilogo(posizioneOrizzontale,Verticale_funzione);
    if(posizioneOrizzontale<richiesto_X)posizioneOrizzontale=richiesto_X;if(Verticale_funzione<richiesto_Y)Verticale_funzione=richiesto_Y;
    if(chiudere_X>richiesto_X+estensioneRichiesta)chiudere_X=richiesto_X+estensioneRichiesta;if(chiudere_Y>richiesto_Y+richiesto_altezza)chiudere_Y=richiesto_Y+richiesto_altezza;
    scrivere_16(uscitaTesto,posizioneOrizzontale);scrivere_16(uscitaTesto+2,Verticale_funzione);scrivere_16(uscitaTesto+4,chiudere_X-posizioneOrizzontale);scrivere_16(uscitaTesto+6,chiudere_Y-Verticale_funzione);scrivere_32(uscitaTesto+8,0);
    output_CONTA_NUMERI=12;quantitàInviata=0;
    for(unsigned Y_coordinata=Verticale_funzione;Y_coordinata<chiudere_Y;Y_coordinata++)for(unsigned coordinata_x=posizioneOrizzontale;coordinata_x<chiudere_X;coordinata_x++){
        uint32_t colore=leggiSchermoDellaScheda(coordinata_x,Y_coordinata),VALORE=(((colore>>16)&255)*massimoRosso/255)<<rosso_scorrere|
            (((colore>>8)&255)*massimoVerde/255)<<verde_scorrere|((colore&255)*massimoBlu/255)<<blu_scorrere;
        for(unsigned indiceOrdinale=0;indiceOrdinale<pixel_ridimensionare;indiceOrdinale++)uscitaTesto[output_CONTA_NUMERI++]=VALORE>>(8*(big_endian_VALORE?pixel_ridimensionare-1-indiceOrdinale:indiceOrdinale));
    }
}
void ispezionaSchermoRemoto(void){
    if(In_ascolto_endpoint<0)return;
    if(peer_VALORE<0){if(millisecondiDellaScheda()<allaNuovaRicezione)return;peer_VALORE=NET_accettare(In_ascolto_endpoint);if(peer_VALORE<0)return;
        connessione_time=millisecondiDellaScheda();area_VALORE_29ee1bb7=1;emettiValore("RFB 003.008\n",12);memset(Indietro_riepilogo,0,sizeof(Indietro_riepilogo));
        pixel_ridimensionare=4;big_endian_VALORE=0;massimoRosso=massimoVerde=massimoBlu=255;rosso_scorrere=16;verde_scorrere=8;blu_scorrere=0;}
    if(area_VALORE_29ee1bb7<5&&millisecondiDellaScheda()-connessione_time>15000){Chiudi();return;}
    if(output_CONTA_NUMERI){int numero=NET_scrivere(peer_VALORE,uscitaTesto+quantitàInviata,output_CONTA_NUMERI-quantitàInviata);if(numero>0){quantitàInviata+=numero;if(quantitàInviata==output_CONTA_NUMERI)output_CONTA_NUMERI=quantitàInviata=0;}else if(numero!=-11){Chiudi();return;}}
    if(!output_CONTA_NUMERI&&inChiusura){Chiudi();return;}
    if(!output_CONTA_NUMERI&&parte_funzione<parte_CONTA_NUMERI)inviare_parte();
    if(input_CONTA_NUMERI==sizeof(input_VALORE)){Chiudi();return;}
    int RICEV_SCAD_CONTA_NUMERI=leggiDallaRete(peer_VALORE,input_VALORE+input_CONTA_NUMERI,sizeof(input_VALORE)-input_CONTA_NUMERI);
    if(RICEV_SCAD_CONTA_NUMERI==0||(RICEV_SCAD_CONTA_NUMERI<0&&RICEV_SCAD_CONTA_NUMERI!=-11)){Chiudi();return;}if(RICEV_SCAD_CONTA_NUMERI>0)input_CONTA_NUMERI+=RICEV_SCAD_CONTA_NUMERI;
    if(output_CONTA_NUMERI||parte_funzione<parte_CONTA_NUMERI)return;
    if(area_VALORE_29ee1bb7==1&&input_CONTA_NUMERI>=12){if(memcmp(input_VALORE,"RFB 003.008\n",12)){Chiudi();return;}consumo_VALORE(12);const unsigned char metodo_di_autenticazione[]={1,2};emettiValore(metodo_di_autenticazione,2);area_VALORE_29ee1bb7=2;return;}
    if(area_VALORE_29ee1bb7==2&&input_CONTA_NUMERI){if(input_VALORE[0]!=2||remoto_casuale(test_VALORE,16)){Chiudi();return;}consumo_VALORE(1);emettiValore(test_VALORE,16);area_VALORE_29ee1bb7=3;return;}
    if(area_VALORE_29ee1bb7==3&&input_CONTA_NUMERI>=16){unsigned char tasto_materiale[8],rispostaCorretta[16];br_des_ct_cbcenc_keys password_VALORE;
        for(unsigned indiceOrdinale=0;indiceOrdinale<8;indiceOrdinale++){unsigned VALORE=schermata_password[indiceOrdinale],èInvertito=0;for(unsigned ordinaleInterno=0;ordinaleInterno<8;ordinaleInterno++){èInvertito=(èInvertito<<1)|(VALORE&1);VALORE>>=1;}tasto_materiale[indiceOrdinale]=èInvertito;}
        br_des_ct_cbcenc_init(&password_VALORE,tasto_materiale,8);memcpy(rispostaCorretta,test_VALORE,16);
        for(unsigned indiceOrdinale=0;indiceOrdinale<16;indiceOrdinale+=8){unsigned char vettore_VALORE[8]={0};br_des_ct_cbcenc_run(&password_VALORE,vettore_VALORE,rispostaCorretta+indiceOrdinale,8);memset(vettore_VALORE,0,8);}
        unsigned differenza=0;for(unsigned indiceOrdinale=0;indiceOrdinale<16;indiceOrdinale++)differenza|=rispostaCorretta[indiceOrdinale]^input_VALORE[indiceOrdinale];consumo_VALORE(16);memset(&password_VALORE,0,sizeof(password_VALORE));memset(tasto_materiale,0,8);memset(rispostaCorretta,0,16);memset(test_VALORE,0,16);
        scrivere_32(uscitaTesto,differenza?1:0);output_CONTA_NUMERI=4;quantitàInviata=0;
        if(differenza){scrivere_32(uscitaTesto+4,19);memcpy(uscitaTesto+8,"Authentication fail",19);output_CONTA_NUMERI=27;inChiusura=1;}else area_VALORE_29ee1bb7=4;return;}
    if(area_VALORE_29ee1bb7==4&&input_CONTA_NUMERI){consumo_VALORE(1);larghezza=larghezzaDelloSchermoDellaScheda();altezza_VALORE=scheda_schermata_altezza();if(!larghezza||!altezza_VALORE||larghezza>1920||altezza_VALORE>1080){Chiudi();return;}
        if(!scheda_Terminale(7)){const unsigned char Evento[]={30,2,1,0,0,0,0};feed_remoto_input(Evento,7);}
        memset(uscitaTesto,0,40);scrivere_16(uscitaTesto,larghezza);scrivere_16(uscitaTesto+2,altezza_VALORE);uscitaTesto[4]=32;uscitaTesto[5]=24;uscitaTesto[7]=1;
        scrivere_16(uscitaTesto+8,255);scrivere_16(uscitaTesto+10,255);scrivere_16(uscitaTesto+12,255);uscitaTesto[14]=16;uscitaTesto[15]=8;
        const char *Nome="jkoros native";scrivere_32(uscitaTesto+20,strlen(Nome));memcpy(uscitaTesto+24,Nome,strlen(Nome));output_CONTA_NUMERI=24+strlen(Nome);quantitàInviata=0;area_VALORE_29ee1bb7=5;return;}
    if(area_VALORE_29ee1bb7!=5||!input_CONTA_NUMERI)return;
    unsigned TIPO_area=input_VALORE[0],valoreNecessario=TIPO_area==0?20:TIPO_area==2?4:TIPO_area==3?10:TIPO_area==4?8:TIPO_area==5?6:TIPO_area==6?8:0;
    if(!valoreNecessario){Chiudi();return;}if(input_CONTA_NUMERI<valoreNecessario)return;
    if(TIPO_area==2){unsigned numero=leggi16Bit(input_VALORE+2);if(numero>128){Chiudi();return;}valoreNecessario+=numero*4;}
    if(TIPO_area==6){unsigned numero=leggi32Bit(input_VALORE+4);if(numero>4096){Chiudi();return;}valoreNecessario+=numero;}
    if(input_CONTA_NUMERI<valoreNecessario)return;
    if(TIPO_area==0){unsigned bit_VALORE=input_VALORE[4],massimoDelCanaleRosso=leggi16Bit(input_VALORE+8),secondiDellOrologio=leggi16Bit(input_VALORE+10),massimoDelCanaleBlu=leggi16Bit(input_VALORE+12),rosso_Canale_scorrere=input_VALORE[14],verde_Canale_scorrere=input_VALORE[15],blu_Canale_scorrere=input_VALORE[16];
        if((bit_VALORE!=16&&bit_VALORE!=32)||!input_VALORE[7]||input_VALORE[6]>1||!massimoDelCanaleRosso||!secondiDellOrologio||!massimoDelCanaleBlu||massimoDelCanaleRosso>255||secondiDellOrologio>255||massimoDelCanaleBlu>255||rosso_Canale_scorrere>24||verde_Canale_scorrere>24||blu_Canale_scorrere>24||
           ((uint64_t)massimoDelCanaleRosso<<rosso_Canale_scorrere)>((1ull<<bit_VALORE)-1)||((uint64_t)secondiDellOrologio<<verde_Canale_scorrere)>((1ull<<bit_VALORE)-1)||((uint64_t)massimoDelCanaleBlu<<blu_Canale_scorrere)>((1ull<<bit_VALORE)-1)){Chiudi();return;}
        pixel_ridimensionare=bit_VALORE/8;big_endian_VALORE=input_VALORE[6];massimoRosso=massimoDelCanaleRosso;massimoVerde=secondiDellOrologio;massimoBlu=massimoDelCanaleBlu;rosso_scorrere=rosso_Canale_scorrere;verde_scorrere=verde_Canale_scorrere;blu_scorrere=blu_Canale_scorrere;memset(Indietro_riepilogo,0,sizeof(Indietro_riepilogo));
    }else if(TIPO_area==3)schermata_richiesta(input_VALORE);
    else if(TIPO_area==4)remoto_tasto_Tratto(leggi32Bit(input_VALORE+4),input_VALORE[1]!=0);
    else if(TIPO_area==5){unsigned coordinata_x=leggi16Bit(input_VALORE+2),Y_coordinata=leggi16Bit(input_VALORE+4);if(coordinata_x>=larghezza)coordinata_x=larghezza-1;if(Y_coordinata>=altezza_VALORE)Y_coordinata=altezza_VALORE-1;
        if(input_VALORE[1])commit_remoto_tasto();
        unsigned char Evento[]={30,1,input_VALORE[1],coordinata_x&255,coordinata_x>>8,Y_coordinata&255,Y_coordinata>>8};feed_remoto_input(Evento,sizeof(Evento));}
    consumo_VALORE(valoreNecessario);
}
