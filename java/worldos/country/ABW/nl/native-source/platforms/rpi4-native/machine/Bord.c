#include "../naamgeving/koppelnamenVanMachinecode.h"
#include "scherm_info.h"
#include <stdint.h>
#include <stddef.h>
#include "gebruikersruimte.h"
#include "../net_stack/net_stack.h"
typedef uintptr_t machine_Word;
#define machine_register(eersteWaarde) (*(volatile uint32_t *)(uintptr_t)(eersteWaarde))
#define serieelApparaat 0xfe201000u
#define algemeneInEnUitvoer 0xfe200000u
#define postvak_ADRES 0xfe00b880u
static inline void geheugenbarrière(void) { __asm__ volatile("dsb sy" ::: "memory"); }
static uint64_t Klok_AANTAL(void) { uint64_t tijdelijkeGegevens; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(tijdelijkeGegevens)); return tijdelijkeGegevens; }
static uint64_t INTERVAL;
static volatile uint32_t postvak_gegevens[64] __attribute__((aligned(16)));
static unsigned schermGereed;
static uint32_t ARMGeheugenInKiB;

void *vulGeheugenbytes(void *doeladres, int vulwaarde, size_t aantalBytes) {
    for (size_t byteIndex = 0; byteIndex < aantalBytes; ++byteIndex) {
        ((unsigned char *)doeladres)[byteIndex] = (unsigned char)vulwaarde;
    }
    return doeladres;
}
void *kopieerGeheugenbytes(void *doeladres, const void *bronadres, size_t aantalBytes) {
    for (size_t byteIndex = 0; byteIndex < aantalBytes; ++byteIndex) {
        ((unsigned char *)doeladres)[byteIndex] = ((const unsigned char *)bronadres)[byteIndex];
    }
    return doeladres;
}

static int postvak(void) {
    uint32_t aanvraag = (uint32_t)(uintptr_t)postvak_gegevens | 8;
    uint64_t starten = Klok_AANTAL();
    geheugenbarrière();
    while (machine_register(postvak_ADRES + 0x38) & 0x80000000u)
        if (Klok_AANTAL() - starten > INTERVAL) return 0;
    machine_register(postvak_ADRES + 0x20) = aanvraag;
    for (;;) {
        if (!(machine_register(postvak_ADRES + 0x18) & 0x40000000u)) {
            uint32_t reactie = machine_register(postvak_ADRES);
            if (reactie == aanvraag) { geheugenbarrière(); return postvak_gegevens[1] == 0x80000000u; }
        }
        if (Klok_AANTAL() - starten > INTERVAL) return 0;
    }
}

