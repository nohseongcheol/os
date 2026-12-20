#include "../Denominazione/NomiDiCollegamentoMacchina.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "invocaRoutine.h"
#include "File_ABI.h"
typedef unsigned long computer_Word;
static computer_Word memoria_dinamica[8192];static unsigned capacitàUtilizzata;
void segnalaErroreJava(void){const char testo[]="AOT runtime error\n";scrivere_File_dati(2,testo,sizeof(testo)-1);invocaCodiceUtente(6,1,0,0,0,0,0);for(;;){}}
void inserisciNellaPilaJava(computer_Word *memoria_a_pila,int *valoreDellaProfondità,computer_Word VALORE){if(*valoreDellaProfondità<0||*valoreDellaProfondità>=128)segnalaErroreJava();memoria_a_pila[(*valoreDellaProfondità)++]=VALORE;}
computer_Word estraiDallaPilaJava(computer_Word *memoria_a_pila,int *valoreDellaProfondità){if(*valoreDellaProfondità<=0||*valoreDellaProfondità>128)segnalaErroreJava();return memoria_a_pila[--*valoreDellaProfondità];}
computer_Word arrayJava(int articolo_CONTA_NUMERI){if(articolo_CONTA_NUMERI<0||(unsigned)articolo_CONTA_NUMERI+1>8192-capacitàUtilizzata)segnalaErroreJava();computer_Word*dati_funzione=memoria_dinamica+capacitàUtilizzata;capacitàUtilizzata+=articolo_CONTA_NUMERI+1;dati_funzione[0]=articolo_CONTA_NUMERI;return (computer_Word)dati_funzione;}
computer_Word *indiceInJava(computer_Word oggetto_fonti,int articolo_CONTA_NUMERI){computer_Word*dati_funzione=(computer_Word*)oggetto_fonti;if(!dati_funzione||articolo_CONTA_NUMERI<0||(computer_Word)articolo_CONTA_NUMERI>=dati_funzione[0])segnalaErroreJava();return dati_funzione+articolo_CONTA_NUMERI+1;}
int lunghezzaInJava(computer_Word oggetto_fonti){if(!oggetto_fonti)segnalaErroreJava();return *(computer_Word*)oggetto_fonti;}
int dividiInJava(int coordinata_x,int Y_coordinata,int valoreDelResto){if(!Y_coordinata)segnalaErroreJava();if(coordinata_x==(-2147483647-1)&&Y_coordinata==-1)return valoreDelResto?0:coordinata_x;return valoreDelResto?coordinata_x%Y_coordinata:coordinata_x/Y_coordinata;}
static unsigned durata_VALORE(const char*stringa_dati){unsigned articolo_CONTA_NUMERI=0;if(!stringa_dati)segnalaErroreJava();while(stringa_dati[articolo_CONTA_NUMERI])articolo_CONTA_NUMERI++;return articolo_CONTA_NUMERI;}
void stampaInJava(computer_Word dati_funzione,int valoreNumerico,int cambioDiRiga){
    if(valoreNumerico){char SECONDO_VALORE[16];unsigned articolo_CONTA_NUMERI=0;int VALORE=(int)dati_funzione;unsigned valoreSenzaSegno=VALORE<0?0-(unsigned)VALORE:VALORE;do{SECONDO_VALORE[articolo_CONTA_NUMERI++]='0'+valoreSenzaSegno%10;valoreSenzaSegno/=10;}while(valoreSenzaSegno);if(VALORE<0)SECONDO_VALORE[articolo_CONTA_NUMERI++]='-';while(articolo_CONTA_NUMERI)scrivere_File_dati(1,SECONDO_VALORE+--articolo_CONTA_NUMERI,1);}
    else{const char*stringa_dati=dati_funzione?(const char*)dati_funzione:"null";scrivere_File_dati(1,stringa_dati,durata_VALORE(stringa_dati));}if(cambioDiRiga)scrivere_File_dati(1,"\n",1);
}
computer_Word scriviFileJava(computer_Word percorso,computer_Word VALORE){const char*stringa_dati=(const char*)VALORE;unsigned articolo_CONTA_NUMERI=durata_VALORE(stringa_dati);int handle_di_file=aperto_File((const char*)percorso,sola_scrittura_VALORE|CreaSeAssente|tagliare_Sommario,0600);if(handle_di_file<0)segnalaErroreJava();int valoreRestituito=scrivere_File_dati(handle_di_file,stringa_dati,articolo_CONTA_NUMERI);Chiudi_File(handle_di_file);if(valoreRestituito!=(int)articolo_CONTA_NUMERI)segnalaErroreJava();return 0;}
computer_Word leggiFileJava(computer_Word percorso){int handle_di_file=aperto_File((const char*)percorso,di_sola_lettura_VALORE,0);if(handle_di_file<0)segnalaErroreJava();int articolo_CONTA_NUMERI=dimensioni_del_file(handle_di_file);if(articolo_CONTA_NUMERI<0||articolo_CONTA_NUMERI>16384||(unsigned)(articolo_CONTA_NUMERI+8)/8>8192-capacitàUtilizzata)segnalaErroreJava();char*dati_funzione=(char*)(memoria_dinamica+capacitàUtilizzata);capacitàUtilizzata+=(articolo_CONTA_NUMERI+8)/8;int valoreRestituito=leggiDatiDelFile(handle_di_file,dati_funzione,articolo_CONTA_NUMERI);Chiudi_File(handle_di_file);if(valoreRestituito!=articolo_CONTA_NUMERI)segnalaErroreJava();dati_funzione[articolo_CONTA_NUMERI]=0;return (computer_Word)dati_funzione;}

extern __typeof__(lunghezzaInJava) jlength __attribute__((alias("lunghezzaInJava")));
extern __typeof__(estraiDallaPilaJava) jpop __attribute__((alias("estraiDallaPilaJava")));
extern __typeof__(dividiInJava) jdivide __attribute__((alias("dividiInJava")));
extern __typeof__(arrayJava) jarray __attribute__((alias("arrayJava")));
extern __typeof__(indiceInJava) jindex __attribute__((alias("indiceInJava")));
extern __typeof__(segnalaErroreJava) jfail __attribute__((alias("segnalaErroreJava")));
extern __typeof__(inserisciNellaPilaJava) jpush __attribute__((alias("inserisciNellaPilaJava")));
extern __typeof__(stampaInJava) jprint __attribute__((alias("stampaInJava")));
extern __typeof__(scriviFileJava) jfwrite __attribute__((alias("scriviFileJava")));
extern __typeof__(leggiFileJava) jfread __attribute__((alias("leggiFileJava")));
