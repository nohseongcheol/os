/* kernel_VALORE 전용 할당기와 password_VALORE 난수 공급. spazio_utente ELF의 libc와 별개이다. */
#include "crittografia_Supporto.h"
#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t millisecondiDellaScheda(void);
typedef struct Memoria_Blocca { size_t durata_VALORE; struct Memoria_Blocca *Avanti_articolo; int usare_VALORE; } Memoria_Blocca;
static unsigned char Memoria_Arena[2*1024*1024] __attribute__((aligned(16)));
static Memoria_Blocca *primoFrammento;
void *allocare_remoto(size_t durata_VALORE) {
    if (!durata_VALORE || durata_VALORE>sizeof(Memoria_Arena)-64) return 0;
    durata_VALORE=(durata_VALORE+15)&~(size_t)15;
    if(!primoFrammento){primoFrammento=(void*)Memoria_Arena;primoFrammento->durata_VALORE=sizeof(Memoria_Arena)-32;}
    for(Memoria_Blocca *blocco_VALORE_652d4b53=primoFrammento;blocco_VALORE_652d4b53;blocco_VALORE_652d4b53=blocco_VALORE_652d4b53->Avanti_articolo)if(!blocco_VALORE_652d4b53->usare_VALORE&&blocco_VALORE_652d4b53->durata_VALORE>=durata_VALORE){
        if(blocco_VALORE_652d4b53->durata_VALORE>=durata_VALORE+64){Memoria_Blocca *nuovoFrammento=(void*)((char*)blocco_VALORE_652d4b53+32+durata_VALORE);
            nuovoFrammento->durata_VALORE=blocco_VALORE_652d4b53->durata_VALORE-durata_VALORE-32;nuovoFrammento->Avanti_articolo=blocco_VALORE_652d4b53->Avanti_articolo;nuovoFrammento->usare_VALORE=0;blocco_VALORE_652d4b53->Avanti_articolo=nuovoFrammento;blocco_VALORE_652d4b53->durata_VALORE=durata_VALORE;}
        blocco_VALORE_652d4b53->usare_VALORE=1;return(char*)blocco_VALORE_652d4b53+32;
    }return 0;
}
void release_remoto(void *e_mail) {
    if(!e_mail)return;Memoria_Blocca *blocco_VALORE_652d4b53=(void*)((char*)e_mail-32);
    volatile unsigned char *valoreCancellato=e_mail;for(size_t indiceOrdinale=0;indiceOrdinale<blocco_VALORE_652d4b53->durata_VALORE;indiceOrdinale++)valoreCancellato[indiceOrdinale]=0;
    blocco_VALORE_652d4b53->usare_VALORE=0;
    for(blocco_VALORE_652d4b53=primoFrammento;blocco_VALORE_652d4b53&&blocco_VALORE_652d4b53->Avanti_articolo;){if(!blocco_VALORE_652d4b53->usare_VALORE&&!blocco_VALORE_652d4b53->Avanti_articolo->usare_VALORE){blocco_VALORE_652d4b53->durata_VALORE+=32+blocco_VALORE_652d4b53->Avanti_articolo->durata_VALORE;blocco_VALORE_652d4b53->Avanti_articolo=blocco_VALORE_652d4b53->Avanti_articolo->Avanti_articolo;}else blocco_VALORE_652d4b53=blocco_VALORE_652d4b53->Avanti_articolo;}
}
void *riallocaSullaMacchinaRemota(void *e_mail,size_t durata_VALORE){
    if(!e_mail)return allocare_remoto(durata_VALORE);if(!durata_VALORE){release_remoto(e_mail);return 0;}
    Memoria_Blocca *blocco_VALORE_652d4b53=(void*)((char*)e_mail-32);void *nuovoIndirizzo=allocare_remoto(durata_VALORE);
    if(nuovoIndirizzo){memcpy(nuovoIndirizzo,e_mail,durata_VALORE<blocco_VALORE_652d4b53->durata_VALORE?durata_VALORE:blocco_VALORE_652d4b53->durata_VALORE);release_remoto(e_mail);}return nuovoIndirizzo;
}
int strcmp(const char *primoOperando,const char *SECONDO_operando){while(*primoOperando&&*primoOperando==*SECONDO_operando){primoOperando++;SECONDO_operando++;}return(unsigned char)*primoOperando-(unsigned char)*SECONDO_operando;}
char *strchr(const char *Word_SMS,int carattere_VALORE){for(;;Word_SMS++){if(*Word_SMS==(char)carattere_VALORE)return(char*)Word_SMS;if(!*Word_SMS)return 0;}}
char *strstr(const char *Word_SMS,const char *valoreTrovato){size_t durata_VALORE=strlen(valoreTrovato);for(;*Word_SMS;Word_SMS++)if(!strncmp(Word_SMS,valoreTrovato,durata_VALORE))return(char*)Word_SMS;return durata_VALORE?0:(char*)Word_SMS;}
char *strncpy(char *meta_VALORE,const char *originale,size_t durata_VALORE){size_t indiceOrdinale=0;for(;indiceOrdinale<durata_VALORE&&originale[indiceOrdinale];indiceOrdinale++)meta_VALORE[indiceOrdinale]=originale[indiceOrdinale];for(;indiceOrdinale<durata_VALORE;indiceOrdinale++)meta_VALORE[indiceOrdinale]=0;return meta_VALORE;}
char *strncat(char *meta_VALORE,const char *originale,size_t durata_VALORE){char *estremoFinale=meta_VALORE+strlen(meta_VALORE);while(durata_VALORE--&&*originale)*estremoFinale++=*originale++;*estremoFinale=0;return meta_VALORE;}
int strncasecmp(const char *primoOperando,const char *SECONDO_operando,size_t durata_VALORE){while(durata_VALORE--){unsigned primoCarattere=*primoOperando++,SECONDO_carattere=*SECONDO_operando++;if(primoCarattere>='A'&&primoCarattere<='Z')primoCarattere+=32;if(SECONDO_carattere>='A'&&SECONDO_carattere<='Z')SECONDO_carattere+=32;if(primoCarattere!=SECONDO_carattere)return(int)primoCarattere-(int)SECONDO_carattere;if(!primoCarattere)break;}return 0;}
int strcasecmp(const char *primoOperando,const char *SECONDO_operando){return strncasecmp(primoOperando,SECONDO_operando,(size_t)-1);}
char *strtok_r(char *Word_SMS,const char *delimitatore_VALORE,char **Avanti_articolo){if(!Word_SMS)Word_SMS=*Avanti_articolo;while(*Word_SMS&&strchr(delimitatore_VALORE,*Word_SMS))Word_SMS++;if(!*Word_SMS){*Avanti_articolo=Word_SMS;return 0;}char *elementoIniziale=Word_SMS;while(*Word_SMS&&!strchr(delimitatore_VALORE,*Word_SMS))Word_SMS++;if(*Word_SMS)*Word_SMS++=0;*Avanti_articolo=Word_SMS;return elementoIniziale;}
unsigned long strtoul(const char *Word_SMS, char **estremoFinale, int BASE_VALORE) {
    const char *codiceSorgente=Word_SMS;unsigned long VALORE=0;int negativo_VALORE=0,overflow_VALORE=0;
    while(*Word_SMS==' '||(*Word_SMS>=9&&*Word_SMS<=13))Word_SMS++;
    if(*Word_SMS=='-'||*Word_SMS=='+')negativo_VALORE=*Word_SMS++=='-';
    if((BASE_VALORE==0||BASE_VALORE==16)&&Word_SMS[0]=='0'&&(Word_SMS[1]=='x'||Word_SMS[1]=='X')&&
       ((Word_SMS[2]>='0'&&Word_SMS[2]<='9')||(Word_SMS[2]>='a'&&Word_SMS[2]<='f')||(Word_SMS[2]>='A'&&Word_SMS[2]<='F'))) {BASE_VALORE=16;Word_SMS+=2;}
    if(!BASE_VALORE)BASE_VALORE=*Word_SMS=='0'?8:10;
    if(BASE_VALORE<2||BASE_VALORE>36){if(estremoFinale)*estremoFinale=(char*)codiceSorgente;return 0;}
    const char *elementoIniziale=Word_SMS;
    for(;;Word_SMS++) {
        unsigned carattere_VALORE=(unsigned char)*Word_SMS;
        unsigned numero=carattere_VALORE>='0'&&carattere_VALORE<='9'?carattere_VALORE-'0':carattere_VALORE>='a'&&carattere_VALORE<='z'?carattere_VALORE-'a'+10:carattere_VALORE>='A'&&carattere_VALORE<='Z'?carattere_VALORE-'A'+10:36;
        if(numero>=(unsigned)BASE_VALORE)break;
        if(VALORE>(~0ul-numero)/(unsigned)BASE_VALORE)overflow_VALORE=1;
        if(!overflow_VALORE)VALORE=VALORE*(unsigned)BASE_VALORE+numero;
    }
    if(estremoFinale)*estremoFinale=(char*)(Word_SMS==elementoIniziale?codiceSorgente:Word_SMS);
    return overflow_VALORE?~0ul:negativo_VALORE?0ul-VALORE:VALORE;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char semeSimulato[32];
static int seme_Stato;
void remoto_riepilogo(const void *dati, size_t durata_VALORE, unsigned char risultato[32]) {
    br_sha256_context contesto_VALORE;
    br_sha256_init(&contesto_VALORE); br_sha256_update(&contesto_VALORE, dati, durata_VALORE); br_sha256_out(&contesto_VALORE, risultato);
    memset(&contesto_VALORE, 0, sizeof(contesto_VALORE));
}
#define registriDiCasualità(posizione) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(posizione)))
int remoto_casuale(unsigned char *meta_VALORE,unsigned durata_VALORE){
    if(!seme_Stato){volatile unsigned char *dati=(void*)0x01ff0000ul;const char *marcatore_VALORE="JKRENRG1";unsigned differenza=0;
        for(unsigned indiceOrdinale=0;indiceOrdinale<8;indiceOrdinale++)differenza|=dati[indiceOrdinale]^(unsigned char)marcatore_VALORE[indiceOrdinale];
        if(!differenza){for(unsigned indiceOrdinale=0;indiceOrdinale<32;indiceOrdinale++)semeSimulato[indiceOrdinale]=dati[8+indiceOrdinale];for(unsigned indiceOrdinale=0;indiceOrdinale<40;indiceOrdinale++)dati[indiceOrdinale]=0;seme_Stato=2;}
        else {seme_Stato=1;registriDiCasualità(0)=(registriDiCasualità(0)&~0x1fffu)|1;}
    }
    if(seme_Stato==2){while(durata_VALORE){unsigned char Avanti_articolo[32],input_VALORE[33];memcpy(input_VALORE,semeSimulato,32);input_VALORE[32]=0;remoto_riepilogo(input_VALORE,33,Avanti_articolo);
        input_VALORE[32]=1;remoto_riepilogo(input_VALORE,33,semeSimulato);memset(input_VALORE,0,33);
        unsigned numero=durata_VALORE<32?durata_VALORE:32;memcpy(meta_VALORE,Avanti_articolo,numero);memset(Avanti_articolo,0,32);meta_VALORE+=numero;durata_VALORE-=numero;}return 0;}
    uintptr_t valoreLimite=millisecondiDellaScheda()+1000;
    while(durata_VALORE){if((registriDiCasualità(0x18)&0x80000020u)||millisecondiDellaScheda()>valoreLimite)return -1;
        if(!(registriDiCasualità(0x24)&255))continue;uint32_t VALORE=registriDiCasualità(0x20);
        for(unsigned indiceOrdinale=0;indiceOrdinale<4&&durata_VALORE;indiceOrdinale++,durata_VALORE--){*meta_VALORE++=VALORE&255;VALORE>>=8;}}
    return 0;
}
