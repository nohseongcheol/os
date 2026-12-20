#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include "schermata_info.h"
// EL0 Esegui_comando computer layer_VALORE. file dati/정책은 기존 AOT Java 커널에 위임한다.
#include "spazio_utente.h"
#include "File_ABI.h"
#include "rete_ABI.h"
#include "../rete_Pila/rete_Pila.h"
extern int32_t destinazioneRemotaJava(int32_t), indirizzoDelFlussoJava(int32_t);
#define computer_registro(primoValore) (*(volatile uint32_t *)(uintptr_t)(primoValore))
#define IRQ_distributore 0xff841000ul
#define IRQ_CPU_interfaccia 0xff842000ul
#define dimensioni_della_pagina 4096ul
#define accesso_marcatore (1ul << 10)
#define no_Esegui_privilegio (1ul << 53)
#define USER_no_Esegui (1ul << 54)
#define normale_Memoria ((1ul << 2) | (3ul << 8) | accesso_marcatore)
#define kernel_pagina (3ul | normale_Memoria | no_Esegui_privilegio | USER_no_Esegui)
#define USER_in_lettura_scrittura (3ul | normale_Memoria | (1ul << 6) | no_Esegui_privilegio | USER_no_Esegui)
#define USER_di_sola_lettura (3ul | normale_Memoria | (3ul << 6) | no_Esegui_privilegio | USER_no_Esegui)
#define leggiEdEseguiComeUtente (3ul | normale_Memoria | (3ul << 6) | no_Esegui_privilegio)
extern void *memcpy(void *, const void *, size_t);
extern void *memset(void *, int, size_t);
extern uintptr_t scriviCarattereSullaScheda(uintptr_t), leggiCarattereDallaScheda(void), millisecondiDellaScheda(void);
extern uintptr_t scheda_pixel(uintptr_t, uintptr_t, uintptr_t);
extern uintptr_t memoriaVideoDellaScheda(void);
extern uintptr_t scheda_Terminale(uintptr_t);
extern int Terminale_In_sospeso(void);
extern int32_t interpreteInterattivoJava(void);
extern int32_t inizioDelPercorsoJava(int32_t), byteDelPercorsoJava(int32_t,int32_t);
extern int32_t creaDirectoryJava(void), rimuoviDirectoryJava(void), tipoDiVoceJava(void);
extern int invocaSchermo(int,unsigned,int,int,int,int,int),schermata_SMS(int,int,const uint32_t *,unsigned);
extern void inizializzare_schermata(int),premiSulloSchermo(int,unsigned);
extern int USER_CV(USER_frame *,void *);
extern void salvaStatoInVirgolaMobileUtente(void *);
extern int USER_immettere(uintptr_t punto_di_ingresso, uintptr_t memoria_a_pila, uintptr_t valoreInoltrato);
extern void USER_Reso(void);
extern void erroreFataleDelNucleo(const char *) __attribute__((noreturn));
static uint64_t radice_e_mail[512] __attribute__((aligned(4096)));
static uint64_t mezzo[4][512] __attribute__((aligned(4096)));
static uint64_t pagina_elenco[USER_pagina_CONTA_NUMERI] __attribute__((aligned(4096)));
static uint8_t Autorizzazioni_elenco[USER_pagina_CONTA_NUMERI];
static int attivo, elenco_file[16], ABIDiLinux;
static unsigned estremiDelSocket[24];
extern int32_t creaSocketJava(int32_t, int32_t, int32_t), associaSocketJava(int32_t, int32_t, int32_t);
extern int32_t scriviSullaReteJava(int32_t, int32_t), leggiDallaReteJava(int32_t), inviaSullaReteJava(int32_t, int32_t, int32_t, int32_t);
extern int32_t riceviDallaReteJava(int32_t, int32_t), portaDiReteJava(int32_t), indirizzoDiReteJava(int32_t), controparteDiReteJava(int32_t), chiudiReteJava(int32_t);
extern int32_t creaFlussoJava(void),associaFlussoJava(int32_t,int32_t,int32_t),ascoltaFlussoJava(int32_t,int32_t),connettiFlussoJava(int32_t,int32_t,int32_t),accettaFlussoJava(int32_t),leggiDalFlussoJava(int32_t,int32_t),scriviNelFlussoJava(int32_t,int32_t),portaDelFlussoJava(int32_t),controparteDelFlussoJava(int32_t),chiudiFlussoJava(int32_t);
static int Chiudi_socket_endpoint(unsigned handle_di_file){return handle_di_file<40?chiudiReteJava(handle_di_file):chiudiFlussoJava(handle_di_file);}
static uint64_t FREQUENZA, scadenza_time;
static uintptr_t heap_chiudere;
// kernel_VALORE 셸이 준비한 UTF-8 argomenti. EL0에는 copiare_VALORE 호출만 제공한다.
static unsigned quantitàDiArgomentiInoltrati, lunghezzaDellArgomentoInoltrato[8];
static unsigned char argomentoInoltrato[8][256];
typedef struct {
    int in_pausa_Stato,interattivo,ABIDiLinux,elenco_file[16]; unsigned estremiDelSocket[24],conteggioDegliArgomenti,lunghezzaDegliArgomenti[8];
    unsigned char argomento_array[8][256],Autorizzazioni_elenco[USER_pagina_CONTA_NUMERI];
    uintptr_t memoria_dinamica; USER_frame esecuzione_frame;
    unsigned char virgola_mobile_Stato[528] __attribute__((aligned(16)));
} processoSalvato;
static processoSalvato salvataggioEseguito[4];
static int proprietario_oggetto,interattivo;
static uint32_t numero_dell_utente[4], USER_START_time[4], tempoUtenteAccumulato[4], USER_esecuzione_time[4], Avanti_numero_dell_utente=10;
static unsigned char USER_comando_nome[4][288];
uint32_t leggiStatoUtente(unsigned voce_VALORE, unsigned INDICE) {
    unsigned funzione_INDICE=INDICE&3;
    int Stato_VALORE=(attivo && proprietario_oggetto==(int)funzione_INDICE) ? 1 : salvataggioEseguito[funzione_INDICE].in_pausa_Stato ? 2 : 0;
    if (voce_VALORE==0) return Stato_VALORE;
    if (!Stato_VALORE) return 0;
    if (voce_VALORE==1) return numero_dell_utente[funzione_INDICE];
    if (voce_VALORE==2) {
        unsigned char *elencoDellePagine=Stato_VALORE==1?Autorizzazioni_elenco:salvataggioEseguito[funzione_INDICE].Autorizzazioni_elenco;
        unsigned pagina_CONTA_NUMERI=0; for (unsigned indiceOrdinale=0; indiceOrdinale<USER_pagina_CONTA_NUMERI; indiceOrdinale++) if(elencoDellePagine[indiceOrdinale]) pagina_CONTA_NUMERI++;
        return pagina_CONTA_NUMERI*4;
    }
    if (voce_VALORE==3) return (uint32_t)millisecondiDellaScheda()-USER_START_time[funzione_INDICE];
    if (voce_VALORE==4) return tempoUtenteAccumulato[funzione_INDICE]+(Stato_VALORE==1?(uint32_t)millisecondiDellaScheda()-USER_esecuzione_time[funzione_INDICE]:0);
    if (voce_VALORE==5) return INDICE/4<sizeof(USER_comando_nome[0])?USER_comando_nome[funzione_INDICE][INDICE/4]:0;
    return 0;
}
uintptr_t inizioDegliArgomentiDellaScheda(uintptr_t voce_CONTA_NUMERI) {
    if (attivo || voce_CONTA_NUMERI > 8) return (uint32_t)-22;
    quantitàDiArgomentiInoltrati = voce_CONTA_NUMERI;
    memset(lunghezzaDellArgomentoInoltrato, 0, sizeof(lunghezzaDellArgomentoInoltrato));
    memset(argomentoInoltrato, 0, sizeof(argomentoInoltrato));
    return 0;
}
uintptr_t byteDegliArgomentiDellaScheda(uintptr_t CERCA_INDICE, uintptr_t Regolari_funzione, uintptr_t byte_dati) {
    if (attivo || CERCA_INDICE >= quantitàDiArgomentiInoltrati || Regolari_funzione >= 255 || Regolari_funzione != lunghezzaDellArgomentoInoltrato[CERCA_INDICE] || !byte_dati || byte_dati > 255)
        return (uint32_t)-22;
    argomentoInoltrato[CERCA_INDICE][Regolari_funzione] = byte_dati;
    lunghezzaDellArgomentoInoltrato[CERCA_INDICE] = Regolari_funzione + 1;
    return 0;
}
static void sincronizzaTabelle(void) {
    __asm__ volatile("dsb sy; tlbi vmalle1; dsb sy; isb" ::: "memory");
}
static uint64_t clock_VALORE(void) { uint64_t datiTemporanei; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(datiTemporanei)); return datiTemporanei; }
static void Stop_TIMEOUT(void) {
    __asm__ volatile("msr cntp_ctl_el0, xzr; isb; dsb sy" ::: "memory");
    computer_registro(IRQ_distributore + 0x280) = 1u << 30;
    __asm__ volatile("dsb sy" ::: "memory");
}
static void START_TIMEOUT(void) {
    uint64_t valoreDellaSpaziatura = FREQUENZA * 2, abilitare = 1;
    scadenza_time = clock_VALORE() + valoreDellaSpaziatura;
    __asm__ volatile("msr cntp_tval_el0, %0; msr cntp_ctl_el0, %1; isb" :: "r"(valoreDellaSpaziatura), "r"(abilitare) : "memory");
}
void inizializzaSistemaUtente(void) {
    for (unsigned blocco_di_dati = 0; blocco_di_dati < 4; blocco_di_dati++) {
        radice_e_mail[blocco_di_dati] = (uintptr_t)mezzo[blocco_di_dati] | 3;
        for (unsigned indiceOrdinale = 0; indiceOrdinale < 512; indiceOrdinale++) {
            uintptr_t e_mail = ((uintptr_t)blocco_di_dati << 30) | ((uintptr_t)indiceOrdinale << 21);
            mezzo[blocco_di_dati][indiceOrdinale] = e_mail | 1 | accesso_marcatore | USER_no_Esegui;
            if (e_mail >= 0xfc000000ul) mezzo[blocco_di_dati][indiceOrdinale] |= no_Esegui_privilegio; // Device-nGnRnE
            else mezzo[blocco_di_dati][indiceOrdinale] |= normale_Memoria; // Normal, non-cacheable
        }
    }
    for (unsigned SECONDO_VALORE = 0; SECONDO_VALORE < USER_pagina_CONTA_NUMERI / 512; SECONDO_VALORE++)
        mezzo[0][(USER_BASE >> 21) + SECONDO_VALORE] = (uintptr_t)(pagina_elenco + SECONDO_VALORE * 512) | 3;
    for (unsigned indiceOrdinale = 0; indiceOrdinale < USER_pagina_CONTA_NUMERI; indiceOrdinale++) pagina_elenco[indiceOrdinale] = (USER_BASE + indiceOrdinale * dimensioni_della_pagina) | kernel_pagina;
    uint64_t Memoria_attributo_registro = 0x4400, e_mail_Traduzione_controllo = 32 | (3ul << 12) | (1ul << 23), registroDiControlloDelSistema;
    __asm__ volatile("dsb sy; msr mair_el1, %0; msr tcr_el1, %1; msr ttbr0_el1, %2; msr ttbr1_el1, xzr; isb"
        :: "r"(Memoria_attributo_registro), "r"(e_mail_Traduzione_controllo), "r"((uintptr_t)radice_e_mail) : "memory");
    sincronizzaTabelle();
    __asm__ volatile("mrs %0, sctlr_el1" : "=r"(registroDiControlloDelSistema));
    registroDiControlloDelSistema = (registroDiControlloDelSistema & ~((1ul << 2) | (1ul << 12))) | 1;
    __asm__ volatile("msr sctlr_el1, %0; isb" :: "r"(registroDiControlloDelSistema) : "memory");
    uint64_t virgola_mobile_Stato = 3ul << 20;
    __asm__ volatile("msr cpacr_el1, %0; isb" :: "r"(virgola_mobile_Stato) : "memory");
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(FREQUENZA));
    Stop_TIMEOUT();
    // Pi4 GIC-400, non-secure physical timer PPI 30. IRQ는 EL0 punto_di_ingresso_VALORE 때만 Consenti_VALORE.
    computer_registro(IRQ_distributore) = 0;
    computer_registro(IRQ_distributore + 0x180) = 0xffffffff;
    computer_registro(IRQ_distributore + 0x80) = 0xffffffff;
    computer_registro(IRQ_distributore + 0x280) = 1u << 30;
    computer_registro(IRQ_distributore + 0x41c) = 0x80808080;
    computer_registro(IRQ_distributore + 0x100) = 1u << 30;
    computer_registro(IRQ_CPU_interfaccia + 4) = 0xff;
    computer_registro(IRQ_CPU_interfaccia + 8) = 0;
    // Security 확장이 없는 GICv2는 Secure 뷰로 보인다. Group1 enable과
    // AckCtl을 함께 설정해야 IRQ 30을 IAR에서 reparto_IT_normale 확인할 numero 있다.
    int Sicurezza = (computer_registro(IRQ_distributore + 4) & (1u << 10)) != 0;
    computer_registro(IRQ_distributore) = Sicurezza ? 1 : 3;
    computer_registro(IRQ_CPU_interfaccia) = Sicurezza ? 1 : 7;
    __asm__ volatile("dsb sy; isb" ::: "memory");
}