extern int32_t uitvoerVanJavaShell(int32_t, int32_t), invoerVoorJavaShell(void);
extern void Terminal_byte(unsigned);
extern int Terminal_In_behandeling(void);
extern void Terminal_wijzer(unsigned,int,int),terminalsneltoets(unsigned);
extern void Terminal_invoer_MODUS(unsigned);
#include "../extern_WAARDE_28edcfa1/extern_WAARDE_28edcfa1.h"
static int Streams;
static unsigned vorigeUARTWaarde;
machine_Word Bord_Streams(machine_Word isGebruikt) { Streams=isGebruikt!=0; return 0; }
machine_Word Bord_Kanaal(machine_Word Kanaal, machine_Word codepoint) {
    if(Streams && uitvoerVanJavaShell((int32_t)Kanaal,(int32_t)(codepoint&255))) return 0;
    Terminal_byte(codepoint&255);
    extern_uitvoer(codepoint&255);
    if ((codepoint&255)==10 && vorigeUARTWaarde!=13) {
        while (machine_register(serieelApparaat + 0x18) & 0x20) __asm__ volatile("yield");
        machine_register(serieelApparaat)=13;
    }
    vorigeUARTWaarde=codepoint&255;
    while (machine_register(serieelApparaat + 0x18) & 0x20) __asm__ volatile("yield");
    machine_register(serieelApparaat) = (uint32_t)codepoint & 255;
    return 0;
}
machine_Word schrijfBordteken(machine_Word codepoint) { return Bord_Kanaal(1,codepoint); }
machine_Word leesOnbewerktBordteken(void) {
    int extern_teken=extern_invoer();if(extern_teken>=0)return extern_teken;
    if (machine_register(serieelApparaat + 0x18) & 0x10) return (uint32_t)-1;
    uint32_t WAARDE = machine_register(serieelApparaat);
    if (WAARDE & 0xf00) { machine_register(serieelApparaat + 4) = 0; return (uint32_t)-1; }
    return WAARDE & 255;
}
machine_Word leesBordteken(void) {
    inspecteerNetwerk();
    static unsigned binnenPakket,gebruikteCapaciteit; static unsigned char pakket_gegevens[6];
    if(Terminal_In_behandeling())return (uint32_t)-4096;
    if(Streams){int32_t codepoint=invoerVoorJavaShell();if(codepoint!=-3)return (uint32_t)codepoint;}
    for(;;){
        int codepoint=(int32_t)leesOnbewerktBordteken();if(codepoint<0)return (uint32_t)codepoint;
        if(!binnenPakket){if(codepoint!=30)return codepoint;binnenPakket=1;gebruikteCapaciteit=0;continue;}
        pakket_gegevens[gebruikteCapaciteit++]=codepoint;if(gebruikteCapaciteit<6)continue;binnenPakket=0;
        if(pakket_gegevens[0]==1)Terminal_wijzer(pakket_gegevens[1],pakket_gegevens[2]+pakket_gegevens[3]*256,pakket_gegevens[4]+pakket_gegevens[5]*256);
        if(pakket_gegevens[0]==2)terminalsneltoets(pakket_gegevens[1]);
        if(pakket_gegevens[0]==3)Terminal_invoer_MODUS(pakket_gegevens[1]);
        if(Terminal_In_behandeling())return (uint32_t)-4096;
    }
}
machine_Word leesBordmilliseconden(void) { return (uint32_t)(Klok_AANTAL() / (INTERVAL / 1000)); }
machine_Word uitzonderingsniveauVanBord(void) { uint64_t tijdelijkeGegevens; __asm__ volatile("mrs %0, CurrentEL" : "=r"(tijdelijkeGegevens)); return tijdelijkeGegevens >> 2; }
static void schrijfTekstNaarUART(const char *tekenreeks_gegevens) { while (*tekenreeks_gegevens) schrijfBordteken((unsigned char)*tekenreeks_gegevens++); }
static void schrijfHexadecimaalNaarUART(machine_Word item_AANTAL) { const char *hexadecimaleCijfers = "0123456789abcdef"; for (int tekenreeks_gegevens = 60; tekenreeks_gegevens >= 0; tekenreeks_gegevens -= 4) schrijfBordteken(hexadecimaleCijfers[(item_AANTAL >> tekenreeks_gegevens) & 15]); }
machine_Word Bord_Stop(machine_Word Status_WAARDE) {
    schrijfTekstNaarUART("\r\nHALTED "); schrijfHexadecimaalNaarUART(Status_WAARDE); schrijfTekstNaarUART("\r\n");
    for (;;) __asm__ volatile("wfe");
}
void kernelpaniek(const char *oorzaak) __attribute__((noreturn));
void kernelpaniek(const char *oorzaak) { schrijfTekstNaarUART("\r\nPANIC: "); schrijfTekstNaarUART(oorzaak); Bord_Stop(1); __builtin_unreachable(); }
void Bord_uitzondering(machine_Word uitzondering_Status, machine_Word opdracht_functie, machine_Word nietig_ADRES) {
    schrijfTekstNaarUART("\r\nEXCEPTION ESR="); schrijfHexadecimaalNaarUART(uitzondering_Status);
    schrijfTekstNaarUART(" PC="); schrijfHexadecimaalNaarUART(opdracht_functie); schrijfTekstNaarUART(" FAR="); schrijfHexadecimaalNaarUART(nietig_ADRES);
    Bord_Stop(2);
}
int fysiekeBordhardware(void) {
    /* QEMU의 GET_BOARD_SERIAL은 미구현(0). 존재하지 않는 GENET MMIO를 읽지 않는다. */
    postvak_gegevens[0]=32;postvak_gegevens[1]=0;postvak_gegevens[2]=0x10004;postvak_gegevens[3]=8;postvak_gegevens[4]=0;
    postvak_gegevens[5]=postvak_gegevens[6]=postvak_gegevens[7]=0;
    return postvak()&&postvak_gegevens[4]==0x80000008u&&(postvak_gegevens[5]||postvak_gegevens[6]);
}
int Bord_absoluut_adres(unsigned char *ADRES) {
    postvak_gegevens[0]=32;postvak_gegevens[1]=0;postvak_gegevens[2]=0x10003;postvak_gegevens[3]=8;postvak_gegevens[4]=0;
    postvak_gegevens[5]=postvak_gegevens[6]=postvak_gegevens[7]=0;
    if(!postvak()||(postvak_gegevens[4]&0x80000000u)==0||(postvak_gegevens[4]&0xffff)!=6)return 0;
    const unsigned char *gegevens=(const unsigned char*)&postvak_gegevens[5];unsigned SOM_WAARDE=0;
    for(unsigned rangindex=0;rangindex<6;rangindex++){ADRES[rangindex]=gegevens[rangindex];SOM_WAARDE|=gegevens[rangindex];}return SOM_WAARDE&&!(ADRES[0]&1);
}
void initialiseerBord(void) {
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(INTERVAL));
    machine_register(serieelApparaat + 0x30) = 0;
    // GPIO14/15 ALT0: PL011 UART0, Pi4 전용 pull 레지스터.
    machine_register(algemeneInEnUitvoer + 4) = (machine_register(algemeneInEnUitvoer + 4) & ~((7u << 12) | (7u << 15))) | (4u << 12) | (4u << 15);
    machine_register(algemeneInEnUitvoer + 0xe4) &= ~((3u << 28) | (3u << 30));
    // 펌웨어의 UART 시계를 고정한다. fout_WAARDE 시 config.txt의 48MHz를 사용한다.
    postvak_gegevens[0] = 36; postvak_gegevens[1] = 0; postvak_gegevens[2] = 0x38002; postvak_gegevens[3] = 12;
    postvak_gegevens[4] = 0; postvak_gegevens[5] = 2; postvak_gegevens[6] = 48000000; postvak_gegevens[7] = 0; postvak_gegevens[8] = 0;
    int Klok_in_orde = postvak();
    uint32_t snelheid = Klok_in_orde && postvak_gegevens[6] >= 1843200 ? postvak_gegevens[6] : 48000000;
    postvak_gegevens[0]=32; postvak_gegevens[1]=0; postvak_gegevens[2]=0x10005; postvak_gegevens[3]=8; postvak_gegevens[4]=0;
    postvak_gegevens[5]=postvak_gegevens[6]=postvak_gegevens[7]=0;
    if (postvak() && postvak_gegevens[4]==0x80000008u) ARMGeheugenInKiB=postvak_gegevens[6]/1024;
    uint32_t deler64 = (uint32_t)(((uint64_t)snelheid * 4 + 57600) / 115200);
    machine_register(serieelApparaat + 0x44) = 0x7ff;
    machine_register(serieelApparaat + 0x24) = deler64 / 64;
    machine_register(serieelApparaat + 0x28) = deler64 % 64;
    machine_register(serieelApparaat + 0x2c) = (3u << 5) | (1u << 4);
    machine_register(serieelApparaat + 0x38) = 0;
    machine_register(serieelApparaat + 0x30) = 0x301;
    geheugenbarrière();
    schrijfTekstNaarUART("JKOROS AARCH64 BARE METAL\r\n");
    initialiseerGebruikerssysteem();
    Bereid_voor_net();
}
machine_Word Bord_FTP(machine_Word Actie) { return (uint32_t)bestandsoverdracht_controle((int)Actie); }
machine_Word Bord_net_status(machine_Word invoer_WAARDE_962f286b, machine_Word INDEX) { return leesNetwerkstatus(invoer_WAARDE_962f286b, INDEX); }
machine_Word Bord_net_Instellingen(machine_Word Actie, machine_Word ADRES, machine_Word masker_WAARDE, machine_Word gateway_WAARDE) { return (uint32_t)configureren_net(Actie, ADRES, masker_WAARDE, gateway_WAARDE); }
machine_Word Bord_e_mailen_reactie(machine_Word ADRES, machine_Word order_WAARDE) { return (uint32_t)START_reactie_test(ADRES, order_WAARDE); }
machine_Word leesBordantwoord(machine_Word invoer_WAARDE_962f286b) { return (uint32_t)testLezenVanAntwoord(invoer_WAARDE_962f286b); }
machine_Word schakelBordUit(void) {
    bestandsoverdracht_controle(0);
    for (unsigned INDEX=0; INDEX<32; INDEX++) Sluiten_net(INDEX);
    for (unsigned INDEX=0; INDEX<4; INDEX++) Bord_gebruikersbesturingselement(32+INDEX);
    __asm__ volatile("msr daifset, #15; dsb sy" ::: "memory");
    schrijfTekstNaarUART("\r\nPOWER OFF\r\n");
    while (machine_register(serieelApparaat+0x18)&8) __asm__ volatile("yield");
    /* BCM power manager: firmware halt partition, then watchdog reset. */
    machine_register(0xfe100020ul)=0x5a000000u | (machine_register(0xfe100020ul)&~0xfffu) | 0x555;
    machine_register(0xfe100024ul)=0x5a000000u | 10;
    machine_register(0xfe10001cul)=0x5a000000u | (machine_register(0xfe10001cul)&~0x30u) | 0x20;
    geheugenbarrière();
    for (;;) __asm__ volatile("wfe");
}

