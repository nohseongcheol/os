#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include "schermata_info.h"
/* nativo 네 Finestra 합성과 UTF-8 terminale. 바뀐 영역의 Completate_VALORE 그림만 표시한다. */
#include <stdint.h>
#include <stddef.h>
typedef uintptr_t computer_Word;
extern computer_Word scheda_pixel(computer_Word,computer_Word,computer_Word),memoriaVideoDellaScheda(void);
extern void *memset(void *,int,size_t);
extern const unsigned char Terminale_tipo_di_carattere[];
#define massimoDiColonne 237
#define Cronologia_riga_CONTA_NUMERI 160
typedef struct {
    uint32_t celleDiCaratteri[Cronologia_riga_CONTA_NUMERI][massimoDiColonne]; uint8_t elencoDelleForme[Cronologia_riga_CONTA_NUMERI][massimoDiColonne];
    unsigned larghezza,altezza_VALORE,COLONNE,riga_CONTA_NUMERI,dimensioneModificata;
    unsigned attivitàAncoraAttiva,coordinata_x,Y_coordinata,riga_funzione,colonna_funzione,voceInCima,scorrere_6486617f,coloreDiPrimoPiano,coloreDiSfondo,sequenzaDiEscape,parametro_VALORE[4],parametro_INDICE,rigaSalvata,colonnaSalvata;
    unsigned risultatoSenzaSegno,interoLungoSenzaSegno,PICCOLO_VALORE,alternativa,cursoreDiTestoVisibile;
} Terminale;
static Terminale Windows_elenco[4];
static int Focus=-1,output,ordine_VALORE[4],voce_CONTA_NUMERI,trascinare_VALORE=-1,trascinare_X,trascinare_Y;
static unsigned reparto_IT_In_sospeso,elencoDeiPulsanti,PC_Vista,InserimentoHangul;
static const uint32_t coloriDeiPixel[16]={0x201a15,0x6060df,0x9dcc86,0x80cfea,0xefaf72,0xca96c9,0xceda76,0xede9df,0x858078,0x8888ff,0xb9eba7,0xa5eaff,0xffcc99,0xf0bef1,0xf0f0a0,0xffffff};
extern int schermoVisibile(int),schermata_puntatore(int,unsigned,int,int);
extern void ridisegnaSchermo(int);
static Terminale *Terminale_voce;
static unsigned carattere_wide(unsigned punto_di_codice){return punto_di_codice>=256?2:1;}
static void regioneRettangolare(unsigned coordinata_x,unsigned Y_coordinata,unsigned larghezzaRichiesta,unsigned richiesto_altezza_VALORE,unsigned coloreDelPixel){
    scheda_rettangolo_Riempi(coordinata_x,Y_coordinata,larghezzaRichiesta,richiesto_altezza_VALORE,coloreDelPixel);
}
void Terminale_glifo(unsigned coordinata_x,unsigned Y_coordinata,unsigned punto_di_codice,unsigned coloreDiPrimoPiano,unsigned coloreDiSfondo){
    unsigned larghezza=carattere_wide(punto_di_codice)*8;if(punto_di_codice==0xffffffffu)return;
    int sinistro=coordinata_x,latoSuperiore=Y_coordinata,estensioneInLarghezza=larghezza,durata_VALORE=16;
    if(!limitiDiDisegnoDellaScheda(&sinistro,&latoSuperiore,&estensioneInLarghezza,&durata_VALORE))return;
    if(punto_di_codice==' '){scheda_rettangolo_Riempi(sinistro,latoSuperiore,estensioneInLarghezza,durata_VALORE,coloreDiSfondo);return;}
    unsigned CERCA_INDICE=punto_di_codice<65536?punto_di_codice:punto_di_codice>=0x1f600&&punto_di_codice<0x1f650?65536+punto_di_codice-0x1f600:0xfffd;
    const unsigned char *tipo_di_carattere_VALORE=Terminale_tipo_di_carattere+CERCA_INDICE*32;
    for(int riga_di_ingresso=latoSuperiore;riga_di_ingresso<latoSuperiore+durata_VALORE;riga_di_ingresso++){unsigned BITS_elenco=tipo_di_carattere_VALORE[(riga_di_ingresso-Y_coordinata)*2]*256+tipo_di_carattere_VALORE[(riga_di_ingresso-Y_coordinata)*2+1];for(int slot_voce=sinistro;slot_voce<sinistro+estensioneInLarghezza;slot_voce++)scheda_pixel(slot_voce,riga_di_ingresso,(BITS_elenco&(0x8000>>(slot_voce-coordinata_x)))?coloreDiPrimoPiano:coloreDiSfondo);}
}
static void nome_tabella(unsigned coordinata_x,unsigned Y_coordinata,const char *stringa_dati,unsigned coloreDiPrimoPiano,unsigned coloreDiSfondo){while(*stringa_dati){unsigned punto_di_codice=(unsigned char)*stringa_dati++, quantitàRimanente=0;if(punto_di_codice>=0xc0){quantitàRimanente=punto_di_codice<0xe0?1:punto_di_codice<0xf0?2:3;punto_di_codice&=(1u<<(6-quantitàRimanente))-1;while(quantitàRimanente--&&*stringa_dati)punto_di_codice=(punto_di_codice<<6)|((unsigned char)*stringa_dati++&63);}Terminale_glifo(coordinata_x,Y_coordinata,punto_di_codice,coloreDiPrimoPiano,coloreDiSfondo);coordinata_x+=carattere_wide(punto_di_codice)*8;}}
static unsigned primaVoce(void){return Terminale_voce->voceInCima;}
static int inVisualizzazione(void){return Terminale_voce->attivitàAncoraAttiva&&Focus>=0&&Terminale_voce==&Windows_elenco[Focus]&&!schermoVisibile(Focus);}
static void Paint_schermata(unsigned riga_funzione,unsigned colonna_funzione){
    if(!inVisualizzazione()||riga_funzione<primaVoce()-Terminale_voce->scorrere_6486617f||riga_funzione>=primaVoce()-Terminale_voce->scorrere_6486617f+Terminale_voce->riga_CONTA_NUMERI||colonna_funzione>=Terminale_voce->COLONNE)return;
    unsigned punto_di_codice=Terminale_voce->celleDiCaratteri[riga_funzione%Cronologia_riga_CONTA_NUMERI][colonna_funzione],stringa_dati=Terminale_voce->elencoDelleForme[riga_funzione%Cronologia_riga_CONTA_NUMERI][colonna_funzione];
    if(carattere_wide(punto_di_codice)==2&&colonna_funzione+1>=Terminale_voce->COLONNE)punto_di_codice=' ';
    Terminale_glifo(Terminale_voce->coordinata_x+12+colonna_funzione*8,Terminale_voce->Y_coordinata+36+(riga_funzione-primaVoce()+Terminale_voce->scorrere_6486617f)*16,punto_di_codice?punto_di_codice:' ',coloriDeiPixel[stringa_dati&15],coloriDeiPixel[stringa_dati>>4]);
}
static void cursore_VALORE_be8150db(int mostrare_finestra){if(!inVisualizzazione()||Terminale_voce->scorrere_6486617f||Terminale_voce->colonna_funzione>=Terminale_voce->COLONNE||Terminale_voce->riga_funzione<Terminale_voce->voceInCima||Terminale_voce->riga_funzione>=Terminale_voce->voceInCima+Terminale_voce->riga_CONTA_NUMERI)return;
    if(!mostrare_finestra||!Terminale_voce->cursoreDiTestoVisibile)Paint_schermata(Terminale_voce->riga_funzione,Terminale_voce->colonna_funzione);else regioneRettangolare(Terminale_voce->coordinata_x+12+Terminale_voce->colonna_funzione*8,Terminale_voce->Y_coordinata+36+(Terminale_voce->riga_funzione-Terminale_voce->voceInCima)*16+14,8,2,coloriDeiPixel[Terminale_voce->coloreDiPrimoPiano]);}