typedef struct {
    unsigned char identificatoreDellaStruttura[16]; uint16_t TIPO_area, computer_TIPO; uint32_t numero_di_versione;
    uint64_t punto_di_ingresso, app_Intestazione_SCARTO, intestazione_della_sezione_SCARTO; uint32_t configurazione_BITS;
    uint16_t eseguibile_Intestazione_ridimensionare, app_Intestazione_voce_ridimensionare, app_Intestazione_CONTA_NUMERI, intestazione_della_sezione_voce_ridimensionare, intestazione_della_sezione_CONTA_NUMERI, sezione_nome_tabella_INDICE;
} intestazioneELF;
typedef struct { uint32_t TIPO_area, configurazione_BITS; uint64_t SCARTO_VALORE, e_mail, fisico_e_mail, dimensioneNelFile, dimensioneInMemoria, allineare_limite; } programmaELF;
_Static_assert(sizeof(intestazioneELF) == 64 && sizeof(programmaELF) == 56, "ELF layout");
_Static_assert(sizeof(USER_frame) == 272, "exception assembly layout");
static int eraContenuto(uint64_t SCARTO_VALORE, uint64_t Dimensione, uint64_t chiudere_SCARTO) {
    return SCARTO_VALORE <= chiudere_SCARTO && Dimensione <= chiudere_SCARTO - SCARTO_VALORE;
}
static int verificaInformazioneAusiliaria(const unsigned char *dati_funzione, size_t Dimensione) {
    size_t Regolari_funzione = 0;
    while (eraContenuto(Regolari_funzione, 12, Dimensione)) {
        uint32_t elementiLessicali[3]; memcpy(elementiLessicali, dati_funzione + Regolari_funzione, 12); Regolari_funzione += 12;
        uint64_t dimensioneDelCampoNome = ((uint64_t)elementiLessicali[0] + 3) & ~3ul;
        uint64_t dimensioneDellaDescrizione = ((uint64_t)elementiLessicali[1] + 3) & ~3ul;
        if (!eraContenuto(Regolari_funzione, dimensioneDelCampoNome, Dimensione) || !eraContenuto(Regolari_funzione + dimensioneDelCampoNome, dimensioneDellaDescrizione, Dimensione)) return 0;
        const unsigned char Nome[] = {'J','K','O','R','O','S',0};
        int èUguale = elementiLessicali[0] == sizeof(Nome) && elementiLessicali[1] == 4 && elementiLessicali[2] == 1;
        if (èUguale) for (unsigned indiceOrdinale = 0; indiceOrdinale < sizeof(Nome); indiceOrdinale++) if (dati_funzione[Regolari_funzione + indiceOrdinale] != Nome[indiceOrdinale]) èUguale = 0;
        uint32_t numero_di_versione = 0;
        if (èUguale) memcpy(&numero_di_versione, dati_funzione + Regolari_funzione + dimensioneDelCampoNome, 4);
        if (èUguale && numero_di_versione == 1) return 1;
        Regolari_funzione += dimensioneDelCampoNome + dimensioneDellaDescrizione;
    }
    return 0;
}
static int convalidaFileELF(const unsigned char *dati, size_t Dimensione, int modalitàLinux) {
    if (Dimensione < sizeof(intestazioneELF)) return USER_eseguibile_errore;
    intestazioneELF eseguibile_Intestazione; memcpy(&eseguibile_Intestazione, dati, sizeof(eseguibile_Intestazione));
    if (eseguibile_Intestazione.identificatoreDellaStruttura[0] != 127 || eseguibile_Intestazione.identificatoreDellaStruttura[1] != 'E' || eseguibile_Intestazione.identificatoreDellaStruttura[2] != 'L' || eseguibile_Intestazione.identificatoreDellaStruttura[3] != 'F' ||
        eseguibile_Intestazione.identificatoreDellaStruttura[4] != 2 || eseguibile_Intestazione.identificatoreDellaStruttura[5] != 1 || eseguibile_Intestazione.identificatoreDellaStruttura[6] != 1 || (eseguibile_Intestazione.identificatoreDellaStruttura[7] != 0 && (!modalitàLinux || eseguibile_Intestazione.identificatoreDellaStruttura[7] != 3)) ||
        eseguibile_Intestazione.TIPO_area != 2 || eseguibile_Intestazione.computer_TIPO != 183 || eseguibile_Intestazione.numero_di_versione != 1 || eseguibile_Intestazione.configurazione_BITS || eseguibile_Intestazione.eseguibile_Intestazione_ridimensionare != sizeof(eseguibile_Intestazione) ||
        eseguibile_Intestazione.app_Intestazione_voce_ridimensionare != sizeof(programmaELF) || !eseguibile_Intestazione.app_Intestazione_CONTA_NUMERI || eseguibile_Intestazione.app_Intestazione_CONTA_NUMERI > 16 ||
        eseguibile_Intestazione.app_Intestazione_SCARTO < sizeof(eseguibile_Intestazione) || !eraContenuto(eseguibile_Intestazione.app_Intestazione_SCARTO, (uint64_t)eseguibile_Intestazione.app_Intestazione_CONTA_NUMERI * sizeof(programmaELF), Dimensione)) return USER_eseguibile_errore;
    uint8_t capacitàUtilizzata[(USER_foto_chiudere - USER_BASE) / dimensioni_della_pagina] = {0};
    int valido_punto_di_ingresso = 0, ABI_OK = 0, caricamenti = 0;
    for (unsigned indiceOrdinale = 0; indiceOrdinale < eseguibile_Intestazione.app_Intestazione_CONTA_NUMERI; indiceOrdinale++) {
        programmaELF dati_funzione; memcpy(&dati_funzione, dati + eseguibile_Intestazione.app_Intestazione_SCARTO + indiceOrdinale * sizeof(dati_funzione), sizeof(dati_funzione));
        if (dati_funzione.TIPO_area == 4) {
            if (!eraContenuto(dati_funzione.SCARTO_VALORE, dati_funzione.dimensioneNelFile, Dimensione)) return USER_eseguibile_errore;
            if (verificaInformazioneAusiliaria(dati + dati_funzione.SCARTO_VALORE, dati_funzione.dimensioneNelFile)) ABI_OK = 1;
            continue;
        }
        if (dati_funzione.TIPO_area == 0 || dati_funzione.TIPO_area == 6 || (dati_funzione.TIPO_area == 0x6474e551 && !(dati_funzione.configurazione_BITS & 1))) continue;
        if (dati_funzione.TIPO_area != 1) return USER_eseguibile_errore; // PT_INTERP, DYNAMIC, TLS nonSupportato
        if (!dati_funzione.dimensioneInMemoria) continue;
        if (dati_funzione.configurazione_BITS & ~7u || !(dati_funzione.configurazione_BITS & 4) || (dati_funzione.configurazione_BITS & 3) == 3 || dati_funzione.dimensioneNelFile > dati_funzione.dimensioneInMemoria ||
            (dati_funzione.dimensioneNelFile && !eraContenuto(dati_funzione.SCARTO_VALORE, dati_funzione.dimensioneNelFile, Dimensione)) || dati_funzione.e_mail < USER_BASE ||
            !eraContenuto(dati_funzione.e_mail, dati_funzione.dimensioneInMemoria, USER_foto_chiudere) ||
            (!modalitàLinux && ((dati_funzione.e_mail & (dimensioni_della_pagina - 1)) || (dati_funzione.SCARTO_VALORE & (dimensioni_della_pagina - 1)) || dati_funzione.allineare_limite != dimensioni_della_pagina)) ||
            (modalitàLinux && (((dati_funzione.e_mail ^ dati_funzione.SCARTO_VALORE) & (dimensioni_della_pagina - 1)) || !dati_funzione.allineare_limite ||
                (dati_funzione.allineare_limite & (dati_funzione.allineare_limite - 1)) || dati_funzione.allineare_limite > 0x200000 || ((dati_funzione.e_mail ^ dati_funzione.SCARTO_VALORE) & (dati_funzione.allineare_limite - 1))))) return USER_eseguibile_errore;
        unsigned primaVoce = (dati_funzione.e_mail - USER_BASE) / dimensioni_della_pagina;
        unsigned voce_CONTA_NUMERI = ((dati_funzione.e_mail & (dimensioni_della_pagina - 1)) + dati_funzione.dimensioneInMemoria + dimensioni_della_pagina - 1) / dimensioni_della_pagina;
        for (unsigned pagina_VALORE = primaVoce; pagina_VALORE < primaVoce + voce_CONTA_NUMERI; pagina_VALORE++) {
            if (capacitàUtilizzata[pagina_VALORE]) return USER_eseguibile_errore;
            capacitàUtilizzata[pagina_VALORE] = 1;
        }
        if ((dati_funzione.configurazione_BITS & 1) && eseguibile_Intestazione.punto_di_ingresso >= dati_funzione.e_mail && eseguibile_Intestazione.punto_di_ingresso < dati_funzione.e_mail + dati_funzione.dimensioneNelFile && !(eseguibile_Intestazione.punto_di_ingresso & 3)) valido_punto_di_ingresso = 1;
        caricamenti++;
    }
    return valido_punto_di_ingresso && (modalitàLinux ? !ABI_OK : ABI_OK) && caricamenti ? 0 : USER_eseguibile_errore;
}
int convalidaELFUtente(const unsigned char *dati, size_t Dimensione) { return convalidaFileELF(dati, Dimensione, 0); }
static void layout_di_pagina(uintptr_t e_mail, uint64_t configurazione_BITS, unsigned autorizzazioni) {
    unsigned CERCA_INDICE = (e_mail - USER_BASE) / dimensioni_della_pagina;
    pagina_elenco[CERCA_INDICE] = e_mail | configurazione_BITS;
    Autorizzazioni_elenco[CERCA_INDICE] = autorizzazioni;
}
static int USER_intervallo(uintptr_t e_mail, size_t voce_CONTA_NUMERI, int scritturaInCorso) {
    if (e_mail < USER_BASE || !eraContenuto(e_mail, voce_CONTA_NUMERI, USER_chiudere)) return 0;
    if (!voce_CONTA_NUMERI) return 1;
    unsigned primaVoce = (e_mail - USER_BASE) / dimensioni_della_pagina, ultimoElemento = (e_mail + voce_CONTA_NUMERI - 1 - USER_BASE) / dimensioni_della_pagina;
    for (unsigned indiceOrdinale = primaVoce; indiceOrdinale <= ultimoElemento; indiceOrdinale++) if (!(Autorizzazioni_elenco[indiceOrdinale] & (scritturaInCorso ? 2 : 1))) return 0;
    return 1;
}
static int copiare_percorso(uintptr_t e_mail, char *percorso) {
    for (unsigned indiceOrdinale = 0; indiceOrdinale < 65; indiceOrdinale++) {
        if (!USER_intervallo(e_mail, 1, 0)) return -14;
        percorso[indiceOrdinale] = *(const char *)e_mail++;
        if (!percorso[indiceOrdinale]) return 0;
    }
    return -36;
}
static intptr_t kernel_KR(intptr_t risultato) { return risultato < 0 ? -numero_errore : risultato; }
static int descrittoreDiFileMappato(uint64_t handle_di_file) { return handle_di_file >= 3 && handle_di_file < 19 ? elenco_file[handle_di_file - 3] : -1; }
static int socket_endpoint_proprietario(uint64_t handle_di_file) { return handle_di_file >= 32 && handle_di_file < 56 && estremiDelSocket[handle_di_file - 32]; }
static int e_mail_input(uintptr_t valorePuntato, size_t durata_VALORE, struct pk_sockaddr_in *e_mail) {
    if (durata_VALORE != sizeof(*e_mail)) return -22;
    if (!USER_intervallo(valorePuntato, durata_VALORE, 0)) return -14;
    memcpy(e_mail, (const void *)valorePuntato, sizeof(*e_mail));
    return e_mail->sin_family == AF_INET ? 0 : -97;
}
static int e_mail_output_assegno(uintptr_t valorePuntato, uintptr_t durata_puntatore, pk_socklen_t *buffer_capacità) {
    if (!USER_intervallo(durata_puntatore, sizeof(*buffer_capacità), 1)) return -14;
    memcpy(buffer_capacità, (const void *)durata_puntatore, sizeof(*buffer_capacità));
    if (*buffer_capacità > sizeof(struct pk_sockaddr_in)) *buffer_capacità = sizeof(struct pk_sockaddr_in);
    if (*buffer_capacità && !USER_intervallo(valorePuntato, *buffer_capacità, 1)) return -14;
    return 0;
}
static void e_mail_output(uintptr_t valorePuntato, uintptr_t durata_puntatore, pk_socklen_t buffer_capacità, int e_mail, int numero_di_porta) {
    struct pk_sockaddr_in VALORE; memset(&VALORE, 0, sizeof(VALORE));
    VALORE.sin_family = AF_INET; VALORE.sin_port = pk_htons(numero_di_porta); VALORE.sin_addr.s_addr = pk_htonl(e_mail);
    if (buffer_capacità) memcpy((void *)valorePuntato, &VALORE, buffer_capacità);
    pk_socklen_t durata_VALORE = sizeof(VALORE); memcpy((void *)durata_puntatore, &durata_VALORE, sizeof(durata_VALORE));
}
extern uintptr_t scheda_Canale(uintptr_t, uintptr_t);
static intptr_t nativo_Sistema_Chiama(USER_frame *File_voce) {
    uintptr_t primoValore = File_voce->registro_dati[0], SECONDO_VALORE = File_voce->registro_dati[1], punto_di_codice = File_voce->registro_dati[2];
    char percorso[65];
    int handle_di_file, risultato;
    switch (File_voce->registro_dati[8]) {
    case 0: return 1; // nativo ABI 버전
    case 1: // write: puntatore 전체를 검사한 BACK_VALORE uscitaTesto/file cambiare_VALORE
        if (punto_di_codice > 65536) return -22;
        if (!USER_intervallo(SECONDO_VALORE, punto_di_codice, 0)) return -14;
        if (primoValore == 1 || primoValore == 2) {
            uint64_t START_output=clock_VALORE();
            for (size_t indiceOrdinale = 0; indiceOrdinale < punto_di_codice; indiceOrdinale++) scheda_Canale(primoValore, ((const unsigned char *)SECONDO_VALORE)[indiceOrdinale]);
            /* 큰 tty를 그린 kernel_VALORE 시간만 돌려준다. EL0 Calcolo 기한은 늘리지 않는다. */
            if(interattivo){
                scadenza_time+=clock_VALORE()-START_output;
                __asm__ volatile("msr cntp_cval_el0, %0; isb" :: "r"(scadenza_time) : "memory");
            }
            return punto_di_codice;
        }
        if(primoValore>=40&&socket_endpoint_proprietario(primoValore)){
            size_t articolo_CONTA_NUMERI=punto_di_codice>512?512:punto_di_codice;for(size_t indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++)scriviSullaReteJava(indiceOrdinale,((const unsigned char *)SECONDO_VALORE)[indiceOrdinale]);return scriviNelFlussoJava(primoValore,articolo_CONTA_NUMERI);
        }
        handle_di_file = descrittoreDiFileMappato(primoValore); if (handle_di_file < 0) return -9;
        return kernel_KR(pk_write(handle_di_file, (const void *)SECONDO_VALORE, punto_di_codice));
    case 2:
        if (punto_di_codice > 65536) return -22;
        if (!USER_intervallo(SECONDO_VALORE, punto_di_codice, 1)) return -14;
        if (primoValore == 0) {
            size_t articolo_CONTA_NUMERI = 0;
            while (articolo_CONTA_NUMERI < punto_di_codice) {
                int carattere_VALORE = (int32_t)leggiCarattereDallaScheda(); if (carattere_VALORE == -2) return articolo_CONTA_NUMERI; if (carattere_VALORE < 0) break;
                ((unsigned char *)SECONDO_VALORE)[articolo_CONTA_NUMERI++] = carattere_VALORE;
            }
            return articolo_CONTA_NUMERI ? (intptr_t)articolo_CONTA_NUMERI : (punto_di_codice ? -11 : 0);
        }
        if(primoValore>=40&&socket_endpoint_proprietario(primoValore)){
            risultato=leggiDalFlussoJava(primoValore,punto_di_codice>512?512:punto_di_codice);if(risultato>0)for(int indiceOrdinale=0;indiceOrdinale<risultato;indiceOrdinale++)((unsigned char *)SECONDO_VALORE)[indiceOrdinale]=leggiDallaReteJava(indiceOrdinale);return risultato;
        }
        handle_di_file = descrittoreDiFileMappato(primoValore); if (handle_di_file < 0) return -9;
        return kernel_KR(pk_read(handle_di_file, (void *)SECONDO_VALORE, punto_di_codice));
    case 3:
        risultato = copiare_percorso(primoValore, percorso); if (risultato) return risultato;
        if (SECONDO_VALORE > 0x7ff) return -22;
        for (unsigned indiceOrdinale = 0; indiceOrdinale < 16; indiceOrdinale++) if (elenco_file[indiceOrdinale] < 0) {
            handle_di_file = pk_open(percorso, (int)SECONDO_VALORE, 0600);
            if (handle_di_file < 0) return -numero_errore;
            elenco_file[indiceOrdinale] = handle_di_file; return indiceOrdinale + 3;
        }
        return -24;
    case 4:
        if (socket_endpoint_proprietario(primoValore)) { risultato = Chiudi_socket_endpoint(primoValore); if (!risultato) estremiDelSocket[primoValore - 32] = 0; return risultato; }
        handle_di_file = descrittoreDiFileMappato(primoValore); if (handle_di_file < 0) return -9;
        risultato = pk_close(handle_di_file); if (!risultato) elenco_file[primoValore - 3] = -1;
        return kernel_KR(risultato);
    case 5:
        handle_di_file = descrittoreDiFileMappato(primoValore); if (handle_di_file < 0) return -9;
        if (punto_di_codice > 2) return -22;
        return kernel_KR(pk_lseek(handle_di_file, (int64_t)SECONDO_VALORE, punto_di_codice));
    case 7: return millisecondiDellaScheda();
    case 8: { // brk: 별도 spazio_utente RW/NX heap_VALORE, 새로 노출되는 페이지는 0으로 inizializza
        if (!primoValore) return heap_chiudere;
        if (primoValore < USER_foto_chiudere || primoValore > USER_heap_chiudere) return -12;
        uintptr_t paginePrecedenti = (heap_chiudere + dimensioni_della_pagina - 1) & ~(dimensioni_della_pagina - 1);
        uintptr_t nuovePagine = (primoValore + dimensioni_della_pagina - 1) & ~(dimensioni_della_pagina - 1);
        if (nuovePagine > paginePrecedenti) {
            for (uintptr_t dati_funzione = paginePrecedenti; dati_funzione < nuovePagine; dati_funzione += dimensioni_della_pagina) layout_di_pagina(dati_funzione, kernel_pagina, 0);
            sincronizzaTabelle();
            memset((void *)paginePrecedenti, 0, nuovePagine - paginePrecedenti);
            for (uintptr_t dati_funzione = paginePrecedenti; dati_funzione < nuovePagine; dati_funzione += dimensioni_della_pagina) layout_di_pagina(dati_funzione, USER_in_lettura_scrittura, 3);
        } else {
            for (uintptr_t dati_funzione = nuovePagine; dati_funzione < paginePrecedenti; dati_funzione += dimensioni_della_pagina) {
                pagina_elenco[(dati_funzione - USER_BASE) / dimensioni_della_pagina] = 0; Autorizzazioni_elenco[(dati_funzione - USER_BASE) / dimensioni_della_pagina] = 0;
            }
        }
        heap_chiudere = primoValore; sincronizzaTabelle(); return primoValore;
    }
    case 9:
        handle_di_file = descrittoreDiFileMappato(primoValore); return handle_di_file < 0 ? -9 : kernel_KR(pk_size(handle_di_file));
    case 10:
        handle_di_file = descrittoreDiFileMappato(primoValore); return handle_di_file < 0 ? -9 : kernel_KR(pk_ftruncate(handle_di_file, (int64_t)SECONDO_VALORE));
    case 11:
        risultato = copiare_percorso(primoValore, percorso); return risultato ? risultato : kernel_KR(pk_unlink(percorso));
    case 12:
        handle_di_file = descrittoreDiFileMappato(primoValore); return handle_di_file < 0 ? -9 : kernel_KR(pk_fsync(handle_di_file));
    case 13: { // 그래픽 기초 API: spazio_utente 포인터로 MMIO/framebuffer를 직접 노출하지 않음
        uintptr_t larghezzaRichiesta = File_voce->registro_dati[3], richiesto_altezza_VALORE = File_voce->registro_dati[4];
        if (!memoriaVideoDellaScheda()) return -19;
        uintptr_t estensioneDelloSchermo = larghezzaDelloSchermoDellaScheda(), schermata_durata = scheda_schermata_altezza();
        if (primoValore > estensioneDelloSchermo || SECONDO_VALORE > schermata_durata || larghezzaRichiesta > estensioneDelloSchermo - primoValore || richiesto_altezza_VALORE > schermata_durata - SECONDO_VALORE) return -22;
        for (uintptr_t Y_coordinata = SECONDO_VALORE; Y_coordinata < SECONDO_VALORE + richiesto_altezza_VALORE; Y_coordinata++) for (uintptr_t coordinata_x = primoValore; coordinata_x < primoValore + larghezzaRichiesta; coordinata_x++) scheda_pixel(coordinata_x, Y_coordinata, punto_di_codice);
        return 0;
    }
    case 14: return (int32_t)leggiCarattereDallaScheda();
    case 15: // args(-1,0,0)=articolo_CONTA_NUMERI; args(index,buffer,capacity)=UTF-8 durata_VALORE
        if (primoValore == UINTPTR_MAX) return quantitàDiArgomentiInoltrati;
        if (primoValore >= quantitàDiArgomentiInoltrati) return -22;
        if (punto_di_codice <= lunghezzaDellArgomentoInoltrato[primoValore]) return -36;
        if (!USER_intervallo(SECONDO_VALORE, lunghezzaDellArgomentoInoltrato[primoValore] + 1, 1)) return -14;
        memcpy((void *)SECONDO_VALORE, argomentoInoltrato[primoValore], lunghezzaDellArgomentoInoltrato[primoValore] + 1);
        return lunghezzaDellArgomentoInoltrato[primoValore];
    case 16: // Interactive tty: cooperative wait renews the 2-second CPU deadline.
        if(primoValore==0){if(!interpreteInterattivoJava())return -95;interattivo=1;return scheda_Terminale(13);}
        if(primoValore==2){interattivo=0;return 0;}
        if(primoValore==3)return scheda_Terminale(13);
        if(primoValore!=1||!interattivo)return -22;
        risultato=(int32_t)leggiCarattereDallaScheda();
        if(risultato==-4096)return risultato;
        START_TIMEOUT();return risultato<0?-11:risultato;
    case 17: { // 유한한 협력 aspetta_VALORE: comunicazione 처리를 계속하며 CPU 독점 제한을 새로 시작한다.
        if (primoValore > 100) return -22;
        uint64_t chiudere_time = clock_VALORE() + FREQUENZA * primoValore / 1000;
        do { ispezionaRete(); ispezionaTrasferimentoDiFile(); __asm__ volatile("yield"); } while (clock_VALORE() < chiudere_time);
        START_TIMEOUT(); return 0;
    }
    case 18: { // kind(0), mkdir(1), rmdir(2); VFS가 경로와 padre_VALORE·빈 폴더를 검사한다.
        if (SECONDO_VALORE > 2) return -22;
        risultato = copiare_percorso(primoValore, percorso); if (risultato) return risultato;
        unsigned durata_VALORE = 0; while (percorso[durata_VALORE]) durata_VALORE++;
        risultato = inizioDelPercorsoJava(durata_VALORE); if (risultato < 0) return risultato;
        for (unsigned indiceOrdinale = 0; indiceOrdinale < durata_VALORE; indiceOrdinale++) byteDelPercorsoJava(indiceOrdinale, (unsigned char)percorso[indiceOrdinale]);
        return SECONDO_VALORE == 0 ? tipoDiVoceJava() : SECONDO_VALORE == 1 ? creaDirectoryJava() : rimuoviDirectoryJava();
    }
    case 20:
        if(primoValore==5){int carattere_VALORE=(int32_t)leggiCarattereDallaScheda();if(carattere_VALORE==-4096)return carattere_VALORE;if(carattere_VALORE>=0)premiSulloSchermo(proprietario_oggetto,carattere_VALORE);START_TIMEOUT();}
        if(primoValore==3&&punto_di_codice){if(!interpreteInterattivoJava())return -95;interattivo=1;scheda_Terminale(300);}
        return invocaSchermo(proprietario_oggetto,primoValore,SECONDO_VALORE,punto_di_codice,File_voce->registro_dati[3],File_voce->registro_dati[4],File_voce->registro_dati[5]);
    case 21:
        if(punto_di_codice>127)return -22;if(!USER_intervallo(SECONDO_VALORE,punto_di_codice*sizeof(uint32_t),0))return -14;
        return schermata_SMS(proprietario_oggetto,primoValore,(const uint32_t *)SECONDO_VALORE,punto_di_codice);
    case 22: // schermata Dimensione query_VALORE: 0=larghezza, 1=altezza_VALORE. 사용자에게 주소를 노출하지 않는다.
        if (primoValore > 1) return -22;
        if (!memoriaVideoDellaScheda()) return -19;
        return primoValore == 0 ? larghezzaDelloSchermoDellaScheda() : scheda_schermata_altezza();
    case 32:
        if (primoValore != AF_INET) return -97;
        if(SECONDO_VALORE==SOCK_STREAM&&(punto_di_codice==0||punto_di_codice==6))risultato=creaFlussoJava();
        else if(SECONDO_VALORE==SOCK_DGRAM&&(punto_di_codice==0||punto_di_codice==IPPROTO_UDP))risultato=creaSocketJava(primoValore,SECONDO_VALORE,punto_di_codice);
        else return -93;
        if (risultato >= 32 && risultato < 56) estremiDelSocket[risultato - 32] = 1;
        return risultato;
    case 33: {
        if (!socket_endpoint_proprietario(primoValore)) return -9;
        struct pk_sockaddr_in e_mail;
        risultato = e_mail_input(SECONDO_VALORE, punto_di_codice, &e_mail); if (risultato) return risultato;
        return primoValore>=40?associaFlussoJava(primoValore,pk_htonl(e_mail.sin_addr.s_addr),pk_htons(e_mail.sin_port)):associaSocketJava(primoValore, pk_htonl(e_mail.sin_addr.s_addr), pk_htons(e_mail.sin_port));
    }
    case 34: {
        if (!socket_endpoint_proprietario(primoValore)) return -9;
        if(primoValore>=40)return -95;
        if (File_voce->registro_dati[3]) return -95;
        if (punto_di_codice > 512) return -90;
        if (punto_di_codice && !USER_intervallo(SECONDO_VALORE, punto_di_codice, 0)) return -14;
        struct pk_sockaddr_in e_mail;
        risultato = e_mail_input(File_voce->registro_dati[4], File_voce->registro_dati[5], &e_mail); if (risultato) return risultato;
        for (unsigned indiceOrdinale = 0; indiceOrdinale < punto_di_codice; indiceOrdinale++) scriviSullaReteJava(indiceOrdinale, ((const unsigned char *)SECONDO_VALORE)[indiceOrdinale]);
        return inviaSullaReteJava(primoValore, pk_htonl(e_mail.sin_addr.s_addr), pk_htons(e_mail.sin_port), punto_di_codice);
    }
    case 35: {
        if (!socket_endpoint_proprietario(primoValore)) return -9;
        if(primoValore>=40)return -95;
        if (File_voce->registro_dati[3]) return -95;
        if (punto_di_codice > 512) return -90;
        if (punto_di_codice && !USER_intervallo(SECONDO_VALORE, punto_di_codice, 1)) return -14;
        pk_socklen_t buffer_capacità = 0;
        if (File_voce->registro_dati[4]) { risultato = e_mail_output_assegno(File_voce->registro_dati[4], File_voce->registro_dati[5], &buffer_capacità); if (risultato) return risultato; }
        risultato = riceviDallaReteJava(primoValore, punto_di_codice); if (risultato < 0) return risultato;
        for (int indiceOrdinale = 0; indiceOrdinale < risultato; indiceOrdinale++) ((unsigned char *)SECONDO_VALORE)[indiceOrdinale] = leggiDallaReteJava(indiceOrdinale);
        if (File_voce->registro_dati[4]) e_mail_output(File_voce->registro_dati[4], File_voce->registro_dati[5], buffer_capacità, destinazioneRemotaJava(primoValore), controparteDiReteJava(primoValore));
        return risultato;
    }
    case 36: {
        if (!socket_endpoint_proprietario(primoValore)) return -9;
        pk_socklen_t buffer_capacità;
        risultato = e_mail_output_assegno(SECONDO_VALORE, punto_di_codice, &buffer_capacità); if (risultato) return risultato;
        e_mail_output(SECONDO_VALORE,punto_di_codice,buffer_capacità,primoValore>=40?indirizzoDelFlussoJava(primoValore):indirizzoDiReteJava(primoValore),primoValore>=40?portaDelFlussoJava(primoValore):portaDiReteJava(primoValore)); return 0;
    }
    case 37: {
        if(primoValore<40||!socket_endpoint_proprietario(primoValore))return -9;struct pk_sockaddr_in e_mail;
        risultato=e_mail_input(SECONDO_VALORE,punto_di_codice,&e_mail);if(risultato)return risultato;
        return connettiFlussoJava(primoValore,pk_htonl(e_mail.sin_addr.s_addr),pk_htons(e_mail.sin_port));
    }
    case 38: return primoValore>=40&&socket_endpoint_proprietario(primoValore)?ascoltaFlussoJava(primoValore,SECONDO_VALORE):-9;
    case 39:
        if(primoValore<40||!socket_endpoint_proprietario(primoValore))return -9;
        if(SECONDO_VALORE||punto_di_codice)return -95;risultato=accettaFlussoJava(primoValore);if(risultato>=40&&risultato<56)estremiDelSocket[risultato-32]=1;return risultato;
    case 40: return primoValore>=40&&socket_endpoint_proprietario(primoValore)?controparteDelFlussoJava(primoValore):-9;
    default: return -38; // nonSupportato 기능을 성공으로 가장하지 않음
    }
}
#include "CompatibilitàLinux.inc"
static intptr_t chiamata_di_sistema(USER_frame *File_voce) {
    ispezionaRete();
    return ABIDiLinux ? chiamataDiSistemaLinux(File_voce) : nativo_Sistema_Chiama(File_voce);
}
static void Reso_kernel(USER_frame *File_voce, int risultato) {
    Stop_TIMEOUT();
    File_voce->registro_dati[0] = (uint64_t)(int64_t)risultato;
    File_voce->comando_funzione = (uintptr_t)USER_Reso;
    File_voce->codice_di_stato = 0x3c5; // EL1h, DAIF masked
}
int eccezione_utente(USER_frame *File_voce, unsigned INTERCETTA) {
    if (!attivo || (File_voce->codice_di_stato & 15) != 0) return 0;
    if (INTERCETTA) {
        uint32_t accettazione_VALORE = computer_registro(IRQ_CPU_interfaccia + 0xc), identificatore_VALORE = accettazione_VALORE & 1023;
        if (identificatore_VALORE == 30) { Reso_kernel(File_voce, USER_TIMEOUT); computer_registro(IRQ_CPU_interfaccia + 0x10) = accettazione_VALORE; return 1; }
        if (identificatore_VALORE < 1020) computer_registro(IRQ_CPU_interfaccia + 0x10) = accettazione_VALORE;
        return 1;
    }
    uint64_t eccezione_Stato; __asm__ volatile("mrs %0, esr_el1" : "=r"(eccezione_Stato));
    if (clock_VALORE() >= scadenza_time) { Reso_kernel(File_voce, USER_TIMEOUT); return 1; }
    unsigned eccezione_area = eccezione_Stato >> 26;
    if (eccezione_area == 0x15 && (eccezione_Stato & 0xffff) == 0) {
        if (ABIDiLinux ? File_voce->registro_dati[8] == 93 || File_voce->registro_dati[8] == 94 : File_voce->registro_dati[8] == 6) Reso_kernel(File_voce, (int)(File_voce->registro_dati[0] & 255));
        else {
            intptr_t risultato=chiamata_di_sistema(File_voce);
            if(risultato==-4096&&interattivo){
                salvataggioEseguito[proprietario_oggetto].esecuzione_frame=*File_voce;salvataggioEseguito[proprietario_oggetto].esecuzione_frame.comando_funzione-=4;
                salvaStatoInVirgolaMobileUtente(salvataggioEseguito[proprietario_oggetto].virgola_mobile_Stato);Reso_kernel(File_voce,interruzioneUtente);
            }else File_voce->registro_dati[0]=(uint64_t)risultato;
        }
    } else Reso_kernel(File_voce, eccezione_area == 0x24 ? USER_dati_errore : eccezione_area == 0x20 ? USER_esecuzione_errore : USER_non_valida_istruzione);
    return 1;
}