machine_Word bordbeeldbuffer(void) {
    if (schermGereed) return 1;
    /* QEMU xres/yres 또는 Pi 펌웨어의 HDMI 설정에서 actueel_item 크기를 읽는다. */
    const uint32_t query_WAARDE[] = {8 * 4, 0, 0x40003, 8, 0, 0, 0, 0};
    uint32_t aangevraagdeBreedteWaarde = 640, aangevraagd_hoogte = 480;
    for (size_t rangindex = 0; rangindex < sizeof(query_WAARDE)/4; rangindex++) postvak_gegevens[rangindex] = query_WAARDE[rangindex];
    if (postvak() && postvak_gegevens[4] == 0x80000008u &&
        postvak_gegevens[5] >= 640 && postvak_gegevens[5] <= 1920 &&
        postvak_gegevens[6] >= 480 && postvak_gegevens[6] <= 1080) {
        aangevraagdeBreedteWaarde = postvak_gegevens[5]; aangevraagd_hoogte = postvak_gegevens[6];
    }
    const uint32_t aanvraag[] = {
        35 * 4, 0,
        0x48003, 8, 0, aangevraagdeBreedteWaarde, aangevraagd_hoogte,
        0x48004, 8, 0, aangevraagdeBreedteWaarde, aangevraagd_hoogte,
        0x48005, 4, 0, 32,
        0x48006, 4, 0, 1,
        0x48009, 8, 0, 0, 0,
        0x40001, 8, 0, 4096, 0,
        0x40008, 4, 0, 0,
        0
    };
    for (size_t rangindex = 0; rangindex < sizeof(aanvraag)/4; rangindex++) postvak_gegevens[rangindex] = aanvraag[rangindex];
    // bovenwaarde 메시지의 werkelijk_gegevens 길이를 gebruik_WAARDE: 태그 toevoegen_invoer 시 tijdsduur_WAARDE 불일치를 방지한다.
    postvak_gegevens[0] = sizeof(aanvraag);
    if (!postvak()) return 0;
    const unsigned antwoordenlijst[] = {4, 9, 14, 18, 22, 27, 32};
    const unsigned reactie_tijdsduur[] = {8, 8, 4, 4, 8, 8, 4};
    for (unsigned rangindex = 0; rangindex < sizeof(antwoordenlijst)/sizeof(antwoordenlijst[0]); rangindex++)
        if (postvak_gegevens[antwoordenlijst[rangindex]] != (0x80000000u | reactie_tijdsduur[rangindex])) return 0;
    uint32_t Achtergrond_WAARDE = postvak_gegevens[28] & 0x3fffffffu;
    uint32_t Grootte = postvak_gegevens[29];
    uint32_t ontvangenBreedte = postvak_gegevens[5], OPBRENGST_hoogte = postvak_gegevens[6], OPBRENGST_interlinie = postvak_gegevens[33];
    if (postvak_gegevens[15] != 32 || postvak_gegevens[19] != 1 ||
        ontvangenBreedte < 640 || ontvangenBreedte > 1920 || OPBRENGST_hoogte < 480 || OPBRENGST_hoogte > 1080 ||
        postvak_gegevens[10] < ontvangenBreedte || postvak_gegevens[11] < OPBRENGST_hoogte || postvak_gegevens[23] || postvak_gegevens[24] ||
        !Achtergrond_WAARDE || Achtergrond_WAARDE < 0x1000000 || (Achtergrond_WAARDE & 3) || OPBRENGST_interlinie < ontvangenBreedte * 4 || (OPBRENGST_interlinie & 3) ||
        (uint64_t)OPBRENGST_interlinie * OPBRENGST_hoogte > Grootte || (uint64_t)Achtergrond_WAARDE + Grootte > 0x40000000u)
        return 0;
    Bord_Bereid_voor_tekening((volatile uint32_t *)(uintptr_t)Achtergrond_WAARDE, ontvangenBreedte, OPBRENGST_hoogte, OPBRENGST_interlinie);
    schermGereed = 1;
    return 1;
}