static void Contenuto_VALORE(void){
    regioneRettangolare(Terminale_voce->coordinata_x+12,Terminale_voce->Y_coordinata+36,Terminale_voce->COLONNE*8,Terminale_voce->riga_CONTA_NUMERI*16,coloriDeiPixel[0]);
    int posizioneOrizzontale=Terminale_voce->coordinata_x+12,Verticale_funzione=Terminale_voce->Y_coordinata+36,estensioneInLarghezza=Terminale_voce->COLONNE*8,durata_VALORE=Terminale_voce->riga_CONTA_NUMERI*16;
    if(limitiDiDisegnoDellaScheda(&posizioneOrizzontale,&Verticale_funzione,&estensioneInLarghezza,&durata_VALORE)){
    unsigned primaRiga=(Verticale_funzione-Terminale_voce->Y_coordinata-36)/16,ultimaRiga=(Verticale_funzione+durata_VALORE-Terminale_voce->Y_coordinata-36+15)/16;
    unsigned primaPosizioneLibera=(posizioneOrizzontale-Terminale_voce->coordinata_x-12)/8,ultimaPosizioneDisponibile=(posizioneOrizzontale+estensioneInLarghezza-Terminale_voce->coordinata_x-12+7)/8;
    if(primaPosizioneLibera)primaPosizioneLibera--; /* 잘림 limite_VALORE 왼쪽에서 시작한 두 slot_voce 글자도 그린다. */
    for(unsigned valoreRestituito=primaRiga;valoreRestituito<ultimaRiga;valoreRestituito++)for(unsigned punto_di_codice=primaPosizioneLibera;punto_di_codice<ultimaPosizioneDisponibile;punto_di_codice++){
        unsigned riga_funzione=primaVoce()-Terminale_voce->scorrere_6486617f+valoreRestituito,carattere_VALORE=Terminale_voce->celleDiCaratteri[riga_funzione%Cronologia_riga_CONTA_NUMERI][punto_di_codice],stringa_dati=Terminale_voce->elencoDelleForme[riga_funzione%Cronologia_riga_CONTA_NUMERI][punto_di_codice];
        if(carattere_wide(carattere_VALORE)==2&&punto_di_codice+1>=Terminale_voce->COLONNE)carattere_VALORE=' ';
        if((carattere_VALORE==0||carattere_VALORE==' ')&&(stringa_dati>>4)==0)continue;
        Terminale_glifo(Terminale_voce->coordinata_x+12+punto_di_codice*8,Terminale_voce->Y_coordinata+36+valoreRestituito*16,carattere_VALORE?carattere_VALORE:' ',coloriDeiPixel[stringa_dati&15],coloriDeiPixel[stringa_dati>>4]);
    }}
    nome_tabella(Terminale_voce->coordinata_x+12,Terminale_voce->Y_coordinata+Terminale_voce->altezza_VALORE-18,Terminale_voce->scorrere_6486617f?"PgDn: recent output":Terminale_voce->larghezza>=500?"F6: next | Corner + left drag: resize":"Corner + left drag: resize",0xece8e2,0x403127);cursore_VALORE_be8150db(1);
}
static void esecuzione_frame(int identificatore_VALORE){
    Terminale_voce=&Windows_elenco[identificatore_VALORE];
    int posizioneOrizzontale=Terminale_voce->coordinata_x,Verticale_funzione=Terminale_voce->Y_coordinata,estensioneInLarghezza=Terminale_voce->larghezza,durata_VALORE=Terminale_voce->altezza_VALORE;
    if(!limitiDiDisegnoDellaScheda(&posizioneOrizzontale,&Verticale_funzione,&estensioneInLarghezza,&durata_VALORE))return;
    regioneRettangolare(Terminale_voce->coordinata_x,Terminale_voce->Y_coordinata,Terminale_voce->larghezza,Terminale_voce->altezza_VALORE,0x403127);
    unsigned coloreDelPixel=identificatore_VALORE==Focus?0x905020:0x604438;regioneRettangolare(Terminale_voce->coordinata_x,Terminale_voce->Y_coordinata,Terminale_voce->larghezza,30,coloreDelPixel);
    nome_tabella(Terminale_voce->coordinata_x+12,Terminale_voce->Y_coordinata+7,"JKOROS Terminal",0xffffff,coloreDelPixel);
    char valoreNumerico[2]={(char)('1'+identificatore_VALORE),0};nome_tabella(Terminale_voce->coordinata_x+148,Terminale_voce->Y_coordinata+7,valoreNumerico,0xffffff,coloreDelPixel);
    nome_tabella(Terminale_voce->coordinata_x+240,Terminale_voce->Y_coordinata+7,Terminale_voce->larghezza>=500?(InserimentoHangul?"[IT] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(InserimentoHangul?"[IT]":"[EN]"),0xffffff,coloreDelPixel);
    regioneRettangolare(Terminale_voce->coordinata_x+Terminale_voce->larghezza-32,Terminale_voce->Y_coordinata+4,26,22,0x5555b8);nome_tabella(Terminale_voce->coordinata_x+Terminale_voce->larghezza-24,Terminale_voce->Y_coordinata+7,"X",0xffffff,0x5555b8);
    Contenuto_VALORE();
}
static void Disegno_scena(void){
    if(!PC_Vista)return;regioneRettangolare(0,0,larghezzaDelloSchermoDellaScheda(),scheda_schermata_altezza(),0x302018);regioneRettangolare(0,0,larghezzaDelloSchermoDellaScheda(),32,0x403127);
    regioneRettangolare(6,4,136,24,0x905020);nome_tabella(14,8,"+ New terminal",0xffffff,0x905020);
    for(int indiceOrdinale=0;indiceOrdinale<4;indiceOrdinale++)if(Windows_elenco[indiceOrdinale].attivitàAncoraAttiva){unsigned punto_di_codice=Focus==indiceOrdinale?0x905020:0x604438;regioneRettangolare(154+indiceOrdinale*112,4,106,24,punto_di_codice);nome_tabella(160+indiceOrdinale*112,8,"Terminal",0xffffff,punto_di_codice);char stringa_dati[2]={(char)('1'+indiceOrdinale),0};nome_tabella(232+indiceOrdinale*112,8,stringa_dati,0xffffff,punto_di_codice);}
    if(!voce_CONTA_NUMERI)nome_tabella(140,210,"Click + New terminal to start",0xede9df,0x302018);
    for(int indiceOrdinale=0;indiceOrdinale<voce_CONTA_NUMERI;indiceOrdinale++)esecuzione_frame(ordine_VALORE[indiceOrdinale]);ridisegnaSchermo(Focus);Terminale_voce=&Windows_elenco[output];
}
static void Paint_area(int posizioneOrizzontale,int Verticale_funzione,int estensioneInLarghezza,int durata_VALORE){
    if(!PC_Vista||!limitiDiDisegnoDellaScheda(&posizioneOrizzontale,&Verticale_funzione,&estensioneInLarghezza,&durata_VALORE))return;
    for(int riga_di_ingresso=Verticale_funzione;riga_di_ingresso<Verticale_funzione+durata_VALORE;riga_di_ingresso+=32){
        int banda_altezza=Verticale_funzione+durata_VALORE-riga_di_ingresso;if(banda_altezza>32)banda_altezza=32;
        if(scheda_START_disegno(posizioneOrizzontale,riga_di_ingresso,estensioneInLarghezza,banda_altezza)){Disegno_scena();scheda_Fine_disegno();}
    }
}
static void ridisegnaOra(void){Paint_area(0,0,larghezzaDelloSchermoDellaScheda(),scheda_schermata_altezza());}
/* 서로 겹치지 않는 새 Finestra 영역과 Indietro_articolo 자리의 네 띠를 복구한다. */
static void disegnaBordiDellaFinestra(int posizioneOrizzontale,int Verticale_funzione,int estensioneInLarghezza,int durata_VALORE,Terminale *Finestra){
    int sinistro=posizioneOrizzontale>(int)Finestra->coordinata_x?posizioneOrizzontale:(int)Finestra->coordinata_x;
    int latoSuperiore=Verticale_funzione>(int)Finestra->Y_coordinata?Verticale_funzione:(int)Finestra->Y_coordinata;
    int DESTRA=posizioneOrizzontale+estensioneInLarghezza<(int)(Finestra->coordinata_x+Finestra->larghezza)?posizioneOrizzontale+estensioneInLarghezza:(int)(Finestra->coordinata_x+Finestra->larghezza);
    int latoInferiore=Verticale_funzione+durata_VALORE<(int)(Finestra->Y_coordinata+Finestra->altezza_VALORE)?Verticale_funzione+durata_VALORE:(int)(Finestra->Y_coordinata+Finestra->altezza_VALORE);
    Paint_area(Finestra->coordinata_x,Finestra->Y_coordinata,Finestra->larghezza,Finestra->altezza_VALORE);
    if(sinistro>=DESTRA||latoSuperiore>=latoInferiore){Paint_area(posizioneOrizzontale,Verticale_funzione,estensioneInLarghezza,durata_VALORE);return;}
    Paint_area(posizioneOrizzontale,Verticale_funzione,estensioneInLarghezza,latoSuperiore-Verticale_funzione);
    Paint_area(posizioneOrizzontale,latoInferiore,estensioneInLarghezza,Verticale_funzione+durata_VALORE-latoInferiore);
    Paint_area(posizioneOrizzontale,latoSuperiore,sinistro-posizioneOrizzontale,latoInferiore-latoSuperiore);
    Paint_area(DESTRA,latoSuperiore,posizioneOrizzontale+estensioneInLarghezza-DESTRA,latoInferiore-latoSuperiore);
}
static void segnale_Focus(void){reparto_IT_In_sospeso=(reparto_IT_In_sospeso&~15u)|(unsigned)(Focus+1)|0x10000;}
void Terminale_input_MODA(unsigned linguaCoreana){
    InserimentoHangul=linguaCoreana!=0;
    /* Update title bars only: a mode switch must not erase an EL0 drawing. */
    if(Focus>=0){
        Terminale *finestra_voce=&Windows_elenco[Focus];
        nome_tabella(finestra_voce->coordinata_x+240,finestra_voce->Y_coordinata+7,finestra_voce->larghezza>=500?(InserimentoHangul?"[IT] F9 / Shift+Space":"[EN] F9 / Shift+Space"):(InserimentoHangul?"[IT]":"[EN]"),0xffffff,0x905020);
    }
}
static void portaInPrimoPiano(int identificatore_VALORE){if(identificatore_VALORE<0||identificatore_VALORE>=4||!Windows_elenco[identificatore_VALORE].attivitàAncoraAttiva)return;int Regolari_funzione=0;while(Regolari_funzione<voce_CONTA_NUMERI&&ordine_VALORE[Regolari_funzione]!=identificatore_VALORE)Regolari_funzione++;for(;Regolari_funzione+1<voce_CONTA_NUMERI;Regolari_funzione++)ordine_VALORE[Regolari_funzione]=ordine_VALORE[Regolari_funzione+1];ordine_VALORE[voce_CONTA_NUMERI-1]=identificatore_VALORE;Focus=identificatore_VALORE;segnale_Focus();ridisegnaOra();}
static void spazio(unsigned riga_funzione){for(unsigned punto_di_codice=0;punto_di_codice<massimoDiColonne;punto_di_codice++){Terminale_voce->celleDiCaratteri[riga_funzione%Cronologia_riga_CONTA_NUMERI][punto_di_codice]=0;Terminale_voce->elencoDelleForme[riga_funzione%Cronologia_riga_CONTA_NUMERI][punto_di_codice]=Terminale_voce->coloreDiPrimoPiano|(Terminale_voce->coloreDiSfondo<<4);}}
static void liquidare_Sommario(void){Terminale_voce->riga_funzione=Terminale_voce->colonna_funzione=Terminale_voce->voceInCima=Terminale_voce->scorrere_6486617f=0;for(unsigned valoreRestituito=0;valoreRestituito<Cronologia_riga_CONTA_NUMERI;valoreRestituito++)spazio(valoreRestituito);if(inVisualizzazione())Contenuto_VALORE();}
static int Crea_voce(void){
    if(!memoriaVideoDellaScheda())return -19;int identificatore_VALORE=0;while(identificatore_VALORE<4&&Windows_elenco[identificatore_VALORE].attivitàAncoraAttiva)identificatore_VALORE++;if(identificatore_VALORE==4)return -28;
    PC_Vista=1;Terminale_voce=&Windows_elenco[identificatore_VALORE];memset(Terminale_voce,0,sizeof(*Terminale_voce));Terminale_voce->attivitàAncoraAttiva=1;Terminale_voce->larghezza=568;Terminale_voce->altezza_VALORE=360;Terminale_voce->COLONNE=68;Terminale_voce->riga_CONTA_NUMERI=19;Terminale_voce->coordinata_x=12+identificatore_VALORE*16;Terminale_voce->Y_coordinata=48+identificatore_VALORE*18;Terminale_voce->coloreDiPrimoPiano=7;Terminale_voce->cursoreDiTestoVisibile=1;
    for(unsigned valoreRestituito=0;valoreRestituito<Cronologia_riga_CONTA_NUMERI;valoreRestituito++)spazio(valoreRestituito);ordine_VALORE[voce_CONTA_NUMERI++]=identificatore_VALORE;Focus=identificatore_VALORE;reparto_IT_In_sospeso|=1u<<(4+identificatore_VALORE);segnale_Focus();ridisegnaOra();return identificatore_VALORE+1;
}
static void Chiudi_finestra(int identificatore_VALORE){
    if(identificatore_VALORE<0||identificatore_VALORE>=4||!Windows_elenco[identificatore_VALORE].attivitàAncoraAttiva)return;Windows_elenco[identificatore_VALORE].attivitàAncoraAttiva=0;reparto_IT_In_sospeso|=1u<<(8+identificatore_VALORE);
    int Regolari_funzione=0;while(Regolari_funzione<voce_CONTA_NUMERI&&ordine_VALORE[Regolari_funzione]!=identificatore_VALORE)Regolari_funzione++;for(;Regolari_funzione+1<voce_CONTA_NUMERI;Regolari_funzione++)ordine_VALORE[Regolari_funzione]=ordine_VALORE[Regolari_funzione+1];voce_CONTA_NUMERI--;
    if(Focus==identificatore_VALORE)Focus=voce_CONTA_NUMERI?ordine_VALORE[voce_CONTA_NUMERI-1]:-1;segnale_Focus();ridisegnaOra();
}
static void cambioDiRiga(void){Terminale_voce->colonna_funzione=0;Terminale_voce->riga_funzione++;if(Terminale_voce->riga_funzione>=Terminale_voce->voceInCima+Terminale_voce->riga_CONTA_NUMERI){Terminale_voce->voceInCima++;spazio(Terminale_voce->riga_funzione);if(inVisualizzazione())Contenuto_VALORE();}}
static void punto_di_codice_451f2815(unsigned punto_di_codice){
    if(punto_di_codice==13){Terminale_voce->colonna_funzione=0;return;}if(punto_di_codice==10){cambioDiRiga();return;}if(punto_di_codice==8){if(Terminale_voce->colonna_funzione)Terminale_voce->colonna_funzione--;return;}
    if(punto_di_codice==9){unsigned articolo_CONTA_NUMERI=8-Terminale_voce->colonna_funzione%8;while(articolo_CONTA_NUMERI--)punto_di_codice_451f2815(' ');return;}if(punto_di_codice<32||punto_di_codice==127)return;
    unsigned larghezzaRichiesta=carattere_wide(punto_di_codice);if(Terminale_voce->colonna_funzione+larghezzaRichiesta>Terminale_voce->COLONNE)cambioDiRiga();
    if(Terminale_voce->celleDiCaratteri[Terminale_voce->riga_funzione%Cronologia_riga_CONTA_NUMERI][Terminale_voce->colonna_funzione]==0xffffffffu&&Terminale_voce->colonna_funzione){Terminale_voce->celleDiCaratteri[Terminale_voce->riga_funzione%Cronologia_riga_CONTA_NUMERI][Terminale_voce->colonna_funzione-1]=' ';Paint_schermata(Terminale_voce->riga_funzione,Terminale_voce->colonna_funzione-1);}
    if(carattere_wide(Terminale_voce->celleDiCaratteri[Terminale_voce->riga_funzione%Cronologia_riga_CONTA_NUMERI][Terminale_voce->colonna_funzione])==2&&Terminale_voce->colonna_funzione+1<Terminale_voce->COLONNE){Terminale_voce->celleDiCaratteri[Terminale_voce->riga_funzione%Cronologia_riga_CONTA_NUMERI][Terminale_voce->colonna_funzione+1]=' ';Paint_schermata(Terminale_voce->riga_funzione,Terminale_voce->colonna_funzione+1);}
    Terminale_voce->celleDiCaratteri[Terminale_voce->riga_funzione%Cronologia_riga_CONTA_NUMERI][Terminale_voce->colonna_funzione]=punto_di_codice;Terminale_voce->elencoDelleForme[Terminale_voce->riga_funzione%Cronologia_riga_CONTA_NUMERI][Terminale_voce->colonna_funzione]=Terminale_voce->coloreDiPrimoPiano|(Terminale_voce->coloreDiSfondo<<4);
    if(larghezzaRichiesta==2)Terminale_voce->celleDiCaratteri[Terminale_voce->riga_funzione%Cronologia_riga_CONTA_NUMERI][Terminale_voce->colonna_funzione+1]=0xffffffffu;
    Paint_schermata(Terminale_voce->riga_funzione,Terminale_voce->colonna_funzione);Terminale_voce->colonna_funzione+=larghezzaRichiesta;
}
static void handle_codice_di_controllo(unsigned punto_di_codice){
    unsigned articolo_CONTA_NUMERI=Terminale_voce->parametro_VALORE[0]?Terminale_voce->parametro_VALORE[0]:1;
    if(punto_di_codice=='m')for(unsigned indiceOrdinale=0;indiceOrdinale<=Terminale_voce->parametro_INDICE;indiceOrdinale++){unsigned dati_funzione=Terminale_voce->parametro_VALORE[indiceOrdinale];if(!dati_funzione){Terminale_voce->coloreDiPrimoPiano=7;Terminale_voce->coloreDiSfondo=0;}if(dati_funzione==1&&Terminale_voce->coloreDiPrimoPiano<8)Terminale_voce->coloreDiPrimoPiano+=8;if(dati_funzione==7){unsigned mantenere_VALORE=Terminale_voce->coloreDiPrimoPiano;Terminale_voce->coloreDiPrimoPiano=Terminale_voce->coloreDiSfondo;Terminale_voce->coloreDiSfondo=mantenere_VALORE;}if(dati_funzione>=30&&dati_funzione<=37)Terminale_voce->coloreDiPrimoPiano=dati_funzione-30;if(dati_funzione>=90&&dati_funzione<=97)Terminale_voce->coloreDiPrimoPiano=dati_funzione-90+8;if(dati_funzione>=40&&dati_funzione<=47)Terminale_voce->coloreDiSfondo=dati_funzione-40;if(dati_funzione>=100&&dati_funzione<=107)Terminale_voce->coloreDiSfondo=dati_funzione-100+8;if(dati_funzione==39)Terminale_voce->coloreDiPrimoPiano=7;if(dati_funzione==49)Terminale_voce->coloreDiSfondo=0;}
    if(punto_di_codice=='J'&&(Terminale_voce->parametro_VALORE[0]==2||Terminale_voce->parametro_VALORE[0]==3))liquidare_Sommario();
    if(punto_di_codice=='K'){unsigned posizioneDiPartenza=Terminale_voce->parametro_VALORE[0]==2?0:Terminale_voce->colonna_funzione,posizioneDiArrivo=Terminale_voce->parametro_VALORE[0]==1?Terminale_voce->colonna_funzione+1:Terminale_voce->COLONNE;if(Terminale_voce->parametro_VALORE[0]==1)posizioneDiPartenza=0;for(unsigned indiceOrdinale=posizioneDiPartenza;indiceOrdinale<posizioneDiArrivo&&indiceOrdinale<Terminale_voce->COLONNE;indiceOrdinale++){
        unsigned riga_VALORE=Terminale_voce->riga_funzione%Cronologia_riga_CONTA_NUMERI,carattere_VALORE=Terminale_voce->celleDiCaratteri[riga_VALORE][indiceOrdinale],forma_VALORE=Terminale_voce->coloreDiPrimoPiano|(Terminale_voce->coloreDiSfondo<<4);
        /* 넓은 vi 화면에서도 이미 빈 칸의 tipo_di_carattere_VALORE 화소를 되풀이해 칠하지 않는다. */
        int èModificato=(carattere_VALORE!=0&&carattere_VALORE!=' ')||Terminale_voce->elencoDelleForme[riga_VALORE][indiceOrdinale]!=forma_VALORE;
        Terminale_voce->celleDiCaratteri[riga_VALORE][indiceOrdinale]=' ';Terminale_voce->elencoDelleForme[riga_VALORE][indiceOrdinale]=forma_VALORE;
        if(èModificato)Paint_schermata(Terminale_voce->riga_funzione,indiceOrdinale);
    }}
    if(punto_di_codice=='D')Terminale_voce->colonna_funzione=articolo_CONTA_NUMERI>Terminale_voce->colonna_funzione?0:Terminale_voce->colonna_funzione-articolo_CONTA_NUMERI;if(punto_di_codice=='C')Terminale_voce->colonna_funzione=Terminale_voce->colonna_funzione+articolo_CONTA_NUMERI>=Terminale_voce->COLONNE?Terminale_voce->COLONNE-1:Terminale_voce->colonna_funzione+articolo_CONTA_NUMERI;
    if(punto_di_codice=='G')Terminale_voce->colonna_funzione=articolo_CONTA_NUMERI>Terminale_voce->COLONNE?Terminale_voce->COLONNE-1:articolo_CONTA_NUMERI-1;if(punto_di_codice=='A')Terminale_voce->riga_funzione=articolo_CONTA_NUMERI>Terminale_voce->riga_funzione-Terminale_voce->voceInCima?Terminale_voce->voceInCima:Terminale_voce->riga_funzione-articolo_CONTA_NUMERI;
    if(punto_di_codice=='B')Terminale_voce->riga_funzione=Terminale_voce->riga_funzione+articolo_CONTA_NUMERI>=Terminale_voce->voceInCima+Terminale_voce->riga_CONTA_NUMERI?Terminale_voce->voceInCima+Terminale_voce->riga_CONTA_NUMERI-1:Terminale_voce->riga_funzione+articolo_CONTA_NUMERI;
    if(punto_di_codice=='H'||punto_di_codice=='f'){Terminale_voce->riga_funzione=Terminale_voce->voceInCima+(articolo_CONTA_NUMERI>Terminale_voce->riga_CONTA_NUMERI?Terminale_voce->riga_CONTA_NUMERI:articolo_CONTA_NUMERI)-1;unsigned coordinata_x=Terminale_voce->parametro_VALORE[1]?Terminale_voce->parametro_VALORE[1]:1;Terminale_voce->colonna_funzione=(coordinata_x>Terminale_voce->COLONNE?Terminale_voce->COLONNE:coordinata_x)-1;}
    if(punto_di_codice=='s'){Terminale_voce->rigaSalvata=Terminale_voce->riga_funzione;Terminale_voce->colonnaSalvata=Terminale_voce->colonna_funzione;}if(punto_di_codice=='u'){Terminale_voce->riga_funzione=Terminale_voce->rigaSalvata;Terminale_voce->colonna_funzione=Terminale_voce->colonnaSalvata<Terminale_voce->COLONNE?Terminale_voce->colonnaSalvata:Terminale_voce->COLONNE-1;}
    if((punto_di_codice=='h'||punto_di_codice=='l')&&Terminale_voce->parametro_VALORE[0]==25)Terminale_voce->cursoreDiTestoVisibile=punto_di_codice=='h';
}
void Terminale_byte(unsigned SECONDO_VALORE){
    Terminale_voce=&Windows_elenco[output];if(!Terminale_voce->attivitàAncoraAttiva)return;cursore_VALORE_be8150db(0);if(Terminale_voce->scorrere_6486617f){Terminale_voce->scorrere_6486617f=0;if(inVisualizzazione())Contenuto_VALORE();}
    if(Terminale_voce->sequenzaDiEscape==1){Terminale_voce->sequenzaDiEscape=SECONDO_VALORE=='['?2:0;Terminale_voce->parametro_INDICE=0;for(unsigned indiceOrdinale=0;indiceOrdinale<4;indiceOrdinale++)Terminale_voce->parametro_VALORE[indiceOrdinale]=0;}
    else if(Terminale_voce->sequenzaDiEscape==2){if(SECONDO_VALORE=='?'){}else if(SECONDO_VALORE>='0'&&SECONDO_VALORE<='9'){if(Terminale_voce->parametro_VALORE[Terminale_voce->parametro_INDICE]<10000)Terminale_voce->parametro_VALORE[Terminale_voce->parametro_INDICE]=Terminale_voce->parametro_VALORE[Terminale_voce->parametro_INDICE]*10+SECONDO_VALORE-'0';}else if(SECONDO_VALORE==';'&&Terminale_voce->parametro_INDICE<3)Terminale_voce->parametro_INDICE++;else{handle_codice_di_controllo(SECONDO_VALORE);Terminale_voce->sequenzaDiEscape=0;}}
    else if(SECONDO_VALORE==27){Terminale_voce->interoLungoSenzaSegno=0;Terminale_voce->sequenzaDiEscape=1;}else{
        if(Terminale_voce->interoLungoSenzaSegno&&(SECONDO_VALORE&0xc0)!=0x80){Terminale_voce->interoLungoSenzaSegno=0;punto_di_codice_451f2815(0xfffd);}
        if(Terminale_voce->interoLungoSenzaSegno){Terminale_voce->risultatoSenzaSegno=Terminale_voce->risultatoSenzaSegno*64+(SECONDO_VALORE&63);if(--Terminale_voce->interoLungoSenzaSegno==0)punto_di_codice_451f2815(Terminale_voce->risultatoSenzaSegno<Terminale_voce->PICCOLO_VALORE||Terminale_voce->risultatoSenzaSegno>0x10ffff||(Terminale_voce->risultatoSenzaSegno>=0xd800&&Terminale_voce->risultatoSenzaSegno<=0xdfff)?0xfffd:Terminale_voce->risultatoSenzaSegno);}
        else if(SECONDO_VALORE<128)punto_di_codice_451f2815(SECONDO_VALORE);else if(SECONDO_VALORE>=0xc2&&SECONDO_VALORE<=0xf4){Terminale_voce->interoLungoSenzaSegno=SECONDO_VALORE<0xe0?1:SECONDO_VALORE<0xf0?2:3;Terminale_voce->risultatoSenzaSegno=SECONDO_VALORE&((1u<<(6-Terminale_voce->interoLungoSenzaSegno))-1);Terminale_voce->PICCOLO_VALORE=Terminale_voce->interoLungoSenzaSegno==1?128:Terminale_voce->interoLungoSenzaSegno==2?2048:65536;}else punto_di_codice_451f2815(0xfffd);
    }cursore_VALORE_be8150db(1);
}
int Terminale_In_sospeso(void){return reparto_IT_In_sospeso!=0;}
/* valoreDellAngolo INDICE: 1 좌상, 2 우상, 3 좌하, 4 우하. */
static int ridimensionare_trascinare=-1,angoloAfferrato,coordinataOrizzontaleAfferrata,coordinataVerticaleAfferrata,posizioneOrizzontaleIniziale,posizioneVerticaleIniziale,larghezzaIniziale,altezzaIniziale;
static int finestraPuntata(int posizioneOrizzontale,int Verticale_funzione) {
    for(int SEQUENZA_VALORE=voce_CONTA_NUMERI-1;SEQUENZA_VALORE>=0;SEQUENZA_VALORE--){
        int identificatore_VALORE=ordine_VALORE[SEQUENZA_VALORE];Terminale *Finestra=&Windows_elenco[identificatore_VALORE];
        if(posizioneOrizzontale>=(int)Finestra->coordinata_x&&Verticale_funzione>=(int)Finestra->Y_coordinata&&
           posizioneOrizzontale<(int)(Finestra->coordinata_x+Finestra->larghezza)&&Verticale_funzione<(int)(Finestra->Y_coordinata+Finestra->altezza_VALORE))return identificatore_VALORE;
    }return -1;
}
static int trovaAngolo(int identificatore_VALORE,int posizioneOrizzontale,int Verticale_funzione) {
    if(identificatore_VALORE<0)return 0;Terminale *Finestra=&Windows_elenco[identificatore_VALORE];
    int sinistro=posizioneOrizzontale<(int)Finestra->coordinata_x+8,DESTRA=posizioneOrizzontale>=(int)(Finestra->coordinata_x+Finestra->larghezza)-8;
    int latoSuperiore=Verticale_funzione<(int)Finestra->Y_coordinata+8,latoInferiore=Verticale_funzione>=(int)(Finestra->Y_coordinata+Finestra->altezza_VALORE)-8;
    return (sinistro||DESTRA)&&(latoSuperiore||latoInferiore)?1+DESTRA+latoInferiore*2:0;
}
static int separatore_VALORE(int VALORE,int minimo,int massimo){return VALORE<minimo?minimo:VALORE>massimo?massimo:VALORE;}
static void spostare_ridimensionare(int posizioneOrizzontale,int Verticale_funzione) {
    Terminale *Finestra=&Windows_elenco[ridimensionare_trascinare];int sinistro=posizioneOrizzontaleIniziale,latoSuperiore=posizioneVerticaleIniziale,DESTRA=posizioneOrizzontaleIniziale+larghezzaIniziale,latoInferiore=posizioneVerticaleIniziale+altezzaIniziale;
    if(angoloAfferrato==1||angoloAfferrato==3)sinistro=separatore_VALORE(posizioneOrizzontaleIniziale+posizioneOrizzontale-coordinataOrizzontaleAfferrata,0,DESTRA-360);
    else DESTRA=separatore_VALORE(posizioneOrizzontaleIniziale+larghezzaIniziale+posizioneOrizzontale-coordinataOrizzontaleAfferrata,sinistro+360,larghezzaDelloSchermoDellaScheda());
    if(angoloAfferrato<=2)latoSuperiore=separatore_VALORE(posizioneVerticaleIniziale+Verticale_funzione-coordinataVerticaleAfferrata,34,latoInferiore-216);
    else latoInferiore=separatore_VALORE(posizioneVerticaleIniziale+altezzaIniziale+Verticale_funzione-coordinataVerticaleAfferrata,latoSuperiore+216,scheda_schermata_altezza());
    unsigned COLONNE=(DESTRA-sinistro-24)/8,riga_CONTA_NUMERI=(latoInferiore-latoSuperiore-56)/16;
    if(Finestra->COLONNE!=COLONNE||Finestra->riga_CONTA_NUMERI!=riga_CONTA_NUMERI){
        Finestra->dimensioneModificata=1;Finestra->COLONNE=COLONNE;Finestra->riga_CONTA_NUMERI=riga_CONTA_NUMERI;
        if(Finestra->colonna_funzione>=COLONNE)Finestra->colonna_funzione=COLONNE-1;
        if(Finestra->riga_funzione>=Finestra->voceInCima+riga_CONTA_NUMERI)Finestra->voceInCima=Finestra->riga_funzione-riga_CONTA_NUMERI+1;
        unsigned limiteDiCapacità=Finestra->voceInCima;if(limiteDiCapacità>Cronologia_riga_CONTA_NUMERI-riga_CONTA_NUMERI)limiteDiCapacità=Cronologia_riga_CONTA_NUMERI-riga_CONTA_NUMERI;
        if(Finestra->scorrere_6486617f>limiteDiCapacità)Finestra->scorrere_6486617f=limiteDiCapacità;
    }
    int posizioneOrizzontalePrecedente=Finestra->coordinata_x,posizioneVerticalePrecedente=Finestra->Y_coordinata,larghezzaPrecedente=Finestra->larghezza,lunghezzaPrecedente=Finestra->altezza_VALORE;
    if(posizioneOrizzontalePrecedente==sinistro&&posizioneVerticalePrecedente==latoSuperiore&&larghezzaPrecedente==DESTRA-sinistro&&lunghezzaPrecedente==latoInferiore-latoSuperiore)return;
    Finestra->coordinata_x=sinistro;Finestra->Y_coordinata=latoSuperiore;Finestra->larghezza=DESTRA-sinistro;Finestra->altezza_VALORE=latoInferiore-latoSuperiore;
    disegnaBordiDellaFinestra(posizioneOrizzontalePrecedente,posizioneVerticalePrecedente,larghezzaPrecedente,lunghezzaPrecedente,Finestra);
}
void Terminale_puntatore(unsigned Avanti_articolo,int coordinata_x,int Y_coordinata){
    unsigned èPremuto=Avanti_articolo&~elencoDeiPulsanti;elencoDeiPulsanti=Avanti_articolo;
    if(!PC_Vista){trascinare_VALORE=-1;ridimensionare_trascinare=-1;scheda_puntatore(coordinata_x,Y_coordinata,1);return;}
    if(!(Avanti_articolo&1)){trascinare_VALORE=-1;ridimensionare_trascinare=-1;}
    if(ridimensionare_trascinare>=0&&!Windows_elenco[ridimensionare_trascinare].attivitàAncoraAttiva)ridimensionare_trascinare=-1;
    if(trascinare_VALORE>=0&&!Windows_elenco[trascinare_VALORE].attivitàAncoraAttiva)trascinare_VALORE=-1;
    if(ridimensionare_trascinare>=0){
        spostare_ridimensionare(coordinata_x,Y_coordinata);scheda_puntatore(coordinata_x,Y_coordinata,angoloAfferrato==1||angoloAfferrato==4?2:3);return;
    }
    scheda_puntatore(coordinata_x,Y_coordinata,1);
    if(trascinare_VALORE>=0){
        Terminale *Finestra=&Windows_elenco[trascinare_VALORE];
        int posizioneOrizzontalePrecedente=Finestra->coordinata_x,posizioneVerticalePrecedente=Finestra->Y_coordinata;
        Finestra->coordinata_x=separatore_VALORE(coordinata_x-trascinare_X,0,larghezzaDelloSchermoDellaScheda()-Finestra->larghezza);
        Finestra->Y_coordinata=separatore_VALORE(Y_coordinata-trascinare_Y,34,scheda_schermata_altezza()-Finestra->altezza_VALORE);
        if(posizioneOrizzontalePrecedente!=(int)Finestra->coordinata_x||posizioneVerticalePrecedente!=(int)Finestra->Y_coordinata)disegnaBordiDellaFinestra(posizioneOrizzontalePrecedente,posizioneVerticalePrecedente,Finestra->larghezza,Finestra->altezza_VALORE,Finestra);
        return;
    }
    extern int schermata_sovrimpressione(int,int,int);
    if(schermata_sovrimpressione(Focus,coordinata_x,Y_coordinata)){schermata_puntatore(Focus,èPremuto,coordinata_x,Y_coordinata);return;}
    int identificatore_VALORE=finestraPuntata(coordinata_x,Y_coordinata),valoreDellAngolo=trovaAngolo(identificatore_VALORE,coordinata_x,Y_coordinata);
    if(valoreDellAngolo)scheda_puntatore(coordinata_x,Y_coordinata,valoreDellAngolo==1||valoreDellAngolo==4?2:3);
    if(èPremuto&1){
        if(valoreDellAngolo){
            Terminale *Finestra=&Windows_elenco[identificatore_VALORE];ridimensionare_trascinare=identificatore_VALORE;angoloAfferrato=valoreDellAngolo;coordinataOrizzontaleAfferrata=coordinata_x;coordinataVerticaleAfferrata=Y_coordinata;
            posizioneOrizzontaleIniziale=Finestra->coordinata_x;posizioneVerticaleIniziale=Finestra->Y_coordinata;larghezzaIniziale=Finestra->larghezza;altezzaIniziale=Finestra->altezza_VALORE;
            if(identificatore_VALORE!=Focus)portaInPrimoPiano(identificatore_VALORE);return;
        }
        if(Y_coordinata<32&&coordinata_x>=6&&coordinata_x<142){Crea_voce();return;}
        if(Y_coordinata<32&&coordinata_x>=154&&coordinata_x<602){portaInPrimoPiano((coordinata_x-154)/112);return;}
        if(identificatore_VALORE>=0){
            Terminale *Finestra=&Windows_elenco[identificatore_VALORE];
            if(Y_coordinata<(int)Finestra->Y_coordinata+30&&coordinata_x>=(int)(Finestra->coordinata_x+Finestra->larghezza)-32){Chiudi_finestra(identificatore_VALORE);return;}
            if(identificatore_VALORE!=Focus)portaInPrimoPiano(identificatore_VALORE);
            if(Y_coordinata<(int)Finestra->Y_coordinata+30){trascinare_VALORE=identificatore_VALORE;trascinare_X=coordinata_x-Finestra->coordinata_x;trascinare_Y=Y_coordinata-Finestra->Y_coordinata;}return;
        }
    }
    if(Focus>=0&&(èPremuto&(8|16))){Terminale_voce=&Windows_elenco[Focus];if(èPremuto&8){unsigned limiteDiCapacità=Terminale_voce->voceInCima;if(limiteDiCapacità>Cronologia_riga_CONTA_NUMERI-Terminale_voce->riga_CONTA_NUMERI)limiteDiCapacità=Cronologia_riga_CONTA_NUMERI-Terminale_voce->riga_CONTA_NUMERI;Terminale_voce->scorrere_6486617f=Terminale_voce->scorrere_6486617f+9>limiteDiCapacità?limiteDiCapacità:Terminale_voce->scorrere_6486617f+9;}else Terminale_voce->scorrere_6486617f=Terminale_voce->scorrere_6486617f<9?0:Terminale_voce->scorrere_6486617f-9;ridisegnaOra();}
}
void scorciatoiaDelTerminale(unsigned valoreDelTastoPremuto){if(valoreDelTastoPremuto==1)Crea_voce();if(valoreDelTastoPremuto==2&&voce_CONTA_NUMERI)portaInPrimoPiano(ordine_VALORE[0]);if(valoreDelTastoPremuto==3)Chiudi_finestra(Focus);}
computer_Word scheda_Terminale(computer_Word Azione){
    if(Azione==300){if(!Windows_elenco[output].attivitàAncoraAttiva)return Crea_voce();PC_Vista=1;ridisegnaOra();return 0;}
    if(Azione==0){Chiudi_finestra(Focus);return 0;}if(Azione==1)return (uint32_t)Crea_voce();if(Azione==2)return Focus>=0;
    if(Azione==9){PC_Vista=0;return 0;}if(Azione==7)return voce_CONTA_NUMERI;if(Azione==10)return Focus+1;if(Azione==11)return output;
    if(Azione==13){Terminale *Finestra=&Windows_elenco[output];return Finestra->attivitàAncoraAttiva?(Finestra->riga_CONTA_NUMERI<<16)|Finestra->COLONNE:(19<<16)|68;}
    if(Azione==14){unsigned VALORE=Windows_elenco[output].dimensioneModificata;Windows_elenco[output].dimensioneModificata=0;return VALORE;}
    if(Azione==12){unsigned VALORE=reparto_IT_In_sospeso;reparto_IT_In_sospeso=0;return VALORE;}
    if(Azione>=20&&Azione<24)return Windows_elenco[Azione-20].attivitàAncoraAttiva;
    if(Azione>=100&&Azione<104){output=Azione-100;Terminale_voce=&Windows_elenco[output];return 0;}
    if(Azione>=200&&Azione<204){portaInPrimoPiano(Azione-200);return 0;}
    if(Azione==3){ridisegnaOra();return 0;}Terminale_voce=&Windows_elenco[output];if(!Terminale_voce->attivitàAncoraAttiva)return 0;
    if(Azione==4)liquidare_Sommario();if(Azione==5||Azione==6){unsigned Indietro_articolo=elencoDeiPulsanti;Terminale_puntatore(Azione==5?8:16,0,0);elencoDeiPulsanti=Indietro_articolo;}return 1;
}

extern __typeof__(Terminale_In_sospeso) terminal_pending __attribute__((alias("Terminale_In_sospeso")));
extern __typeof__(Terminale_byte) terminal_byte __attribute__((alias("Terminale_byte")));
extern __typeof__(Terminale_glifo) terminal_glyph __attribute__((alias("Terminale_glifo")));
extern __typeof__(Terminale_input_MODA) terminal_input_mode __attribute__((alias("Terminale_input_MODA")));
extern __typeof__(Terminale_puntatore) terminal_pointer __attribute__((alias("Terminale_puntatore")));
extern __typeof__(scheda_Terminale) board_terminal __attribute__((alias("scheda_Terminale")));
extern __typeof__(scorciatoiaDelTerminale) terminal_hotkey __attribute__((alias("scorciatoiaDelTerminale")));
