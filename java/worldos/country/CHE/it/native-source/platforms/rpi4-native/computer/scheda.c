#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include "schermata_info.h"
#include <stdint.h>
#include <stddef.h>
#include "spazio_utente.h"
#include "../rete_Pila/rete_Pila.h"
typedef uintptr_t computer_Word;
#define computer_registro(primoValore) (*(volatile uint32_t *)(uintptr_t)(primoValore))
#define seriale_cellulare 0xfe201000u
#define ingressoUscitaGenerico 0xfe200000u
#define cassetta_postale_e_mail 0xfe00b880u
static inline void barrieraDiMemoria(void) { __asm__ volatile("dsb sy" ::: "memory"); }
static uint64_t clock_CONTA_NUMERI(void) { uint64_t datiTemporanei; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(datiTemporanei)); return datiTemporanei; }
static uint64_t FREQUENZA;
static volatile uint32_t cassetta_postale_dati[64] __attribute__((aligned(16)));
static unsigned schermoPronto;
static uint32_t memoriaARMInKiB;

void *riempiByteInMemoria(void *destinazione, int valoreDiRiempimento, size_t numeroDiByte) {
    for (size_t indiceDelByte = 0; indiceDelByte < numeroDiByte; ++indiceDelByte) {
        ((unsigned char *)destinazione)[indiceDelByte] = (unsigned char)valoreDiRiempimento;
    }
    return destinazione;
}
void *copiaByteInMemoria(void *destinazione, const void *origine, size_t numeroDiByte) {
    for (size_t indiceDelByte = 0; indiceDelByte < numeroDiByte; ++indiceDelByte) {
        ((unsigned char *)destinazione)[indiceDelByte] = ((const unsigned char *)origine)[indiceDelByte];
    }
    return destinazione;
}

static int cassetta_postale(void) {
    uint32_t richiesta = (uint32_t)(uintptr_t)cassetta_postale_dati | 8;
    uint64_t avvia = clock_CONTA_NUMERI();
    barrieraDiMemoria();
    while (computer_registro(cassetta_postale_e_mail + 0x38) & 0x80000000u)
        if (clock_CONTA_NUMERI() - avvia > FREQUENZA) return 0;
    computer_registro(cassetta_postale_e_mail + 0x20) = richiesta;
    for (;;) {
        if (!(computer_registro(cassetta_postale_e_mail + 0x18) & 0x40000000u)) {
            uint32_t replica = computer_registro(cassetta_postale_e_mail);
            if (replica == richiesta) { barrieraDiMemoria(); return cassetta_postale_dati[1] == 0x80000000u; }
        }
        if (clock_CONTA_NUMERI() - avvia > FREQUENZA) return 0;
    }
}

