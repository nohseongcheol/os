/* effettivo_dati schermata 메모리와 기존 C invocaRoutine 규약만 연결한다. 합성 구현은 codiceSorgente/ComposizioneSchermo.java. */
#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include "schermata_info.h"
static volatile uint32_t *elencoDeiPixel;
static unsigned schermata_riga_Conteggio_parole, larghezzaDelloSchermo, schermata_altezza;
extern void preparaDisegnoJava(int,int),terminaDisegnoJava(void),disegnaRettangoloJava(int,int,int,int,int),disegnaPuntatoreJava(int,int,int);
extern int larghezzaDelDisegnoJava(void),altezzaDelDisegnoJava(void),parteBassaDelContatoreGraficoJava(void),parteAltaDelContatoreGraficoJava(void);
extern int ritagliaDisegnoJava(int,int,int,int),ritaglioGraficoJava(int),avviaDisegnoJava(int,int,int,int),disegnaPixelJava(int,int,int);
uintptr_t leggiDallaMemoriaVideoDellaScheda(uintptr_t posizioneOrizzontale,uintptr_t Verticale_funzione){
    return elencoDeiPixel&&posizioneOrizzontale<larghezzaDelloSchermo&&Verticale_funzione<schermata_altezza?elencoDeiPixel[Verticale_funzione*schermata_riga_Conteggio_parole+posizioneOrizzontale]:0;
}
void scriviNellaMemoriaVideoDellaScheda(uintptr_t posizioneOrizzontale,uintptr_t Verticale_funzione,uintptr_t colore){
    if(elencoDeiPixel&&posizioneOrizzontale<larghezzaDelloSchermo&&Verticale_funzione<schermata_altezza)elencoDeiPixel[Verticale_funzione*schermata_riga_Conteggio_parole+posizioneOrizzontale]=(uint32_t)colore;
}
void scheda_Prepara_disegno(volatile uint32_t *dati,unsigned estensioneInLarghezza,unsigned durata_VALORE,unsigned interlinea_VALORE){
    elencoDeiPixel=dati;larghezzaDelloSchermo=estensioneInLarghezza;schermata_altezza=durata_VALORE;schermata_riga_Conteggio_parole=interlinea_VALORE/4;preparaDisegnoJava((int)estensioneInLarghezza,(int)durata_VALORE);
}
uintptr_t larghezzaDelloSchermoDellaScheda(void){return (unsigned)larghezzaDelDisegnoJava();}
uintptr_t scheda_schermata_altezza(void){return (unsigned)altezzaDelDisegnoJava();}
uint64_t scheda_disegno_CONTA_NUMERI(void){return ((uint64_t)(uint32_t)parteAltaDelContatoreGraficoJava()<<32)|(uint32_t)parteBassaDelContatoreGraficoJava();}
uint32_t leggiSchermoDellaScheda(unsigned posizioneOrizzontale,unsigned Verticale_funzione){return (uint32_t)leggiDallaMemoriaVideoDellaScheda(posizioneOrizzontale,Verticale_funzione);}
int limitiDiDisegnoDellaScheda(int *posizioneOrizzontale,int *Verticale_funzione,int *estensioneInLarghezza,int *durata_VALORE){
    if(!ritagliaDisegnoJava(*posizioneOrizzontale,*Verticale_funzione,*estensioneInLarghezza,*durata_VALORE))return 0;
    *posizioneOrizzontale=ritaglioGraficoJava(0);*Verticale_funzione=ritaglioGraficoJava(1);*estensioneInLarghezza=ritaglioGraficoJava(2);*durata_VALORE=ritaglioGraficoJava(3);return 1;
}
int scheda_START_disegno(int posizioneOrizzontale,int Verticale_funzione,int estensioneInLarghezza,int durata_VALORE){return avviaDisegnoJava(posizioneOrizzontale,Verticale_funzione,estensioneInLarghezza,durata_VALORE);}
void scheda_Fine_disegno(void){terminaDisegnoJava();}
uintptr_t scheda_pixel(uintptr_t posizioneOrizzontale,uintptr_t Verticale_funzione,uintptr_t colore){return (unsigned)disegnaPixelJava((int)posizioneOrizzontale,(int)Verticale_funzione,(int)colore);}
void scheda_rettangolo_Riempi(int posizioneOrizzontale,int Verticale_funzione,int estensioneInLarghezza,int durata_VALORE,uint32_t colore){disegnaRettangoloJava(posizioneOrizzontale,Verticale_funzione,estensioneInLarghezza,durata_VALORE,(int)colore);}
void scheda_puntatore(int posizioneOrizzontale,int Verticale_funzione,unsigned forma_VALORE){disegnaPuntatoreJava(posizioneOrizzontale,Verticale_funzione,(int)forma_VALORE);}

extern __typeof__(scheda_pixel) board_pixel __attribute__((alias("scheda_pixel")));
extern __typeof__(scriviNellaMemoriaVideoDellaScheda) board_framebuffer_write __attribute__((alias("scriviNellaMemoriaVideoDellaScheda")));
extern __typeof__(leggiDallaMemoriaVideoDellaScheda) board_framebuffer_read __attribute__((alias("leggiDallaMemoriaVideoDellaScheda")));