// 단일 코어의 협력식 thread_WAARDE. MMU 격리, 선점, pthread ABI는 아직 없다.
typedef struct { uint64_t opgeslagen[13]; } context;
static context uitvoeringscontexten[3];
static unsigned char stapels[2][65536] __attribute__((aligned(16)));
static int informatie_Hardlopen[3] = {1, 0, 0};
static int actueel_taak;
extern void contextomschakeling(context *, context *);
extern void JavaTaak(int32_t);
machine_Word Bord_RENDEMENT(void) {
    inspecteerNetwerk();
    int Vorige_item = actueel_taak, Volgende_item = (Vorige_item + 1) % 3;
    while (Volgende_item != Vorige_item && !informatie_Hardlopen[Volgende_item]) Volgende_item = (Volgende_item + 1) % 3;
    if (Volgende_item != Vorige_item) {
        for (unsigned rangindex = 0; rangindex < 2; rangindex++)
            if (informatie_Hardlopen[rangindex + 1] && *(uint64_t *)stapels[rangindex] != 0x6b6f726f7373746bull)
                kernelpaniek("task stack guard");
        actueel_taak = Volgende_item;
        contextomschakeling(&uitvoeringscontexten[Vorige_item], &uitvoeringscontexten[Volgende_item]);
    }
    return 0;
}
static void taak_bootstrap(void) {
    JavaTaak(actueel_taak);
    informatie_Hardlopen[actueel_taak] = 0;
    Bord_RENDEMENT();
    kernelpaniek("finished task resumed");
}
machine_Word Bord_taak_maken(machine_Word id_WAARDE) {
    if (id_WAARDE < 1 || id_WAARDE > 2 || informatie_Hardlopen[id_WAARDE]) return (uint32_t)-1;
    vulGeheugenbytes(&uitvoeringscontexten[id_WAARDE], 0, sizeof(context));
    *(uint64_t *)stapels[id_WAARDE - 1] = 0x6b6f726f7373746bull;
    uitvoeringscontexten[id_WAARDE].opgeslagen[11] = (uintptr_t)taak_bootstrap;
    uitvoeringscontexten[id_WAARDE].opgeslagen[12] = (uintptr_t)(stapels[id_WAARDE - 1] + sizeof(stapels[0]));
    informatie_Hardlopen[id_WAARDE] = 1;
    return 0;
}
machine_Word Bord_taak_Status(machine_Word id_WAARDE) { return id_WAARDE < 3 ? informatie_Hardlopen[id_WAARDE] : (uint32_t)-1; }
extern machine_Word AOT_Geheugen_ZOEKEN(machine_Word);
extern uint32_t leesGebruikerstoestand(unsigned, unsigned);
extern unsigned char Stapeltop[];
machine_Word Bord_query_Systeem(machine_Word invoer_WAARDE_962f286b, machine_Word INDEX) {
    if (invoer_WAARDE_962f286b==0) return ARMGeheugenInKiB;
    if (invoer_WAARDE_962f286b==1) return ((uintptr_t)Stapeltop-0x80000+1023)/1024;
    if (invoer_WAARDE_962f286b==2 || invoer_WAARDE_962f286b==3) return AOT_Geheugen_ZOEKEN(invoer_WAARDE_962f286b==3);
    if (invoer_WAARDE_962f286b==4) return schermGereed ? (bordschermbreedte()*Bord_scherm_hoogte()*4+1023)/1024 : 0;
    if (invoer_WAARDE_962f286b==5) return 80*1024; /* Uitvoeren_opdracht ADRES_regio 16 MiB + 네 세션 bewaarWaarde ADRES_regio. */
    if (invoer_WAARDE_962f286b>=20) return leesGebruikerstoestand(invoer_WAARDE_962f286b-20, INDEX);
    return 0;
}
int *pk_errno_location(void) { static int fouten[3]; return &fouten[actueel_taak]; }

