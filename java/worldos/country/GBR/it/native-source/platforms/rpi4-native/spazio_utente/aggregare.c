#include "../Denominazione/NomiDiCollegamentoMacchina.h"
/* Read-only ZIP/JAR class path in EL0; no host extraction or code execution. */
#include "invocaRoutine.h"
#include "aggregare.h"
#include "uzlib.h"
static unsigned char Archivio[16384], estrattoDalPacchetto[16385];
static unsigned Dimensione, centroDellElenco, elencoDelleVoci;
static char voce_Corso[256];
static unsigned leggiDueByte(unsigned Regolari_funzione) { return Archivio[Regolari_funzione] | Archivio[Regolari_funzione+1] << 8; }
static uint32_t leggiQuattroByte(unsigned Regolari_funzione) { return leggiDueByte(Regolari_funzione) | (uint32_t)leggiDueByte(Regolari_funzione+2) << 16; }
static int ritagliare(unsigned Regolari_funzione, unsigned articolo_CONTA_NUMERI, unsigned limiteDiCapacità) { return Regolari_funzione <= limiteDiCapacità && articolo_CONTA_NUMERI <= limiteDiCapacità-Regolari_funzione; }
static size_t durata_VALORE(const char *stringa_dati) { size_t articolo_CONTA_NUMERI=0; while(stringa_dati[articolo_CONTA_NUMERI]) articolo_CONTA_NUMERI++; return articolo_CONTA_NUMERI; }
static int testoDiUguaglianza(const unsigned char *primoValore, const unsigned char *SECONDO_VALORE, unsigned articolo_CONTA_NUMERI) { for(unsigned indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++)if(primoValore[indiceOrdinale]!=SECONDO_VALORE[indiceOrdinale])return 0;return 1; }
static int File_chiudere(void *inutilizzato) { (void)inutilizzato; return -1; }
static int attributo_dati(const char *riga_di_ingresso,unsigned capacitàUtilizzata,int *puntoDiIngressoPresente) {
    if(capacitàUtilizzata>=12 && testoDiUguaglianza((const unsigned char*)riga_di_ingresso,(const unsigned char*)"Class-Path: ",12))return -95;
    if(capacitàUtilizzata>=12 && testoDiUguaglianza((const unsigned char*)riga_di_ingresso,(const unsigned char*)"Main-Class: ",12)) {
        unsigned VALORE=capacitàUtilizzata-12;if(*puntoDiIngressoPresente||!VALORE||VALORE>=sizeof(voce_Corso))return -8;
        for(unsigned indiceOrdinale=0;indiceOrdinale<VALORE;indiceOrdinale++){unsigned char punto_di_codice=riga_di_ingresso[12+indiceOrdinale];if(punto_di_codice<=32||punto_di_codice=='/'||punto_di_codice=='\\')return -8;voce_Corso[indiceOrdinale]=punto_di_codice;}
        voce_Corso[VALORE]=0;*puntoDiIngressoPresente=1;
    }
    return 0;
}
static int membro(unsigned Regolari_funzione, unsigned char *KR_dati, unsigned capacitàMassima) {
    unsigned metodo_voce=leggiDueByte(Regolari_funzione+10), configurazione_BITS=leggiDueByte(Regolari_funzione+8), compressioneEseguita=leggiQuattroByte(Regolari_funzione+20), release_ridimensionare=leggiQuattroByte(Regolari_funzione+24), locale=leggiQuattroByte(Regolari_funzione+42);
    unsigned Nome=leggiDueByte(Regolari_funzione+28);
    if(release_ridimensionare>capacitàMassima || release_ridimensionare>16384 || (metodo_voce!=0 && metodo_voce!=8) || (configurazione_BITS&~0x80e))return -8;
    if(!ritagliare(locale,30,centroDellElenco) || leggiQuattroByte(locale)!=0x04034b50 || leggiDueByte(locale+8)!=metodo_voce || leggiDueByte(locale+6)!=configurazione_BITS || leggiDueByte(locale+26)!=Nome)return -8;
    unsigned START_SCARTO=locale+30, regioneSupplementare=leggiDueByte(locale+28);
    if(!ritagliare(START_SCARTO,Nome,centroDellElenco) || !testoDiUguaglianza(Archivio+START_SCARTO,Archivio+Regolari_funzione+46,Nome))return -8;
    START_SCARTO+=Nome;if(!ritagliare(START_SCARTO,regioneSupplementare,centroDellElenco))return -8;START_SCARTO+=regioneSupplementare;
    if(!ritagliare(START_SCARTO,compressioneEseguita,centroDellElenco))return -8;
    if(!(configurazione_BITS&8) && (leggiQuattroByte(locale+14)!=leggiQuattroByte(Regolari_funzione+16) || leggiQuattroByte(locale+18)!=compressioneEseguita || leggiQuattroByte(locale+22)!=release_ridimensionare))return -8;
    if(metodo_voce==0) { if(compressioneEseguita!=release_ridimensionare)return -8; for(unsigned indiceOrdinale=0;indiceOrdinale<release_ridimensionare;indiceOrdinale++)KR_dati[indiceOrdinale]=Archivio[START_SCARTO+indiceOrdinale]; }
    else {
        uzlib_uncomp_t meta_dati={0};uzlib_uncompress_init(&meta_dati,0,0);
        meta_dati.source=Archivio+START_SCARTO;meta_dati.source_limit=meta_dati.source+compressioneEseguita;meta_dati.source_read_cb=File_chiudere;
        /* One extra output byte lets inflate consume/check the end marker. */
        meta_dati.dest_start=meta_dati.dest=estrattoDalPacchetto;meta_dati.dest_limit=estrattoDalPacchetto+release_ridimensionare+1;
        int valoreRestituito=uzlib_uncompress(&meta_dati);
        if(valoreRestituito!=UZLIB_DONE || meta_dati.eof || meta_dati.dest!=estrattoDalPacchetto+release_ridimensionare || meta_dati.source!=meta_dati.source_limit)return -8;
        for(unsigned indiceOrdinale=0;indiceOrdinale<release_ridimensionare;indiceOrdinale++)KR_dati[indiceOrdinale]=estrattoDalPacchetto[indiceOrdinale];
    }
    if((uzlib_crc32(KR_dati,release_ridimensionare,0xffffffffu)^0xffffffffu)!=leggiQuattroByte(Regolari_funzione+16))return -8;
    return release_ridimensionare;
}
int leggiPacchettoJar(const char *Nome, unsigned char *KR_dati, unsigned buffer_capacità) {
    if(!elencoDelleVoci)return -2;unsigned articolo_CONTA_NUMERI=durata_VALORE(Nome),Regolari_funzione=centroDellElenco;
    for(unsigned indiceOrdinale=0;indiceOrdinale<elencoDelleVoci;indiceOrdinale++) {
        unsigned lunghezzaDelNome=leggiDueByte(Regolari_funzione+28);
        if(lunghezzaDelNome==articolo_CONTA_NUMERI && testoDiUguaglianza(Archivio+Regolari_funzione+46,(const unsigned char*)Nome,articolo_CONTA_NUMERI))return membro(Regolari_funzione,KR_dati,buffer_capacità);
        Regolari_funzione+=46+lunghezzaDelNome+leggiDueByte(Regolari_funzione+30)+leggiDueByte(Regolari_funzione+32);
    }
    return -2;
}
const char *classePrincipaleDelPacchetto(void) { return voce_Corso; }
int apriPacchettoJar(const char *File_voce_nome) {
    elencoDelleVoci=0;voce_Corso[0]=0;
    intptr_t handle_di_file=invocaCodiceUtente(3,(uintptr_t)File_voce_nome,0,0,0,0,0);if(handle_di_file<0)return handle_di_file;
    intptr_t articolo_CONTA_NUMERI=invocaCodiceUtente(9,handle_di_file,0,0,0,0,0);
    if(articolo_CONTA_NUMERI<22 || articolo_CONTA_NUMERI>(intptr_t)sizeof(Archivio)) { invocaCodiceUtente(4,handle_di_file,0,0,0,0,0);return -8; }
    intptr_t RICEV_SCAD_CONTA_NUMERI=invocaCodiceUtente(2,handle_di_file,(uintptr_t)Archivio,articolo_CONTA_NUMERI,0,0,0);invocaCodiceUtente(4,handle_di_file,0,0,0,0,0);
    if(RICEV_SCAD_CONTA_NUMERI!=articolo_CONTA_NUMERI)return -5;Dimensione=articolo_CONTA_NUMERI;
    unsigned chiudere_SCARTO=Dimensione-22;
    for(;;) { if(leggiQuattroByte(chiudere_SCARTO)==0x06054b50 && chiudere_SCARTO+22+leggiDueByte(chiudere_SCARTO+20)==Dimensione)break; if(!chiudere_SCARTO)return -8;chiudere_SCARTO--; }
    unsigned voce_CONTA_NUMERI=leggiDueByte(chiudere_SCARTO+10);centroDellElenco=leggiQuattroByte(chiudere_SCARTO+16);
    if(leggiDueByte(chiudere_SCARTO+4)||leggiDueByte(chiudere_SCARTO+6)||leggiDueByte(chiudere_SCARTO+8)!=voce_CONTA_NUMERI||!voce_CONTA_NUMERI||voce_CONTA_NUMERI>256||!ritagliare(centroDellElenco,leggiQuattroByte(chiudere_SCARTO+12),chiudere_SCARTO)||centroDellElenco+leggiQuattroByte(chiudere_SCARTO+12)!=chiudere_SCARTO)return -8;
    unsigned Regolari_funzione=centroDellElenco;
    for(unsigned indiceOrdinale=0;indiceOrdinale<voce_CONTA_NUMERI;indiceOrdinale++) {
        if(!ritagliare(Regolari_funzione,46,chiudere_SCARTO)||leggiQuattroByte(Regolari_funzione)!=0x02014b50||leggiDueByte(Regolari_funzione+34))return -8;
        unsigned lunghezzaDelNome=leggiDueByte(Regolari_funzione+28),Avanti_articolo=46+lunghezzaDelNome+leggiDueByte(Regolari_funzione+30)+leggiDueByte(Regolari_funzione+32);
        if(!lunghezzaDelNome||lunghezzaDelNome>511||!ritagliare(Regolari_funzione,Avanti_articolo,chiudere_SCARTO)||leggiQuattroByte(Regolari_funzione+24)>16384)return -8;
        for(unsigned ordinaleInterno=0;ordinaleInterno<lunghezzaDelNome;ordinaleInterno++)if(!Archivio[Regolari_funzione+46+ordinaleInterno])return -8;
        unsigned Altro_voce=centroDellElenco;
        for(unsigned ordinaleInterno=0;ordinaleInterno<indiceOrdinale;ordinaleInterno++){unsigned durata_dati=leggiDueByte(Altro_voce+28);if(durata_dati==lunghezzaDelNome&&testoDiUguaglianza(Archivio+Altro_voce+46,Archivio+Regolari_funzione+46,durata_dati))return -8;Altro_voce+=46+durata_dati+leggiDueByte(Altro_voce+30)+leggiDueByte(Altro_voce+32);}
        Regolari_funzione+=Avanti_articolo;
    }
    if(Regolari_funzione!=chiudere_SCARTO)return -8;elencoDelleVoci=voce_CONTA_NUMERI;
    unsigned char aggregare_manifesto[4096];int gruppo_ridimensionare=leggiPacchettoJar("META-INF/MANIFEST.MF",aggregare_manifesto,sizeof(aggregare_manifesto)-1);if(gruppo_ridimensionare<0){elencoDelleVoci=0;return -8;}
    aggregare_manifesto[gruppo_ridimensionare]=0;
    char logico[512];unsigned capacitàUtilizzata=0,INDICE_VALORE=0;int puntoDiIngressoPresente=0;
    while(INDICE_VALORE<(unsigned)gruppo_ridimensionare) {
        unsigned avvia=INDICE_VALORE;while(INDICE_VALORE<(unsigned)gruppo_ridimensionare && aggregare_manifesto[INDICE_VALORE]!='\n')INDICE_VALORE++;
        unsigned durata_dati=INDICE_VALORE-avvia;if(INDICE_VALORE<(unsigned)gruppo_ridimensionare)INDICE_VALORE++;if(durata_dati && aggregare_manifesto[avvia+durata_dati-1]=='\r')durata_dati--;
        if(capacitàUtilizzata && durata_dati && aggregare_manifesto[avvia]==' ') {avvia++;durata_dati--;}
        else {
            int risultato=attributo_dati(logico,capacitàUtilizzata,&puntoDiIngressoPresente);if(risultato)return risultato;
            capacitàUtilizzata=0;if(!durata_dati)break;
        }
        if(durata_dati>sizeof(logico)-capacitàUtilizzata)return -8;
        for(unsigned indiceOrdinale=0;indiceOrdinale<durata_dati;indiceOrdinale++)logico[capacitàUtilizzata++]=aggregare_manifesto[avvia+indiceOrdinale];
    }
    /* The last attribute may be followed by only one newline. */
    int risultato=attributo_dati(logico,capacitàUtilizzata,&puntoDiIngressoPresente);if(risultato)return risultato;
    return puntoDiIngressoPresente?0:-8;
}

extern __typeof__(apriPacchettoJar) jar_open __attribute__((alias("apriPacchettoJar")));
extern __typeof__(leggiPacchettoJar) jar_read __attribute__((alias("leggiPacchettoJar")));
extern __typeof__(classePrincipaleDelPacchetto) jar_main __attribute__((alias("classePrincipaleDelPacchetto")));
