#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include "schermata_info.h"
/* Small native peer layer for the explicitly supported Swing subset. */
#include <stdint.h>
#include <stddef.h>
extern uintptr_t scheda_pixel(uintptr_t,uintptr_t,uintptr_t),scheda_Terminale(uintptr_t);
extern void Terminale_glifo(unsigned,unsigned,unsigned,unsigned,unsigned);
extern void *memset(void *,int,size_t);
typedef struct { int Valore_categoria,padre,coordinata_x,Y_coordinata,larghezzaRichiesta,richiesto_altezza_VALORE,inVisualizzazione,manuale_Layout,Layout_norma;unsigned testo[128],durata_VALORE; } widget_Stato;
static widget_Stato nodiDellaStruttura[4][32];
static int Evidenziata[4],evento_elenco[4][16];static unsigned primaVoce[4],voce_CONTA_NUMERI[4],risultatoSenzaSegno[4],interoLungoSenzaSegno[4];
static void Evento(int proprietario_oggetto,int VALORE){if(voce_CONTA_NUMERI[proprietario_oggetto]<16){evento_elenco[proprietario_oggetto][(primaVoce[proprietario_oggetto]+voce_CONTA_NUMERI[proprietario_oggetto])%16]=VALORE;voce_CONTA_NUMERI[proprietario_oggetto]++;}}
static widget_Stato *elemento_VALORE(int proprietario_oggetto,int identificatore_VALORE){return proprietario_oggetto>=0&&proprietario_oggetto<4&&identificatore_VALORE>0&&identificatore_VALORE<=32&&nodiDellaStruttura[proprietario_oggetto][identificatore_VALORE-1].Valore_categoria?&nodiDellaStruttura[proprietario_oggetto][identificatore_VALORE-1]:0;}
static void regioneRettangolare(int coordinata_x,int Y_coordinata,int larghezzaRichiesta,int richiesto_altezza_VALORE,unsigned coloreDelPixel){scheda_rettangolo_Riempi(coordinata_x,Y_coordinata,larghezzaRichiesta,richiesto_altezza_VALORE,coloreDelPixel);}
int schermoVisibile(int proprietario_oggetto){if(proprietario_oggetto<0||proprietario_oggetto>=4)return 0;for(int indiceOrdinale=0;indiceOrdinale<32;indiceOrdinale++)if(nodiDellaStruttura[proprietario_oggetto][indiceOrdinale].Valore_categoria==1&&nodiDellaStruttura[proprietario_oggetto][indiceOrdinale].inVisualizzazione)return 1;return 0;}
void inizializzare_schermata(int proprietario_oggetto){memset(nodiDellaStruttura[proprietario_oggetto],0,sizeof(nodiDellaStruttura[proprietario_oggetto]));voce_CONTA_NUMERI[proprietario_oggetto]=primaVoce[proprietario_oggetto]=Evidenziata[proprietario_oggetto]=interoLungoSenzaSegno[proprietario_oggetto]=0;}
static void posizione(int proprietario_oggetto,widget_Stato *larghezzaRichiesta,int *coordinata_x,int *Y_coordinata){*coordinata_x=larghezzaRichiesta->coordinata_x;*Y_coordinata=larghezzaRichiesta->Y_coordinata;int dati_funzione=larghezzaRichiesta->padre;for(int articolo_CONTA_NUMERI=0;dati_funzione&&articolo_CONTA_NUMERI<32;articolo_CONTA_NUMERI++){widget_Stato *latoSuperiore=elemento_VALORE(proprietario_oggetto,dati_funzione);if(!latoSuperiore)break;*coordinata_x+=latoSuperiore->coordinata_x;*Y_coordinata+=latoSuperiore->Y_coordinata+(latoSuperiore->Valore_categoria==1?30:0);dati_funzione=latoSuperiore->padre;}}
static int èVisualizzato(int proprietario_oggetto,widget_Stato *larghezzaRichiesta){for(int articolo_CONTA_NUMERI=0;articolo_CONTA_NUMERI<32;articolo_CONTA_NUMERI++){if(!larghezzaRichiesta->inVisualizzazione)return 0;if(larghezzaRichiesta->Valore_categoria==1)return 1;larghezzaRichiesta=elemento_VALORE(proprietario_oggetto,larghezzaRichiesta->padre);if(!larghezzaRichiesta)return 0;}return 0;}
static void testo(int coordinata_x,int Y_coordinata,widget_Stato *larghezzaRichiesta,int datiMassimi,unsigned coloreDelPixel,unsigned coloreDiSfondo){int Regolari_funzione=0;for(unsigned indiceOrdinale=0;indiceOrdinale<larghezzaRichiesta->durata_VALORE;indiceOrdinale++){unsigned codifica_dei_caratteri=larghezzaRichiesta->testo[indiceOrdinale],larghezza=codifica_dei_caratteri>=256?16:8;if(Regolari_funzione+(int)larghezza>datiMassimi)break;Terminale_glifo(coordinata_x+Regolari_funzione,Y_coordinata,codifica_dei_caratteri,coloreDelPixel,coloreDiSfondo);Regolari_funzione+=larghezza;}}
void ridisegnaSchermo(int proprietario_oggetto){
    if(!schermoVisibile(proprietario_oggetto))return;
    for(int elaborazione_ordine=1;elaborazione_ordine<=5;elaborazione_ordine++)for(int indiceOrdinale=0;indiceOrdinale<32;indiceOrdinale++){
        widget_Stato *larghezzaRichiesta=&nodiDellaStruttura[proprietario_oggetto][indiceOrdinale];if(larghezzaRichiesta->Valore_categoria!=elaborazione_ordine||!èVisualizzato(proprietario_oggetto,larghezzaRichiesta))continue;int coordinata_x,Y_coordinata;posizione(proprietario_oggetto,larghezzaRichiesta,&coordinata_x,&Y_coordinata);
        if(elaborazione_ordine==1){regioneRettangolare(coordinata_x,Y_coordinata,larghezzaRichiesta->larghezzaRichiesta,larghezzaRichiesta->richiesto_altezza_VALORE,0xeee9e0);regioneRettangolare(coordinata_x,Y_coordinata,larghezzaRichiesta->larghezzaRichiesta,30,0x905020);testo(coordinata_x+10,Y_coordinata+7,larghezzaRichiesta,larghezzaRichiesta->larghezzaRichiesta-50,0xffffff,0x905020);regioneRettangolare(coordinata_x+larghezzaRichiesta->larghezzaRichiesta-28,Y_coordinata+4,24,22,0x5555b8);Terminale_glifo(coordinata_x+larghezzaRichiesta->larghezzaRichiesta-20,Y_coordinata+7,'X',0xffffff,0x5555b8);}
        if(elaborazione_ordine==2)regioneRettangolare(coordinata_x,Y_coordinata,larghezzaRichiesta->larghezzaRichiesta,larghezzaRichiesta->richiesto_altezza_VALORE,0xeee9e0);
        if(elaborazione_ordine>=3){unsigned coloreDiSfondo=elaborazione_ordine==4?0xc0ab86:elaborazione_ordine==5?0xffffff:0xeee9e0;if(elaborazione_ordine!=3)regioneRettangolare(coordinata_x,Y_coordinata,larghezzaRichiesta->larghezzaRichiesta,larghezzaRichiesta->richiesto_altezza_VALORE,coloreDiSfondo);testo(coordinata_x+4,Y_coordinata+4,larghezzaRichiesta,larghezzaRichiesta->larghezzaRichiesta-8,0x201a15,coloreDiSfondo);if(elaborazione_ordine==5&&Evidenziata[proprietario_oggetto]==indiceOrdinale+1)regioneRettangolare(coordinata_x,Y_coordinata+larghezzaRichiesta->richiesto_altezza_VALORE-2,larghezzaRichiesta->larghezzaRichiesta,2,0x905020);}
    }
}
int schermata_sovrimpressione(int proprietario_oggetto,int coordinata_x,int Y_coordinata){
    if(!schermoVisibile(proprietario_oggetto))return 0;
    for(int indiceOrdinale=0;indiceOrdinale<32;indiceOrdinale++){
        widget_Stato *Finestra=&nodiDellaStruttura[proprietario_oggetto][indiceOrdinale];
        if(Finestra->Valore_categoria==1&&Finestra->inVisualizzazione&&coordinata_x>=Finestra->coordinata_x&&Y_coordinata>=Finestra->Y_coordinata&&
           coordinata_x<Finestra->coordinata_x+Finestra->larghezzaRichiesta&&Y_coordinata<Finestra->Y_coordinata+Finestra->richiesto_altezza_VALORE)return 1;
    }return 0;
}
int schermata_puntatore(int proprietario_oggetto,unsigned èPremuto,int coordinata_x,int Y_coordinata){
    if(!schermoVisibile(proprietario_oggetto))return 0;
    if(èPremuto&1)for(int indiceOrdinale=31;indiceOrdinale>=0;indiceOrdinale--){widget_Stato *larghezzaRichiesta=&nodiDellaStruttura[proprietario_oggetto][indiceOrdinale];if(!larghezzaRichiesta->Valore_categoria||!èVisualizzato(proprietario_oggetto,larghezzaRichiesta))continue;int finestra_X,finestra_Y;posizione(proprietario_oggetto,larghezzaRichiesta,&finestra_X,&finestra_Y);
        if(coordinata_x<finestra_X||Y_coordinata<finestra_Y||coordinata_x>=finestra_X+larghezzaRichiesta->larghezzaRichiesta||Y_coordinata>=finestra_Y+larghezzaRichiesta->richiesto_altezza_VALORE)continue;
        if(larghezzaRichiesta->Valore_categoria==1&&Y_coordinata<finestra_Y+30&&coordinata_x>=finestra_X+larghezzaRichiesta->larghezzaRichiesta-28){if(larghezzaRichiesta->Layout_norma!=0)larghezzaRichiesta->inVisualizzazione=0;Evento(proprietario_oggetto,0x10000+indiceOrdinale+1);scheda_Terminale(3);return 1;}
        if(larghezzaRichiesta->Valore_categoria==4){Evento(proprietario_oggetto,indiceOrdinale+1);return 1;}if(larghezzaRichiesta->Valore_categoria==5){Evidenziata[proprietario_oggetto]=indiceOrdinale+1;scheda_Terminale(3);return 1;}
        if(larghezzaRichiesta->Valore_categoria==1)return 1;
    }return 0;
}
void premiSulloSchermo(int proprietario_oggetto,unsigned SECONDO_VALORE){
    widget_Stato *larghezzaRichiesta=elemento_VALORE(proprietario_oggetto,Evidenziata[proprietario_oggetto]);if(!larghezzaRichiesta||larghezzaRichiesta->Valore_categoria!=5)return;
    if(SECONDO_VALORE==13||SECONDO_VALORE==10){Evento(proprietario_oggetto,Evidenziata[proprietario_oggetto]);return;}
    if(SECONDO_VALORE==8||SECONDO_VALORE==127){if(larghezzaRichiesta->durata_VALORE)larghezzaRichiesta->durata_VALORE--;interoLungoSenzaSegno[proprietario_oggetto]=0;}
    else{
        unsigned codifica_dei_caratteri=SECONDO_VALORE;
        if(interoLungoSenzaSegno[proprietario_oggetto]){if((SECONDO_VALORE&192)!=128){interoLungoSenzaSegno[proprietario_oggetto]=0;return;}risultatoSenzaSegno[proprietario_oggetto]=(risultatoSenzaSegno[proprietario_oggetto]<<6)|(SECONDO_VALORE&63);if(--interoLungoSenzaSegno[proprietario_oggetto])return;codifica_dei_caratteri=risultatoSenzaSegno[proprietario_oggetto];}
        else if(SECONDO_VALORE>=0xc2&&SECONDO_VALORE<=0xf4){interoLungoSenzaSegno[proprietario_oggetto]=SECONDO_VALORE<0xe0?1:SECONDO_VALORE<0xf0?2:3;risultatoSenzaSegno[proprietario_oggetto]=SECONDO_VALORE&((1u<<(6-interoLungoSenzaSegno[proprietario_oggetto]))-1);return;}
        else if(SECONDO_VALORE<32||SECONDO_VALORE>=128)return;
        if(codifica_dei_caratteri>0x10ffff||(codifica_dei_caratteri>=0xd800&&codifica_dei_caratteri<=0xdfff))return;if(larghezzaRichiesta->durata_VALORE<127)larghezzaRichiesta->testo[larghezzaRichiesta->durata_VALORE++]=codifica_dei_caratteri;
    }
    scheda_Terminale(3);
}
int invocaSchermo(int proprietario_oggetto,unsigned Azione,int identificatore_VALORE,int primoValore,int SECONDO_VALORE,int punto_di_codice,int meta_dati){
    if(proprietario_oggetto<0||proprietario_oggetto>=4)return -22;widget_Stato *larghezzaRichiesta=elemento_VALORE(proprietario_oggetto,identificatore_VALORE);
    if(Azione==0){if(identificatore_VALORE<1||identificatore_VALORE>5)return -22;for(int indiceOrdinale=0;indiceOrdinale<32;indiceOrdinale++)if(nodiDellaStruttura[proprietario_oggetto][indiceOrdinale].Valore_categoria==0){larghezzaRichiesta=&nodiDellaStruttura[proprietario_oggetto][indiceOrdinale];memset(larghezzaRichiesta,0,sizeof(*larghezzaRichiesta));larghezzaRichiesta->Valore_categoria=identificatore_VALORE;larghezzaRichiesta->inVisualizzazione=identificatore_VALORE!=1;larghezzaRichiesta->larghezzaRichiesta=identificatore_VALORE==1?380:220;larghezzaRichiesta->richiesto_altezza_VALORE=identificatore_VALORE==1?240:28;larghezzaRichiesta->Layout_norma=1;larghezzaRichiesta->coordinata_x=identificatore_VALORE==1?130:16;larghezzaRichiesta->Y_coordinata=identificatore_VALORE==1?110:16;return indiceOrdinale+1;}return -28;}
    if(Azione==5){if(!voce_CONTA_NUMERI[proprietario_oggetto])return 0;int valoreRestituito=evento_elenco[proprietario_oggetto][primaVoce[proprietario_oggetto]];primaVoce[proprietario_oggetto]=(primaVoce[proprietario_oggetto]+1)%16;voce_CONTA_NUMERI[proprietario_oggetto]--;return valoreRestituito;}
    if(Azione==6)return schermoVisibile(proprietario_oggetto);
    if(!larghezzaRichiesta)return -9;
    int giàVisualizzato=èVisualizzato(proprietario_oggetto,larghezzaRichiesta);
    if(Azione==1){int larghezzaDelloSfondo=larghezzaDelloSchermoDellaScheda(),sfondo_altezza=scheda_schermata_altezza();if(primoValore<0||SECONDO_VALORE<0||punto_di_codice<1||meta_dati<1||primoValore>larghezzaDelloSfondo||SECONDO_VALORE>sfondo_altezza||punto_di_codice>larghezzaDelloSfondo-primoValore||meta_dati>sfondo_altezza-SECONDO_VALORE)return -22;larghezzaRichiesta->coordinata_x=primoValore;larghezzaRichiesta->Y_coordinata=SECONDO_VALORE;larghezzaRichiesta->larghezzaRichiesta=punto_di_codice;larghezzaRichiesta->richiesto_altezza_VALORE=meta_dati;larghezzaRichiesta->manuale_Layout=1;}
    else if(Azione==2){widget_Stato *figlio=elemento_VALORE(proprietario_oggetto,primoValore);if(!figlio||figlio==larghezzaRichiesta||figlio->Valore_categoria==1)return -22;int dati_funzione=identificatore_VALORE;for(int valoreDellaProfondità=0;dati_funzione&&valoreDellaProfondità<32;valoreDellaProfondità++){if(dati_funzione==primoValore)return -22;widget_Stato *latoSuperiore=elemento_VALORE(proprietario_oggetto,dati_funzione);dati_funzione=latoSuperiore?latoSuperiore->padre:0;}figlio->padre=identificatore_VALORE;if(!figlio->manuale_Layout){int nodiFratelli=0;for(int indiceOrdinale=0;indiceOrdinale<32;indiceOrdinale++)if(&nodiDellaStruttura[proprietario_oggetto][indiceOrdinale]!=figlio&&nodiDellaStruttura[proprietario_oggetto][indiceOrdinale].padre==identificatore_VALORE)nodiFratelli++;figlio->Y_coordinata=16+nodiFratelli*36;}}
    else if(Azione==3)larghezzaRichiesta->inVisualizzazione=primoValore!=0;
    else if(Azione==4)larghezzaRichiesta->inVisualizzazione=0;
    else if(Azione==7)larghezzaRichiesta->Layout_norma=primoValore;
    else if(Azione==8)return larghezzaRichiesta->durata_VALORE;
    else if(Azione==9)return primoValore>=0&&(unsigned)primoValore<larghezzaRichiesta->durata_VALORE?larghezzaRichiesta->testo[primoValore]:-22;
    else return -22;
    if(giàVisualizzato||èVisualizzato(proprietario_oggetto,larghezzaRichiesta))scheda_Terminale(3);return 0;
}
int schermata_SMS(int proprietario_oggetto,int identificatore_VALORE,const uint32_t *dati,unsigned articolo_CONTA_NUMERI){widget_Stato *larghezzaRichiesta=elemento_VALORE(proprietario_oggetto,identificatore_VALORE);if(!larghezzaRichiesta)return -9;if(articolo_CONTA_NUMERI>127)return -22;for(unsigned indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++){unsigned codifica_dei_caratteri=dati[indiceOrdinale];if(codifica_dei_caratteri>0x10ffff||(codifica_dei_caratteri>=0xd800&&codifica_dei_caratteri<=0xdfff))return -22;}for(unsigned indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++)larghezzaRichiesta->testo[indiceOrdinale]=dati[indiceOrdinale];larghezzaRichiesta->durata_VALORE=articolo_CONTA_NUMERI;if(èVisualizzato(proprietario_oggetto,larghezzaRichiesta))scheda_Terminale(3);return 0;}

extern __typeof__(inizializzare_schermata) gui_reset __attribute__((alias("inizializzare_schermata")));
extern __typeof__(schermata_SMS) gui_text __attribute__((alias("schermata_SMS")));
extern __typeof__(schermata_puntatore) gui_pointer __attribute__((alias("schermata_puntatore")));
extern __typeof__(premiSulloSchermo) gui_key __attribute__((alias("premiSulloSchermo")));
extern __typeof__(ridisegnaSchermo) gui_redraw __attribute__((alias("ridisegnaSchermo")));
extern __typeof__(schermoVisibile) gui_visible __attribute__((alias("schermoVisibile")));
extern __typeof__(invocaSchermo) gui_call __attribute__((alias("invocaSchermo")));