extern int32_t uscitaDellInterpreteJava(int32_t, int32_t), ingressoDellInterpreteJava(void);
extern void Terminale_byte(unsigned);
extern int Terminale_In_sospeso(void);
extern void Terminale_puntatore(unsigned,int,int),scorciatoiaDelTerminale(unsigned);
extern void Terminale_input_MODA(unsigned);
#include "../remoto_VALORE/remoto_VALORE.h"
static int Flussi;
static unsigned letturaUARTPrecedente;
computer_Word scheda_Flussi(computer_Word inUso) { Flussi=inUso!=0; return 0; }
computer_Word scheda_Canale(computer_Word Canale, computer_Word punto_di_codice) {
    if(Flussi && uscitaDellInterpreteJava((int32_t)Canale,(int32_t)(punto_di_codice&255))) return 0;
    Terminale_byte(punto_di_codice&255);
    remoto_output(punto_di_codice&255);
    if ((punto_di_codice&255)==10 && letturaUARTPrecedente!=13) {
        while (computer_registro(seriale_cellulare + 0x18) & 0x20) __asm__ volatile("yield");
        computer_registro(seriale_cellulare)=13;
    }
    letturaUARTPrecedente=punto_di_codice&255;
    while (computer_registro(seriale_cellulare + 0x18) & 0x20) __asm__ volatile("yield");
    computer_registro(seriale_cellulare) = (uint32_t)punto_di_codice & 255;
    return 0;
}
computer_Word scriviCarattereSullaScheda(computer_Word punto_di_codice) { return scheda_Canale(1,punto_di_codice); }
computer_Word leggiCarattereGrezzoDallaScheda(void) {
    int remoto_carattere=remoto_input();if(remoto_carattere>=0)return remoto_carattere;
    if (computer_registro(seriale_cellulare + 0x18) & 0x10) return (uint32_t)-1;
    uint32_t VALORE = computer_registro(seriale_cellulare);
    if (VALORE & 0xf00) { computer_registro(seriale_cellulare + 4) = 0; return (uint32_t)-1; }
    return VALORE & 255;
}
computer_Word leggiCarattereDallaScheda(void) {
    ispezionaRete();
    static unsigned nelPacchetto,capacitàUtilizzata; static unsigned char pacchetto_dati[6];
    if(Terminale_In_sospeso())return (uint32_t)-4096;
    if(Flussi){int32_t punto_di_codice=ingressoDellInterpreteJava();if(punto_di_codice!=-3)return (uint32_t)punto_di_codice;}
    for(;;){
        int punto_di_codice=(int32_t)leggiCarattereGrezzoDallaScheda();if(punto_di_codice<0)return (uint32_t)punto_di_codice;
        if(!nelPacchetto){if(punto_di_codice!=30)return punto_di_codice;nelPacchetto=1;capacitàUtilizzata=0;continue;}
        pacchetto_dati[capacitàUtilizzata++]=punto_di_codice;if(capacitàUtilizzata<6)continue;nelPacchetto=0;
        if(pacchetto_dati[0]==1)Terminale_puntatore(pacchetto_dati[1],pacchetto_dati[2]+pacchetto_dati[3]*256,pacchetto_dati[4]+pacchetto_dati[5]*256);
        if(pacchetto_dati[0]==2)scorciatoiaDelTerminale(pacchetto_dati[1]);
        if(pacchetto_dati[0]==3)Terminale_input_MODA(pacchetto_dati[1]);
        if(Terminale_In_sospeso())return (uint32_t)-4096;
    }
}
computer_Word millisecondiDellaScheda(void) { return (uint32_t)(clock_CONTA_NUMERI() / (FREQUENZA / 1000)); }
computer_Word livelloDiEccezioneDellaScheda(void) { uint64_t datiTemporanei; __asm__ volatile("mrs %0, CurrentEL" : "=r"(datiTemporanei)); return datiTemporanei >> 2; }
static void scriviTestoSuUART(const char *stringa_dati) { while (*stringa_dati) scriviCarattereSullaScheda((unsigned char)*stringa_dati++); }
static void scriviEsadecimaleSuUART(computer_Word articolo_CONTA_NUMERI) { const char *cifreEsadecimali = "0123456789abcdef"; for (int stringa_dati = 60; stringa_dati >= 0; stringa_dati -= 4) scriviCarattereSullaScheda(cifreEsadecimali[(articolo_CONTA_NUMERI >> stringa_dati) & 15]); }
computer_Word scheda_Stop(computer_Word Stato_VALORE) {
    scriviTestoSuUART("\r\nHALTED "); scriviEsadecimaleSuUART(Stato_VALORE); scriviTestoSuUART("\r\n");
    for (;;) __asm__ volatile("wfe");
}
void erroreFataleDelNucleo(const char *causa) __attribute__((noreturn));
void erroreFataleDelNucleo(const char *causa) { scriviTestoSuUART("\r\nPANIC: "); scriviTestoSuUART(causa); scheda_Stop(1); __builtin_unreachable(); }
void scheda_eccezione(computer_Word eccezione_Stato, computer_Word comando_funzione, computer_Word non_valida_e_mail) {
    scriviTestoSuUART("\r\nEXCEPTION ESR="); scriviEsadecimaleSuUART(eccezione_Stato);
    scriviTestoSuUART(" PC="); scriviEsadecimaleSuUART(comando_funzione); scriviTestoSuUART(" FAR="); scriviEsadecimaleSuUART(non_valida_e_mail);
    scheda_Stop(2);
}
int scheda_fisico_hardware(void) {
    /* QEMU의 GET_BOARD_SERIAL은 미구현(0). 존재하지 않는 GENET MMIO를 읽지 않는다. */
    cassetta_postale_dati[0]=32;cassetta_postale_dati[1]=0;cassetta_postale_dati[2]=0x10004;cassetta_postale_dati[3]=8;cassetta_postale_dati[4]=0;
    cassetta_postale_dati[5]=cassetta_postale_dati[6]=cassetta_postale_dati[7]=0;
    return cassetta_postale()&&cassetta_postale_dati[4]==0x80000008u&&(cassetta_postale_dati[5]||cassetta_postale_dati[6]);
}
int scheda_indirizzo_reale(unsigned char *e_mail) {
    cassetta_postale_dati[0]=32;cassetta_postale_dati[1]=0;cassetta_postale_dati[2]=0x10003;cassetta_postale_dati[3]=8;cassetta_postale_dati[4]=0;
    cassetta_postale_dati[5]=cassetta_postale_dati[6]=cassetta_postale_dati[7]=0;
    if(!cassetta_postale()||(cassetta_postale_dati[4]&0x80000000u)==0||(cassetta_postale_dati[4]&0xffff)!=6)return 0;
    const unsigned char *dati=(const unsigned char*)&cassetta_postale_dati[5];unsigned SUM_VALORE=0;
    for(unsigned indiceOrdinale=0;indiceOrdinale<6;indiceOrdinale++){e_mail[indiceOrdinale]=dati[indiceOrdinale];SUM_VALORE|=dati[indiceOrdinale];}return SUM_VALORE&&!(e_mail[0]&1);
}
void inizializzaScheda(void) {
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(FREQUENZA));
    computer_registro(seriale_cellulare + 0x30) = 0;
    // GPIO14/15 ALT0: PL011 UART0, Pi4 전용 pull 레지스터.
    computer_registro(ingressoUscitaGenerico + 4) = (computer_registro(ingressoUscitaGenerico + 4) & ~((7u << 12) | (7u << 15))) | (4u << 12) | (4u << 15);
    computer_registro(ingressoUscitaGenerico + 0xe4) &= ~((3u << 28) | (3u << 30));
    // 펌웨어의 UART 시계를 고정한다. errore_VALORE 시 config.txt의 48MHz를 사용한다.
    cassetta_postale_dati[0] = 36; cassetta_postale_dati[1] = 0; cassetta_postale_dati[2] = 0x38002; cassetta_postale_dati[3] = 12;
    cassetta_postale_dati[4] = 0; cassetta_postale_dati[5] = 2; cassetta_postale_dati[6] = 48000000; cassetta_postale_dati[7] = 0; cassetta_postale_dati[8] = 0;
    int clock_integro = cassetta_postale();
    uint32_t velocità = clock_integro && cassetta_postale_dati[6] >= 1843200 ? cassetta_postale_dati[6] : 48000000;
    cassetta_postale_dati[0]=32; cassetta_postale_dati[1]=0; cassetta_postale_dati[2]=0x10005; cassetta_postale_dati[3]=8; cassetta_postale_dati[4]=0;
    cassetta_postale_dati[5]=cassetta_postale_dati[6]=cassetta_postale_dati[7]=0;
    if (cassetta_postale() && cassetta_postale_dati[4]==0x80000008u) memoriaARMInKiB=cassetta_postale_dati[6]/1024;
    uint32_t divisoreA64Bit = (uint32_t)(((uint64_t)velocità * 4 + 57600) / 115200);
    computer_registro(seriale_cellulare + 0x44) = 0x7ff;
    computer_registro(seriale_cellulare + 0x24) = divisoreA64Bit / 64;
    computer_registro(seriale_cellulare + 0x28) = divisoreA64Bit % 64;
    computer_registro(seriale_cellulare + 0x2c) = (3u << 5) | (1u << 4);
    computer_registro(seriale_cellulare + 0x38) = 0;
    computer_registro(seriale_cellulare + 0x30) = 0x301;
    barrieraDiMemoria();
    scriviTestoSuUART("JKOROS AARCH64 BARE METAL\r\n");
    inizializzaSistemaUtente();
    Prepara_rete();
}
computer_Word scheda_FTP(computer_Word Azione) { return (uint32_t)trasferimento_di_file_controllo((int)Azione); }
computer_Word scheda_rete_stato(computer_Word voce_VALORE, computer_Word INDICE) { return leggiStatoDellaRete(voce_VALORE, INDICE); }
computer_Word scheda_rete_Impostazioni(computer_Word Azione, computer_Word e_mail, computer_Word maschera_VALORE, computer_Word gateway_VALORE) { return (uint32_t)configurare_rete(Azione, e_mail, maschera_VALORE, gateway_VALORE); }
computer_Word scheda_inviare_risposta(computer_Word e_mail, computer_Word ordine_VALORE) { return (uint32_t)START_risposta_test(e_mail, ordine_VALORE); }
computer_Word leggiRispostaDellaScheda(computer_Word voce_VALORE) { return (uint32_t)leggiRispostaDiProva(voce_VALORE); }
computer_Word spegniScheda(void) {
    trasferimento_di_file_controllo(0);
    for (unsigned INDICE=0; INDICE<32; INDICE++) Chiudi_rete(INDICE);
    for (unsigned INDICE=0; INDICE<4; INDICE++) scheda_controllo_utente(32+INDICE);
    __asm__ volatile("msr daifset, #15; dsb sy" ::: "memory");
    scriviTestoSuUART("\r\nPOWER OFF\r\n");
    while (computer_registro(seriale_cellulare+0x18)&8) __asm__ volatile("yield");
    /* BCM power manager: firmware halt partition, then watchdog reset. */
    computer_registro(0xfe100020ul)=0x5a000000u | (computer_registro(0xfe100020ul)&~0xfffu) | 0x555;
    computer_registro(0xfe100024ul)=0x5a000000u | 10;
    computer_registro(0xfe10001cul)=0x5a000000u | (computer_registro(0xfe10001cul)&~0x30u) | 0x20;
    barrieraDiMemoria();
    for (;;) __asm__ volatile("wfe");
}

