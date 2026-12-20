#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include "invocaRoutine.h"
extern int main(int,char **);
static char argomento_array[8][256];
int USER_START(int inutilizzato){
    (void)inutilizzato;char *argomento_elenco[9];int conteggioDegliArgomenti=invocaCodiceUtente(15,UINTPTR_MAX,0,0,0,0,0);
    if(conteggioDegliArgomenti<0||conteggioDegliArgomenti>8)return 126;
    for(int indiceOrdinale=0;indiceOrdinale<conteggioDegliArgomenti;indiceOrdinale++){if(invocaCodiceUtente(15,indiceOrdinale,(uintptr_t)argomento_array[indiceOrdinale],256,0,0,0)<0)return 126;argomento_elenco[indiceOrdinale]=argomento_array[indiceOrdinale];}argomento_elenco[conteggioDegliArgomenti]=0;
    return main(conteggioDegliArgomenti,argomento_elenco);
}
void *memset(void*dati_funzione,int punto_di_codice,size_t articolo_CONTA_NUMERI){unsigned char*meta_dati=dati_funzione;while(articolo_CONTA_NUMERI--)*meta_dati++=punto_di_codice;return dati_funzione;}
void *memcpy(void*meta_dati,const void*stringa_dati,size_t articolo_CONTA_NUMERI){unsigned char*primoValore=meta_dati;const unsigned char*SECONDO_VALORE=stringa_dati;while(articolo_CONTA_NUMERI--)*primoValore++=*SECONDO_VALORE++;return meta_dati;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned coordinata_x,unsigned Y_coordinata,unsigned larghezza,unsigned altezza_VALORE,unsigned coloreDelPixel){return schermata_rettangolo(coordinata_x,Y_coordinata,larghezza,altezza_VALORE,coloreDelPixel);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return invocaCodiceUtente(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return attendiTastoDelloSchermo();}
int Disegno_rettangolo(unsigned posizioneOrizzontale,unsigned Verticale_funzione,unsigned larghezza,unsigned altezza_VALORE,unsigned coloreDelPixel){return pk_rectangle(posizioneOrizzontale,Verticale_funzione,larghezza,altezza_VALORE,coloreDelPixel);}
unsigned millisecondo(void){return pk_ticks_ms();}
int attendiIlDisegno(void){return pk_graphics_wait();}
int larghezzaDelloSchermo(void){return leggiLarghezzaDelloSchermo();}
int schermata_altezza(void){return leggiAltezzaDelloSchermo();}

extern __typeof__(USER_START) user_start __attribute__((alias("USER_START")));