// 생성된 const ELF gruppo_VALORE: 실행은 반드시 app_f5044b9b 헤더 검증을 통과해야 한다.
typedef struct { const unsigned char *dati; size_t Dimensione; unsigned valoreInoltrato; } app;
#include "programs.h"
static void *snapshot(unsigned funzione_INDICE){return (void *)(0x04000000ul+funzione_INDICE*(USER_chiudere-USER_BASE));}
static int Fine_app(int risultato){
    tempoUtenteAccumulato[proprietario_oggetto]+=(uint32_t)millisecondiDellaScheda()-USER_esecuzione_time[proprietario_oggetto];
    Stop_TIMEOUT();attivo=0;
    if(risultato==interruzioneUtente){
        processoSalvato *stringa_dati=&salvataggioEseguito[proprietario_oggetto];stringa_dati->in_pausa_Stato=1;stringa_dati->interattivo=interattivo;stringa_dati->ABIDiLinux=ABIDiLinux;stringa_dati->memoria_dinamica=heap_chiudere;stringa_dati->conteggioDegliArgomenti=quantitàDiArgomentiInoltrati;
        memcpy(stringa_dati->Autorizzazioni_elenco,Autorizzazioni_elenco,sizeof(Autorizzazioni_elenco));memcpy(stringa_dati->elenco_file,elenco_file,sizeof(elenco_file));memcpy(stringa_dati->estremiDelSocket,estremiDelSocket,sizeof(estremiDelSocket));
        memcpy(stringa_dati->argomento_array,argomentoInoltrato,sizeof(argomentoInoltrato));memcpy(stringa_dati->lunghezzaDegliArgomenti,lunghezzaDellArgomentoInoltrato,sizeof(lunghezzaDellArgomentoInoltrato));
        for(unsigned indiceOrdinale=0;indiceOrdinale<USER_pagina_CONTA_NUMERI;indiceOrdinale++)if(Autorizzazioni_elenco[indiceOrdinale])memcpy((unsigned char *)snapshot(proprietario_oggetto)+indiceOrdinale*dimensioni_della_pagina,(void *)(USER_BASE+indiceOrdinale*dimensioni_della_pagina),dimensioni_della_pagina);
    }else{
        salvataggioEseguito[proprietario_oggetto].in_pausa_Stato=0;inizializzare_schermata(proprietario_oggetto);
        for(unsigned indiceOrdinale=0;indiceOrdinale<16;indiceOrdinale++)if(elenco_file[indiceOrdinale]>=0)pk_close(elenco_file[indiceOrdinale]);
        for(unsigned indiceOrdinale=0;indiceOrdinale<24;indiceOrdinale++)if(estremiDelSocket[indiceOrdinale])Chiudi_socket_endpoint(indiceOrdinale+32);
    }
    for(unsigned indiceOrdinale=0;indiceOrdinale<USER_pagina_CONTA_NUMERI;indiceOrdinale++){pagina_elenco[indiceOrdinale]=0;Autorizzazioni_elenco[indiceOrdinale]=0;}sincronizzaTabelle();return risultato;
}
uintptr_t scheda_controllo_utente(uintptr_t Azione){
    unsigned funzione_INDICE=Azione&15;if(funzione_INDICE>=4||attivo)return (uint32_t)-22;
    processoSalvato *stringa_dati=&salvataggioEseguito[funzione_INDICE];
    if(Azione>=32){if(stringa_dati->in_pausa_Stato){for(unsigned indiceOrdinale=0;indiceOrdinale<16;indiceOrdinale++)if(stringa_dati->elenco_file[indiceOrdinale]>=0)pk_close(stringa_dati->elenco_file[indiceOrdinale]);for(unsigned indiceOrdinale=0;indiceOrdinale<24;indiceOrdinale++)if(stringa_dati->estremiDelSocket[indiceOrdinale])Chiudi_socket_endpoint(indiceOrdinale+32);}stringa_dati->in_pausa_Stato=0;inizializzare_schermata(funzione_INDICE);return 0;}
    if(Azione>=16)return stringa_dati->in_pausa_Stato;
    if(!stringa_dati->in_pausa_Stato)return (uint32_t)-22;
    proprietario_oggetto=funzione_INDICE;interattivo=stringa_dati->interattivo;ABIDiLinux=stringa_dati->ABIDiLinux;heap_chiudere=stringa_dati->memoria_dinamica;quantitàDiArgomentiInoltrati=stringa_dati->conteggioDegliArgomenti;
    memcpy(elenco_file,stringa_dati->elenco_file,sizeof(elenco_file));memcpy(estremiDelSocket,stringa_dati->estremiDelSocket,sizeof(estremiDelSocket));memcpy(argomentoInoltrato,stringa_dati->argomento_array,sizeof(argomentoInoltrato));memcpy(lunghezzaDellArgomentoInoltrato,stringa_dati->lunghezzaDegliArgomenti,sizeof(lunghezzaDellArgomentoInoltrato));
    for(unsigned indiceOrdinale=0;indiceOrdinale<USER_pagina_CONTA_NUMERI;indiceOrdinale++)pagina_elenco[indiceOrdinale]=(USER_BASE+indiceOrdinale*dimensioni_della_pagina)|kernel_pagina;sincronizzaTabelle();
    memset((void *)USER_BASE,0,USER_chiudere-USER_BASE);
    for(unsigned indiceOrdinale=0;indiceOrdinale<USER_pagina_CONTA_NUMERI;indiceOrdinale++)if(stringa_dati->Autorizzazioni_elenco[indiceOrdinale])memcpy((void *)(USER_BASE+indiceOrdinale*dimensioni_della_pagina),(unsigned char *)snapshot(funzione_INDICE)+indiceOrdinale*dimensioni_della_pagina,dimensioni_della_pagina);
    memcpy(Autorizzazioni_elenco,stringa_dati->Autorizzazioni_elenco,sizeof(Autorizzazioni_elenco));
    for(unsigned indiceOrdinale=0;indiceOrdinale<USER_pagina_CONTA_NUMERI;indiceOrdinale++){unsigned dati_funzione=Autorizzazioni_elenco[indiceOrdinale];pagina_elenco[indiceOrdinale]=dati_funzione?(USER_BASE+indiceOrdinale*dimensioni_della_pagina)|(dati_funzione==3?USER_in_lettura_scrittura:dati_funzione==5?leggiEdEseguiComeUtente:USER_di_sola_lettura):0;}
    sincronizzaTabelle();__asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");attivo=1;stringa_dati->in_pausa_Stato=0;START_TIMEOUT();
    USER_esecuzione_time[proprietario_oggetto]=millisecondiDellaScheda();
    return (uint32_t)Fine_app(USER_CV(&stringa_dati->esecuzione_frame,stringa_dati->virgola_mobile_Stato));
}
static int eseguire_app(const unsigned char *dati, size_t Dimensione, unsigned valoreInoltrato, int modalitàLinux, const char *Nome) {
    if (attivo) return -16;
    proprietario_oggetto=scheda_Terminale(11);if(proprietario_oggetto<0||proprietario_oggetto>3||salvataggioEseguito[proprietario_oggetto].in_pausa_Stato)return -16;interattivo=0;
    int valido = convalidaFileELF(dati, Dimensione, modalitàLinux); if (valido) return valido;
    ABIDiLinux = modalitàLinux;
    unsigned nome_INDICE=0;
    while (*Nome && nome_INDICE<31) USER_comando_nome[proprietario_oggetto][nome_INDICE++]=(unsigned char)*Nome++;
    if (quantitàDiArgomentiInoltrati && lunghezzaDellArgomentoInoltrato[0]) {
        if (nome_INDICE) USER_comando_nome[proprietario_oggetto][nome_INDICE++]=' ';
        for (unsigned funzione_INDICE=0; funzione_INDICE<lunghezzaDellArgomentoInoltrato[0]; funzione_INDICE++) USER_comando_nome[proprietario_oggetto][nome_INDICE++]=argomentoInoltrato[0][funzione_INDICE];
    }
    USER_comando_nome[proprietario_oggetto][nome_INDICE]=0; numero_dell_utente[proprietario_oggetto]=Avanti_numero_dell_utente++;
    if (Avanti_numero_dell_utente>0x7fffffffu) Avanti_numero_dell_utente=10;
    USER_START_time[proprietario_oggetto]=millisecondiDellaScheda(); tempoUtenteAccumulato[proprietario_oggetto]=0;
    for (unsigned indiceOrdinale = 0; indiceOrdinale < USER_pagina_CONTA_NUMERI; indiceOrdinale++) pagina_elenco[indiceOrdinale] = (USER_BASE + indiceOrdinale * dimensioni_della_pagina) | kernel_pagina;
    sincronizzaTabelle();
    memset((void *)USER_BASE, 0, USER_chiudere - USER_BASE);
    memset(Autorizzazioni_elenco, 0, sizeof(Autorizzazioni_elenco));
    intestazioneELF eseguibile_Intestazione; memcpy(&eseguibile_Intestazione, dati, sizeof(eseguibile_Intestazione));
    for (unsigned indiceOrdinale = 0; indiceOrdinale < eseguibile_Intestazione.app_Intestazione_CONTA_NUMERI; indiceOrdinale++) {
        programmaELF dati_funzione; memcpy(&dati_funzione, dati + eseguibile_Intestazione.app_Intestazione_SCARTO + indiceOrdinale * sizeof(dati_funzione), sizeof(dati_funzione));
        if (dati_funzione.TIPO_area != 1 || !dati_funzione.dimensioneInMemoria) continue;
        if (dati_funzione.dimensioneNelFile) memcpy((void *)(uintptr_t)dati_funzione.e_mail, dati + dati_funzione.SCARTO_VALORE, dati_funzione.dimensioneNelFile);
        for (uintptr_t Regolari_funzione = dati_funzione.e_mail & ~(dimensioni_della_pagina - 1); Regolari_funzione < dati_funzione.e_mail + dati_funzione.dimensioneInMemoria; Regolari_funzione += dimensioni_della_pagina) {
            Autorizzazioni_elenco[(Regolari_funzione - USER_BASE) / dimensioni_della_pagina] = (dati_funzione.configurazione_BITS & 2) ? 3 : ((dati_funzione.configurazione_BITS & 1) ? 5 : 1);
        }
    }
    for (uintptr_t Regolari_funzione = USER_Pila_e_mail; Regolari_funzione < USER_chiudere; Regolari_funzione += dimensioni_della_pagina) Autorizzazioni_elenco[(Regolari_funzione - USER_BASE) / dimensioni_della_pagina] = 3;
    uintptr_t pilaIniziale = modalitàLinux ? pilaInizialeDiLinux(eseguibile_Intestazione.punto_di_ingresso) : USER_chiudere;
    for (unsigned indiceOrdinale = 0; indiceOrdinale < USER_pagina_CONTA_NUMERI; indiceOrdinale++) {
        unsigned autorizzazioni = Autorizzazioni_elenco[indiceOrdinale];
        pagina_elenco[indiceOrdinale] = autorizzazioni ? (USER_BASE + indiceOrdinale * dimensioni_della_pagina) | (autorizzazioni == 3 ? USER_in_lettura_scrittura : autorizzazioni == 5 ? leggiEdEseguiComeUtente : USER_di_sola_lettura) : 0;
    }
    sincronizzaTabelle();
    __asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");
    for (unsigned indiceOrdinale = 0; indiceOrdinale < 16; indiceOrdinale++) elenco_file[indiceOrdinale] = -1;
    memset(estremiDelSocket, 0, sizeof(estremiDelSocket));
    heap_chiudere = USER_foto_chiudere;
    attivo = 1; START_TIMEOUT();
    USER_esecuzione_time[proprietario_oggetto]=millisecondiDellaScheda();
    int risultato = USER_immettere(eseguibile_Intestazione.punto_di_ingresso, pilaIniziale, valoreInoltrato);
    return Fine_app(risultato);
}
uintptr_t scheda_USER_eseguire(uintptr_t CERCA_INDICE) {
    if (CERCA_INDICE >= sizeof(vociEseguibili) / sizeof(vociEseguibili[0])) return (uint32_t)-22;
    const char *Nome=CERCA_INDICE==10?"javac":CERCA_INDICE==11?"java":CERCA_INDICE==12?"python":CERCA_INDICE==13?"vi":CERCA_INDICE==14?"jar":CERCA_INDICE==15?"cc":CERCA_INDICE==16?"jaot":"ELF";
    return (uint32_t)eseguire_app(vociEseguibili[CERCA_INDICE].dati, vociEseguibili[CERCA_INDICE].Dimensione, vociEseguibili[CERCA_INDICE].valoreInoltrato, 0, Nome);
}
static uintptr_t Esegui_File(int modalitàLinux) {
    static unsigned char foto[16384];
    if (attivo || !quantitàDiArgomentiInoltrati) return (uint32_t)-22;
    int handle_di_file = pk_open((const char *)argomentoInoltrato[0], di_sola_lettura_VALORE, 0);
    if (handle_di_file < 0) return (uint32_t)-numero_errore;
    int Dimensione = pk_size(handle_di_file);
    if (Dimensione < 0 || (unsigned)Dimensione > sizeof(foto)) { pk_close(handle_di_file); return (uint32_t)-27; }
    int RICEV_SCAD_CONTA_NUMERI = pk_read(handle_di_file, foto, Dimensione); pk_close(handle_di_file);
    if (RICEV_SCAD_CONTA_NUMERI != Dimensione) return (uint32_t)-5;
    return (uint32_t)eseguire_app(foto, Dimensione, 0, modalitàLinux, "");
}
uintptr_t scheda_USER_File(void) { return Esegui_File(0); }
uintptr_t fileLinuxUtenteSullaScheda(void) { return Esegui_File(1); }
uintptr_t scheda_USER_convalidare(void) {
    for (unsigned indiceOrdinale = 0; indiceOrdinale < sizeof(eseguibiliNonValidi) / sizeof(eseguibiliNonValidi[0]); indiceOrdinale++)
        if (convalidaELFUtente(eseguibiliNonValidi[indiceOrdinale].dati, eseguibiliNonValidi[indiceOrdinale].Dimensione) != USER_eseguibile_errore) return indiceOrdinale + 1;
    return 0;
}

extern __typeof__(eccezione_utente) user_exception __attribute__((alias("eccezione_utente")));
extern __typeof__(scheda_USER_File) board_user_file __attribute__((alias("scheda_USER_File")));
extern __typeof__(scheda_USER_convalidare) board_user_validate __attribute__((alias("scheda_USER_convalidare")));
extern __typeof__(scheda_USER_eseguire) board_user_run __attribute__((alias("scheda_USER_eseguire")));
extern __typeof__(scheda_controllo_utente) board_user_control __attribute__((alias("scheda_controllo_utente")));
extern __typeof__(fileLinuxUtenteSullaScheda) board_user_linux_file __attribute__((alias("fileLinuxUtenteSullaScheda")));
extern __typeof__(byteDegliArgomentiDellaScheda) board_args_byte __attribute__((alias("byteDegliArgomentiDellaScheda")));
extern __typeof__(inizioDegliArgomentiDellaScheda) board_args_begin __attribute__((alias("inizioDegliArgomentiDellaScheda")));
extern __typeof__(convalidaELFUtente) user_validate_elf __attribute__((alias("convalidaELFUtente")));
extern __typeof__(inizializzaSistemaUtente) user_system_init __attribute__((alias("inizializzaSistemaUtente")));