computer_Word memoriaVideoDellaScheda(void) {
    if (schermoPronto) return 1;
    /* QEMU xres/yres 또는 Pi 펌웨어의 HDMI 설정에서 Regolari_articolo 크기를 읽는다. */
    const uint32_t query_VALORE[] = {8 * 4, 0, 0x40003, 8, 0, 0, 0, 0};
    uint32_t larghezzaDomandata = 640, richiesto_altezza = 480;
    for (size_t indiceOrdinale = 0; indiceOrdinale < sizeof(query_VALORE)/4; indiceOrdinale++) cassetta_postale_dati[indiceOrdinale] = query_VALORE[indiceOrdinale];
    if (cassetta_postale() && cassetta_postale_dati[4] == 0x80000008u &&
        cassetta_postale_dati[5] >= 640 && cassetta_postale_dati[5] <= 1920 &&
        cassetta_postale_dati[6] >= 480 && cassetta_postale_dati[6] <= 1080) {
        larghezzaDomandata = cassetta_postale_dati[5]; richiesto_altezza = cassetta_postale_dati[6];
    }
    const uint32_t richiesta[] = {
        35 * 4, 0,
        0x48003, 8, 0, larghezzaDomandata, richiesto_altezza,
        0x48004, 8, 0, larghezzaDomandata, richiesto_altezza,
        0x48005, 4, 0, 32,
        0x48006, 4, 0, 1,
        0x48009, 8, 0, 0, 0,
        0x40001, 8, 0, 4096, 0,
        0x40008, 4, 0, 0,
        0
    };
    for (size_t indiceOrdinale = 0; indiceOrdinale < sizeof(richiesta)/4; indiceOrdinale++) cassetta_postale_dati[indiceOrdinale] = richiesta[indiceOrdinale];
    // valoreDellaCima 메시지의 effettivo_dati 길이를 usare_VALORE: 태그 Aggiunta_voce 시 durata_VALORE 불일치를 방지한다.
    cassetta_postale_dati[0] = sizeof(richiesta);
    if (!cassetta_postale()) return 0;
    const unsigned risposteRicevute[] = {4, 9, 14, 18, 22, 27, 32};
    const unsigned risposta_durata[] = {8, 8, 4, 4, 8, 8, 4};
    for (unsigned indiceOrdinale = 0; indiceOrdinale < sizeof(risposteRicevute)/sizeof(risposteRicevute[0]); indiceOrdinale++)
        if (cassetta_postale_dati[risposteRicevute[indiceOrdinale]] != (0x80000000u | risposta_durata[indiceOrdinale])) return 0;
    uint32_t sfondo_VALORE = cassetta_postale_dati[28] & 0x3fffffffu;
    uint32_t Dimensione = cassetta_postale_dati[29];
    uint32_t larghezzaRicevuta = cassetta_postale_dati[5], RICEV_SCAD_altezza = cassetta_postale_dati[6], RICEV_SCAD_interlinea = cassetta_postale_dati[33];
    if (cassetta_postale_dati[15] != 32 || cassetta_postale_dati[19] != 1 ||
        larghezzaRicevuta < 640 || larghezzaRicevuta > 1920 || RICEV_SCAD_altezza < 480 || RICEV_SCAD_altezza > 1080 ||
        cassetta_postale_dati[10] < larghezzaRicevuta || cassetta_postale_dati[11] < RICEV_SCAD_altezza || cassetta_postale_dati[23] || cassetta_postale_dati[24] ||
        !sfondo_VALORE || sfondo_VALORE < 0x1000000 || (sfondo_VALORE & 3) || RICEV_SCAD_interlinea < larghezzaRicevuta * 4 || (RICEV_SCAD_interlinea & 3) ||
        (uint64_t)RICEV_SCAD_interlinea * RICEV_SCAD_altezza > Dimensione || (uint64_t)sfondo_VALORE + Dimensione > 0x40000000u)
        return 0;
    scheda_Prepara_disegno((volatile uint32_t *)(uintptr_t)sfondo_VALORE, larghezzaRicevuta, RICEV_SCAD_altezza, RICEV_SCAD_interlinea);
    schermoPronto = 1;
    return 1;
}