extern __typeof__(Bord_FTP) board_ftp __attribute__((alias("Bord_FTP")));
extern __typeof__(Bord_Kanaal) board_channel __attribute__((alias("Bord_Kanaal")));
extern __typeof__(Bord_RENDEMENT) board_yield __attribute__((alias("Bord_RENDEMENT")));
extern __typeof__(Bord_Stop) board_stop __attribute__((alias("Bord_Stop")));
extern __typeof__(Bord_Streams) board_streams __attribute__((alias("Bord_Streams")));
extern __typeof__(Bord_taak_Status) board_task_state __attribute__((alias("Bord_taak_Status")));
extern __typeof__(Bord_taak_maken) board_task_create __attribute__((alias("Bord_taak_maken")));
extern __typeof__(Bord_uitzondering) board_exception __attribute__((alias("Bord_uitzondering")));
extern __typeof__(schrijfBordteken) board_putc __attribute__((alias("schrijfBordteken")));
extern __typeof__(leesBordteken) board_getc __attribute__((alias("leesBordteken")));
extern __typeof__(leesBordmilliseconden) board_millis __attribute__((alias("leesBordmilliseconden")));
extern __typeof__(uitzonderingsniveauVanBord) board_el __attribute__((alias("uitzonderingsniveauVanBord")));
extern __typeof__(leesOnbewerktBordteken) board_raw_getc __attribute__((alias("leesOnbewerktBordteken")));
extern __typeof__(initialiseerBord) board_init __attribute__((alias("initialiseerBord")));
extern __typeof__(bordbeeldbuffer) board_framebuffer __attribute__((alias("bordbeeldbuffer")));
extern __typeof__(kernelpaniek) kernel_panic __attribute__((alias("kernelpaniek")));
extern __typeof__(vulGeheugenbytes) memset __attribute__((alias("vulGeheugenbytes")));
extern __typeof__(kopieerGeheugenbytes) memcpy __attribute__((alias("kopieerGeheugenbytes")));
