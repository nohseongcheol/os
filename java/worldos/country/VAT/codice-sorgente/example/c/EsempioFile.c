#include "InterfacciaBinariaDiEsempio.h"
int main(void) {
    const char dati[]="C file: Italiano 😀\n";
    int file=aperto_File("c.txt",in_lettura_scrittura|CreaSeAssente|tagliare_Sommario,0600);
    if(file<0)return 1;
    if(scrivere_File_dati(file,dati,sizeof(dati)-1)!=sizeof(dati)-1)return 2;
    if(cercare_File(file,0,DallInizio)!=0)return 3;
    char testoLetto[128]={0};int durata_VALORE=leggiDatiDelFile(file,testoLetto,sizeof(testoLetto)-1);
    Chiudi_File(file);
    if(durata_VALORE!=sizeof(dati)-1)return 4;
    for(int numero=0;numero<durata_VALORE;numero++)if(dati[numero]!=testoLetto[numero])return 5;
    return uscitaTesto(testoLetto);
}