// 단일 코어의 협력식 thread_VALORE. MMU 격리, 선점, pthread ABI는 아직 없다.
typedef struct { uint64_t salvataggioEseguito[13]; } contesto;
static contesto contestiDiEsecuzione[3];
static unsigned char pileDiEsecuzione[2][65536] __attribute__((aligned(16)));
static int reparto_IT_Corsa[3] = {1, 0, 0};
static int Regolari_task;
extern void cambio_di_contesto(contesto *, contesto *);
extern void attivitàJava(int32_t);
computer_Word scheda_REND(void) {
    ispezionaRete();
    int Indietro_articolo = Regolari_task, Avanti_articolo = (Indietro_articolo + 1) % 3;
    while (Avanti_articolo != Indietro_articolo && !reparto_IT_Corsa[Avanti_articolo]) Avanti_articolo = (Avanti_articolo + 1) % 3;
    if (Avanti_articolo != Indietro_articolo) {
        for (unsigned indiceOrdinale = 0; indiceOrdinale < 2; indiceOrdinale++)
            if (reparto_IT_Corsa[indiceOrdinale + 1] && *(uint64_t *)pileDiEsecuzione[indiceOrdinale] != 0x6b6f726f7373746bull)
                erroreFataleDelNucleo("task stack guard");
        Regolari_task = Avanti_articolo;
        cambio_di_contesto(&contestiDiEsecuzione[Indietro_articolo], &contestiDiEsecuzione[Avanti_articolo]);
    }
    return 0;
}
static void task_avvio(void) {
    attivitàJava(Regolari_task);
    reparto_IT_Corsa[Regolari_task] = 0;
    scheda_REND();
    erroreFataleDelNucleo("finished task resumed");
}
computer_Word scheda_task_Crea(computer_Word identificatore_VALORE) {
    if (identificatore_VALORE < 1 || identificatore_VALORE > 2 || reparto_IT_Corsa[identificatore_VALORE]) return (uint32_t)-1;
    riempiByteInMemoria(&contestiDiEsecuzione[identificatore_VALORE], 0, sizeof(contesto));
    *(uint64_t *)pileDiEsecuzione[identificatore_VALORE - 1] = 0x6b6f726f7373746bull;
    contestiDiEsecuzione[identificatore_VALORE].salvataggioEseguito[11] = (uintptr_t)task_avvio;
    contestiDiEsecuzione[identificatore_VALORE].salvataggioEseguito[12] = (uintptr_t)(pileDiEsecuzione[identificatore_VALORE - 1] + sizeof(pileDiEsecuzione[0]));
    reparto_IT_Corsa[identificatore_VALORE] = 1;
    return 0;
}
computer_Word scheda_task_Stato(computer_Word identificatore_VALORE) { return identificatore_VALORE < 3 ? reparto_IT_Corsa[identificatore_VALORE] : (uint32_t)-1; }
extern computer_Word AOT_Memoria_CERCA(computer_Word);
extern uint32_t leggiStatoUtente(unsigned, unsigned);
extern unsigned char CimaDellaPila[];
computer_Word scheda_query_Sistema(computer_Word voce_VALORE, computer_Word INDICE) {
    if (voce_VALORE==0) return memoriaARMInKiB;
    if (voce_VALORE==1) return ((uintptr_t)CimaDellaPila-0x80000+1023)/1024;
    if (voce_VALORE==2 || voce_VALORE==3) return AOT_Memoria_CERCA(voce_VALORE==3);
    if (voce_VALORE==4) return schermoPronto ? (larghezzaDelloSchermoDellaScheda()*scheda_schermata_altezza()*4+1023)/1024 : 0;
    if (voce_VALORE==5) return 80*1024; /* Esegui_comando e_mail_area 16 MiB + 네 세션 conservaValore e_mail_area. */
    if (voce_VALORE>=20) return leggiStatoUtente(voce_VALORE-20, INDICE);
    return 0;
}
int *pk_errno_location(void) { static int elencoDegliErrori[3]; return &elencoDegliErrori[Regolari_task]; }

extern __typeof__(scheda_Canale) board_channel __attribute__((alias("scheda_Canale")));
extern __typeof__(scheda_FTP) board_ftp __attribute__((alias("scheda_FTP")));
extern __typeof__(scheda_Flussi) board_streams __attribute__((alias("scheda_Flussi")));
extern __typeof__(scheda_REND) board_yield __attribute__((alias("scheda_REND")));
extern __typeof__(scheda_Stop) board_stop __attribute__((alias("scheda_Stop")));
extern __typeof__(scheda_eccezione) board_exception __attribute__((alias("scheda_eccezione")));
extern __typeof__(scheda_task_Crea) board_task_create __attribute__((alias("scheda_task_Crea")));
extern __typeof__(scheda_task_Stato) board_task_state __attribute__((alias("scheda_task_Stato")));
extern __typeof__(scriviCarattereSullaScheda) board_putc __attribute__((alias("scriviCarattereSullaScheda")));
extern __typeof__(leggiCarattereDallaScheda) board_getc __attribute__((alias("leggiCarattereDallaScheda")));
extern __typeof__(millisecondiDellaScheda) board_millis __attribute__((alias("millisecondiDellaScheda")));
extern __typeof__(livelloDiEccezioneDellaScheda) board_el __attribute__((alias("livelloDiEccezioneDellaScheda")));
extern __typeof__(leggiCarattereGrezzoDallaScheda) board_raw_getc __attribute__((alias("leggiCarattereGrezzoDallaScheda")));
extern __typeof__(inizializzaScheda) board_init __attribute__((alias("inizializzaScheda")));
extern __typeof__(memoriaVideoDellaScheda) board_framebuffer __attribute__((alias("memoriaVideoDellaScheda")));
extern __typeof__(erroreFataleDelNucleo) kernel_panic __attribute__((alias("erroreFataleDelNucleo")));
extern __typeof__(riempiByteInMemoria) memset __attribute__((alias("riempiByteInMemoria")));
extern __typeof__(copiaByteInMemoria) memcpy __attribute__((alias("copiaByteInMemoria")));
