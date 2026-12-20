#include "../naamgeving/koppelnamenVanMachinecode.h"
#include "scherm_info.h"
// EL0 Uitvoeren_opdracht machine laag_WAARDE. bestand gegevens/정책은 기존 AOT Java 커널에 위임한다.
#include "gebruikersruimte.h"
#include "BestandsABI.h"
#include "NetwerkABI.h"
#include "../net_stack/net_stack.h"
extern int32_t externeJavaNetwerkaansluiting(int32_t), adresVanJavaStroom(int32_t);
#define machine_register(eersteWaarde) (*(volatile uint32_t *)(uintptr_t)(eersteWaarde))
#define IRQ_distributor 0xff841000ul
#define IRQ_CPU_interface 0xff842000ul
#define paginaformaat 4096ul
#define toegang_markering (1ul << 10)
#define nee_Uitvoeren_machtiging (1ul << 53)
#define gebruiker_nee_Uitvoeren (1ul << 54)
#define normaal_Geheugen ((1ul << 2) | (3ul << 8) | toegang_markering)
#define kernel_page (3ul | normaal_Geheugen | nee_Uitvoeren_machtiging | gebruiker_nee_Uitvoeren)
#define gebruiker_lezen_schrijven (3ul | normaal_Geheugen | (1ul << 6) | nee_Uitvoeren_machtiging | gebruiker_nee_Uitvoeren)
#define gebruiker_alleen_lezen (3ul | normaal_Geheugen | (3ul << 6) | nee_Uitvoeren_machtiging | gebruiker_nee_Uitvoeren)
#define leesEnStartGebruikersprogramma (3ul | normaal_Geheugen | (3ul << 6) | nee_Uitvoeren_machtiging)
extern void *memcpy(void *, const void *, size_t);
extern void *memset(void *, int, size_t);
extern uintptr_t schrijfBordteken(uintptr_t), leesBordteken(void), leesBordmilliseconden(void);
extern uintptr_t Bord_pixel(uintptr_t, uintptr_t, uintptr_t);
extern uintptr_t bordbeeldbuffer(void);
extern uintptr_t Bord_Terminal(uintptr_t);
extern int Terminal_In_behandeling(void);
extern int32_t interactieveJavaShell(void);
extern int32_t beginVanJavaPad(int32_t), padbyteVoorJava(int32_t,int32_t);
extern int32_t maakJavaMap(void), verwijderJavaMap(void), soortJavaVermelding(void);
extern int roepSchermAan(int,unsigned,int,int,int,int,int),scherm_sms(int,int,const uint32_t *,unsigned);
extern void initialiseren_scherm(int),drukOpScherm(int,unsigned);
extern int gebruiker_cv(gebruiker_frame *,void *);
extern void bewaarGebruikersFPUToestand(void *);
extern int gebruiker_invoeren(uintptr_t beginpunt, uintptr_t stapelgeheugen, uintptr_t doorgestuurdeWaarde);
extern void gebruiker_Retour(void);
extern void kernelpaniek(const char *) __attribute__((noreturn));
static uint64_t wortel_ADRES[512] __attribute__((aligned(4096)));
static uint64_t midden[4][512] __attribute__((aligned(4096)));
static uint64_t page_Lijst[gebruiker_page_AANTAL] __attribute__((aligned(4096)));
static uint8_t Machtigingen_Lijst[gebruiker_page_AANTAL];
static int Actief, bestandslijst[16], linuxABI;
static unsigned socketeindpunten[24];
extern int32_t maakJavaNetwerksocket(int32_t, int32_t, int32_t), koppelJavaNetwerksocket(int32_t, int32_t, int32_t);
extern int32_t plaatsJavaNetwerkgegevens(int32_t, int32_t), haalJavaNetwerkgegevensOp(int32_t), verzendViaJavaNetwerk(int32_t, int32_t, int32_t, int32_t);
extern int32_t ontvangViaJavaNetwerk(int32_t, int32_t), poortVanJavaNetwerk(int32_t), adresVanJavaNetwerk(int32_t), wederpartijVanJavaNetwerk(int32_t), sluitJavaNetwerksocket(int32_t);
extern int32_t maakJavaStroom(void),koppelJavaStroom(int32_t,int32_t,int32_t),luisterOpJavaStroom(int32_t,int32_t),verbindJavaStroom(int32_t,int32_t,int32_t),aanvaardJavaStroom(int32_t),leesUitJavaStroom(int32_t,int32_t),schrijfNaarJavaStroom(int32_t,int32_t),poortVanJavaStroom(int32_t),wederpartijVanJavaStroom(int32_t),sluitJavaStroom(int32_t);
static int Sluiten_socket_eindpunt(unsigned bestandsingang){return bestandsingang<40?sluitJavaNetwerksocket(bestandsingang):sluitJavaStroom(bestandsingang);}
static uint64_t INTERVAL, deadline_TIJD;
static uintptr_t heap_beëindigen;
// kernel_WAARDE 셸이 준비한 UTF-8 argumenten. EL0에는 kopiëren_WAARDE 호출만 제공한다.
static unsigned aantalDoorgestuurdeArgumenten, lengteVanDoorgestuurdArgument[8];
static unsigned char doorgestuurdArgument[8][256];
typedef struct {
    int onderbroken_Status,interactief,linuxABI,bestandslijst[16]; unsigned socketeindpunten[24],argumentaantal,lengteVanArgument[8];
    unsigned char argument_MATRIX[8][256],Machtigingen_Lijst[gebruiker_page_AANTAL];
    uintptr_t dynamisch_geheugen; gebruiker_frame uitvoerbewerking_frame;
    unsigned char drijvende_komma_Status[528] __attribute__((aligned(16)));
} bewaardProces;
static bewaardProces opgeslagen[4];
static int eigenaar_object,interactief;
static uint32_t gebruikersnummer[4], gebruiker_START_TIJD[4], opgeteldeGebruikerstijd[4], gebruiker_uitvoerbewerking_TIJD[4], Volgende_gebruikersnummer=10;
static unsigned char gebruiker_opdracht_naam[4][288];
uint32_t leesGebruikerstoestand(unsigned invoer_WAARDE_962f286b, unsigned INDEX) {
    unsigned plaatsingsindex=INDEX&3;
    int Status_WAARDE=(Actief && eigenaar_object==(int)plaatsingsindex) ? 1 : opgeslagen[plaatsingsindex].onderbroken_Status ? 2 : 0;
    if (invoer_WAARDE_962f286b==0) return Status_WAARDE;
    if (!Status_WAARDE) return 0;
    if (invoer_WAARDE_962f286b==1) return gebruikersnummer[plaatsingsindex];
    if (invoer_WAARDE_962f286b==2) {
        unsigned char *paginalijst=Status_WAARDE==1?Machtigingen_Lijst:opgeslagen[plaatsingsindex].Machtigingen_Lijst;
        unsigned page_AANTAL=0; for (unsigned rangindex=0; rangindex<gebruiker_page_AANTAL; rangindex++) if(paginalijst[rangindex]) page_AANTAL++;
        return page_AANTAL*4;
    }
    if (invoer_WAARDE_962f286b==3) return (uint32_t)leesBordmilliseconden()-gebruiker_START_TIJD[plaatsingsindex];
    if (invoer_WAARDE_962f286b==4) return opgeteldeGebruikerstijd[plaatsingsindex]+(Status_WAARDE==1?(uint32_t)leesBordmilliseconden()-gebruiker_uitvoerbewerking_TIJD[plaatsingsindex]:0);
    if (invoer_WAARDE_962f286b==5) return INDEX/4<sizeof(gebruiker_opdracht_naam[0])?gebruiker_opdracht_naam[plaatsingsindex][INDEX/4]:0;
    return 0;
}
uintptr_t beginVanBordargumenten(uintptr_t invoer_AANTAL_8f7753a1) {
    if (Actief || invoer_AANTAL_8f7753a1 > 8) return (uint32_t)-22;
    aantalDoorgestuurdeArgumenten = invoer_AANTAL_8f7753a1;
    memset(lengteVanDoorgestuurdArgument, 0, sizeof(lengteVanDoorgestuurdArgument));
    memset(doorgestuurdArgument, 0, sizeof(doorgestuurdArgument));
    return 0;
}
uintptr_t argumentbyteVanBord(uintptr_t ZOEKEN_INDEX, uintptr_t actueel_functie, uintptr_t byte_gegevens) {
    if (Actief || ZOEKEN_INDEX >= aantalDoorgestuurdeArgumenten || actueel_functie >= 255 || actueel_functie != lengteVanDoorgestuurdArgument[ZOEKEN_INDEX] || !byte_gegevens || byte_gegevens > 255)
        return (uint32_t)-22;
    doorgestuurdArgument[ZOEKEN_INDEX][actueel_functie] = byte_gegevens;
    lengteVanDoorgestuurdArgument[ZOEKEN_INDEX] = actueel_functie + 1;
    return 0;
}
static void synchroniseerTabellen(void) {
    __asm__ volatile("dsb sy; tlbi vmalle1; dsb sy; isb" ::: "memory");
}
static uint64_t Klok_WAARDE(void) { uint64_t tijdelijkeGegevens; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(tijdelijkeGegevens)); return tijdelijkeGegevens; }
static void Stop_TIMEOUT(void) {
    __asm__ volatile("msr cntp_ctl_el0, xzr; isb; dsb sy" ::: "memory");
    machine_register(IRQ_distributor + 0x280) = 1u << 30;
    __asm__ volatile("dsb sy" ::: "memory");
}
static void START_TIMEOUT(void) {
    uint64_t Spatiëring = INTERVAL * 2, inschakelen = 1;
    deadline_TIJD = Klok_WAARDE() + Spatiëring;
    __asm__ volatile("msr cntp_tval_el0, %0; msr cntp_ctl_el0, %1; isb" :: "r"(Spatiëring), "r"(inschakelen) : "memory");
}
void initialiseerGebruikerssysteem(void) {
    for (unsigned gegevensblok = 0; gegevensblok < 4; gegevensblok++) {
        wortel_ADRES[gegevensblok] = (uintptr_t)midden[gegevensblok] | 3;
        for (unsigned rangindex = 0; rangindex < 512; rangindex++) {
            uintptr_t ADRES = ((uintptr_t)gegevensblok << 30) | ((uintptr_t)rangindex << 21);
            midden[gegevensblok][rangindex] = ADRES | 1 | toegang_markering | gebruiker_nee_Uitvoeren;
            if (ADRES >= 0xfc000000ul) midden[gegevensblok][rangindex] |= nee_Uitvoeren_machtiging; // Device-nGnRnE
            else midden[gegevensblok][rangindex] |= normaal_Geheugen; // Normal, non-cacheable
        }
    }
    for (unsigned SECONDE_WAARDE = 0; SECONDE_WAARDE < gebruiker_page_AANTAL / 512; SECONDE_WAARDE++)
        midden[0][(gebruiker_BASIS >> 21) + SECONDE_WAARDE] = (uintptr_t)(page_Lijst + SECONDE_WAARDE * 512) | 3;
    for (unsigned rangindex = 0; rangindex < gebruiker_page_AANTAL; rangindex++) page_Lijst[rangindex] = (gebruiker_BASIS + rangindex * paginaformaat) | kernel_page;
    uint64_t Geheugen_kenmerk_register = 0x4400, ADRES_Vertaling_controle = 32 | (3ul << 12) | (1ul << 23), systeembesturingsregister;
    __asm__ volatile("dsb sy; msr mair_el1, %0; msr tcr_el1, %1; msr ttbr0_el1, %2; msr ttbr1_el1, xzr; isb"
        :: "r"(Geheugen_kenmerk_register), "r"(ADRES_Vertaling_controle), "r"((uintptr_t)wortel_ADRES) : "memory");
    synchroniseerTabellen();
    __asm__ volatile("mrs %0, sctlr_el1" : "=r"(systeembesturingsregister));
    systeembesturingsregister = (systeembesturingsregister & ~((1ul << 2) | (1ul << 12))) | 1;
    __asm__ volatile("msr sctlr_el1, %0; isb" :: "r"(systeembesturingsregister) : "memory");
    uint64_t drijvende_komma_Status = 3ul << 20;
    __asm__ volatile("msr cpacr_el1, %0; isb" :: "r"(drijvende_komma_Status) : "memory");
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(INTERVAL));
    Stop_TIMEOUT();
    // Pi4 GIC-400, non-secure physical timer PPI 30. IRQ는 EL0 beginpunt_WAARDE 때만 Toestaan_WAARDE.
    machine_register(IRQ_distributor) = 0;
    machine_register(IRQ_distributor + 0x180) = 0xffffffff;
    machine_register(IRQ_distributor + 0x80) = 0xffffffff;
    machine_register(IRQ_distributor + 0x280) = 1u << 30;
    machine_register(IRQ_distributor + 0x41c) = 0x80808080;
    machine_register(IRQ_distributor + 0x100) = 1u << 30;
    machine_register(IRQ_CPU_interface + 4) = 0xff;
    machine_register(IRQ_CPU_interface + 8) = 0;
    // Security 확장이 없는 GICv2는 Secure 뷰로 보인다. Group1 enable과
    // AckCtl을 함께 설정해야 IRQ 30을 IAR에서 informatie_normaal 확인할 nummer 있다.
    int Beveiliging = (machine_register(IRQ_distributor + 4) & (1u << 10)) != 0;
    machine_register(IRQ_distributor) = Beveiliging ? 1 : 3;
    machine_register(IRQ_CPU_interface) = Beveiliging ? 1 : 7;
    __asm__ volatile("dsb sy; isb" ::: "memory");
}

typedef struct {
    unsigned char identificatie[16]; uint16_t TYPE_gebied, machine_TYPE; uint32_t versienummer;
    uint64_t beginpunt, app_header_VERSCHUIVING, sectiekop_VERSCHUIVING; uint32_t configuratie_BITS;
    uint16_t uitvoerbaar_header_formaat_wijzigen, app_header_invoer_formaat_wijzigen, app_header_AANTAL, sectiekop_invoer_formaat_wijzigen, sectiekop_AANTAL, sectie_naam_tabel_INDEX;
} ELFBestandskop;
typedef struct { uint32_t TYPE_gebied, configuratie_BITS; uint64_t VERSCHUIVING_WAARDE, ADRES, fysiekAdres, grootteVanBestandssegment, grootteVanGeheugensegment, uitlijnen_grens; } ELFProgramma;
_Static_assert(sizeof(ELFBestandskop) == 64 && sizeof(ELFProgramma) == 56, "ELF layout");
_Static_assert(sizeof(gebruiker_frame) == 272, "exception assembly layout");
static int opgenomen(uint64_t VERSCHUIVING_WAARDE, uint64_t Grootte, uint64_t beëindigen_VERSCHUIVING) {
    return VERSCHUIVING_WAARDE <= beëindigen_VERSCHUIVING && Grootte <= beëindigen_VERSCHUIVING - VERSCHUIVING_WAARDE;
}
static int controleerHulpinformatie(const unsigned char *gegevens_functie, size_t Grootte) {
    size_t actueel_functie = 0;
    while (opgenomen(actueel_functie, 12, Grootte)) {
        uint32_t lexicaleEenheden[3]; memcpy(lexicaleEenheden, gegevens_functie + actueel_functie, 12); actueel_functie += 12;
        uint64_t grootteVanELFNotitienaam = ((uint64_t)lexicaleEenheden[0] + 3) & ~3ul;
        uint64_t lengteVanELFNotitiebeschrijving = ((uint64_t)lexicaleEenheden[1] + 3) & ~3ul;
        if (!opgenomen(actueel_functie, grootteVanELFNotitienaam, Grootte) || !opgenomen(actueel_functie + grootteVanELFNotitienaam, lengteVanELFNotitiebeschrijving, Grootte)) return 0;
        const unsigned char Naam[] = {'J','K','O','R','O','S',0};
        int isGelijk = lexicaleEenheden[0] == sizeof(Naam) && lexicaleEenheden[1] == 4 && lexicaleEenheden[2] == 1;
        if (isGelijk) for (unsigned rangindex = 0; rangindex < sizeof(Naam); rangindex++) if (gegevens_functie[actueel_functie + rangindex] != Naam[rangindex]) isGelijk = 0;
        uint32_t versienummer = 0;
        if (isGelijk) memcpy(&versienummer, gegevens_functie + actueel_functie + grootteVanELFNotitienaam, 4);
        if (isGelijk && versienummer == 1) return 1;
        actueel_functie += grootteVanELFNotitienaam + lengteVanELFNotitiebeschrijving;
    }
    return 0;
}
static int valideerELF(const unsigned char *gegevens, size_t Grootte, int linuxModus) {
    if (Grootte < sizeof(ELFBestandskop)) return gebruiker_uitvoerbaar_fout;
    ELFBestandskop uitvoerbaar_header; memcpy(&uitvoerbaar_header, gegevens, sizeof(uitvoerbaar_header));
    if (uitvoerbaar_header.identificatie[0] != 127 || uitvoerbaar_header.identificatie[1] != 'E' || uitvoerbaar_header.identificatie[2] != 'L' || uitvoerbaar_header.identificatie[3] != 'F' ||
        uitvoerbaar_header.identificatie[4] != 2 || uitvoerbaar_header.identificatie[5] != 1 || uitvoerbaar_header.identificatie[6] != 1 || (uitvoerbaar_header.identificatie[7] != 0 && (!linuxModus || uitvoerbaar_header.identificatie[7] != 3)) ||
        uitvoerbaar_header.TYPE_gebied != 2 || uitvoerbaar_header.machine_TYPE != 183 || uitvoerbaar_header.versienummer != 1 || uitvoerbaar_header.configuratie_BITS || uitvoerbaar_header.uitvoerbaar_header_formaat_wijzigen != sizeof(uitvoerbaar_header) ||
        uitvoerbaar_header.app_header_invoer_formaat_wijzigen != sizeof(ELFProgramma) || !uitvoerbaar_header.app_header_AANTAL || uitvoerbaar_header.app_header_AANTAL > 16 ||
        uitvoerbaar_header.app_header_VERSCHUIVING < sizeof(uitvoerbaar_header) || !opgenomen(uitvoerbaar_header.app_header_VERSCHUIVING, (uint64_t)uitvoerbaar_header.app_header_AANTAL * sizeof(ELFProgramma), Grootte)) return gebruiker_uitvoerbaar_fout;
    uint8_t gebruikteCapaciteit[(gebruiker_kopie_beëindigen - gebruiker_BASIS) / paginaformaat] = {0};
    int geldig_beginpunt = 0, ABIInOrde = 0, laadbewerkingen = 0;
    for (unsigned rangindex = 0; rangindex < uitvoerbaar_header.app_header_AANTAL; rangindex++) {
        ELFProgramma gegevens_functie; memcpy(&gegevens_functie, gegevens + uitvoerbaar_header.app_header_VERSCHUIVING + rangindex * sizeof(gegevens_functie), sizeof(gegevens_functie));
        if (gegevens_functie.TYPE_gebied == 4) {
            if (!opgenomen(gegevens_functie.VERSCHUIVING_WAARDE, gegevens_functie.grootteVanBestandssegment, Grootte)) return gebruiker_uitvoerbaar_fout;
            if (controleerHulpinformatie(gegevens + gegevens_functie.VERSCHUIVING_WAARDE, gegevens_functie.grootteVanBestandssegment)) ABIInOrde = 1;
            continue;
        }
        if (gegevens_functie.TYPE_gebied == 0 || gegevens_functie.TYPE_gebied == 6 || (gegevens_functie.TYPE_gebied == 0x6474e551 && !(gegevens_functie.configuratie_BITS & 1))) continue;
        if (gegevens_functie.TYPE_gebied != 1) return gebruiker_uitvoerbaar_fout; // PT_INTERP, DYNAMIC, TLS wordtNietOndersteund
        if (!gegevens_functie.grootteVanGeheugensegment) continue;
        if (gegevens_functie.configuratie_BITS & ~7u || !(gegevens_functie.configuratie_BITS & 4) || (gegevens_functie.configuratie_BITS & 3) == 3 || gegevens_functie.grootteVanBestandssegment > gegevens_functie.grootteVanGeheugensegment ||
            (gegevens_functie.grootteVanBestandssegment && !opgenomen(gegevens_functie.VERSCHUIVING_WAARDE, gegevens_functie.grootteVanBestandssegment, Grootte)) || gegevens_functie.ADRES < gebruiker_BASIS ||
            !opgenomen(gegevens_functie.ADRES, gegevens_functie.grootteVanGeheugensegment, gebruiker_kopie_beëindigen) ||
            (!linuxModus && ((gegevens_functie.ADRES & (paginaformaat - 1)) || (gegevens_functie.VERSCHUIVING_WAARDE & (paginaformaat - 1)) || gegevens_functie.uitlijnen_grens != paginaformaat)) ||
            (linuxModus && (((gegevens_functie.ADRES ^ gegevens_functie.VERSCHUIVING_WAARDE) & (paginaformaat - 1)) || !gegevens_functie.uitlijnen_grens ||
                (gegevens_functie.uitlijnen_grens & (gegevens_functie.uitlijnen_grens - 1)) || gegevens_functie.uitlijnen_grens > 0x200000 || ((gegevens_functie.ADRES ^ gegevens_functie.VERSCHUIVING_WAARDE) & (gegevens_functie.uitlijnen_grens - 1))))) return gebruiker_uitvoerbaar_fout;
        unsigned eersteVermelding = (gegevens_functie.ADRES - gebruiker_BASIS) / paginaformaat;
        unsigned invoer_AANTAL_8f7753a1 = ((gegevens_functie.ADRES & (paginaformaat - 1)) + gegevens_functie.grootteVanGeheugensegment + paginaformaat - 1) / paginaformaat;
        for (unsigned page_WAARDE = eersteVermelding; page_WAARDE < eersteVermelding + invoer_AANTAL_8f7753a1; page_WAARDE++) {
            if (gebruikteCapaciteit[page_WAARDE]) return gebruiker_uitvoerbaar_fout;
            gebruikteCapaciteit[page_WAARDE] = 1;
        }
        if ((gegevens_functie.configuratie_BITS & 1) && uitvoerbaar_header.beginpunt >= gegevens_functie.ADRES && uitvoerbaar_header.beginpunt < gegevens_functie.ADRES + gegevens_functie.grootteVanBestandssegment && !(uitvoerbaar_header.beginpunt & 3)) geldig_beginpunt = 1;
        laadbewerkingen++;
    }
    return geldig_beginpunt && (linuxModus ? !ABIInOrde : ABIInOrde) && laadbewerkingen ? 0 : gebruiker_uitvoerbaar_fout;
}
int valideerGebruikersELF(const unsigned char *gegevens, size_t Grootte) { return valideerELF(gegevens, Grootte, 0); }
static void pagina_indeling(uintptr_t ADRES, uint64_t configuratie_BITS, unsigned machtigingen) {
    unsigned ZOEKEN_INDEX = (ADRES - gebruiker_BASIS) / paginaformaat;
    page_Lijst[ZOEKEN_INDEX] = ADRES | configuratie_BITS;
    Machtigingen_Lijst[ZOEKEN_INDEX] = machtigingen;
}
static int gebruiker_bereik(uintptr_t ADRES, size_t invoer_AANTAL_8f7753a1, int bezigMetSchrijven) {
    if (ADRES < gebruiker_BASIS || !opgenomen(ADRES, invoer_AANTAL_8f7753a1, gebruiker_beëindigen)) return 0;
    if (!invoer_AANTAL_8f7753a1) return 1;
    unsigned eersteVermelding = (ADRES - gebruiker_BASIS) / paginaformaat, laatsteElement = (ADRES + invoer_AANTAL_8f7753a1 - 1 - gebruiker_BASIS) / paginaformaat;
    for (unsigned rangindex = eersteVermelding; rangindex <= laatsteElement; rangindex++) if (!(Machtigingen_Lijst[rangindex] & (bezigMetSchrijven ? 2 : 1))) return 0;
    return 1;
}
static int kopiëren_pad(uintptr_t ADRES, char *pad) {
    for (unsigned rangindex = 0; rangindex < 65; rangindex++) {
        if (!gebruiker_bereik(ADRES, 1, 0)) return -14;
        pad[rangindex] = *(const char *)ADRES++;
        if (!pad[rangindex]) return 0;
    }
    return -36;
}
static intptr_t kernel_HR(intptr_t resultaat) { return resultaat < 0 ? -foutnummer : resultaat; }
static int gekoppeldeBestandsdescriptor(uint64_t bestandsingang) { return bestandsingang >= 3 && bestandsingang < 19 ? bestandslijst[bestandsingang - 3] : -1; }
static int socket_eindpunt_eigenaar(uint64_t bestandsingang) { return bestandsingang >= 32 && bestandsingang < 56 && socketeindpunten[bestandsingang - 32]; }
static int ADRES_invoer(uintptr_t aanwijzingswaarde, size_t tijdsduur_WAARDE, struct pk_sockaddr_in *ADRES) {
    if (tijdsduur_WAARDE != sizeof(*ADRES)) return -22;
    if (!gebruiker_bereik(aanwijzingswaarde, tijdsduur_WAARDE, 0)) return -14;
    memcpy(ADRES, (const void *)aanwijzingswaarde, sizeof(*ADRES));
    return ADRES->sin_family == AF_INET ? 0 : -97;
}
static int ADRES_uitvoer_cheque(uintptr_t aanwijzingswaarde, uintptr_t tijdsduur_wijzer, pk_socklen_t *buffer_capaciteit) {
    if (!gebruiker_bereik(tijdsduur_wijzer, sizeof(*buffer_capaciteit), 1)) return -14;
    memcpy(buffer_capaciteit, (const void *)tijdsduur_wijzer, sizeof(*buffer_capaciteit));
    if (*buffer_capaciteit > sizeof(struct pk_sockaddr_in)) *buffer_capaciteit = sizeof(struct pk_sockaddr_in);
    if (*buffer_capaciteit && !gebruiker_bereik(aanwijzingswaarde, *buffer_capaciteit, 1)) return -14;
    return 0;
}
static void ADRES_uitvoer(uintptr_t aanwijzingswaarde, uintptr_t tijdsduur_wijzer, pk_socklen_t buffer_capaciteit, int ADRES, int poortnummer) {
    struct pk_sockaddr_in WAARDE; memset(&WAARDE, 0, sizeof(WAARDE));
    WAARDE.sin_family = AF_INET; WAARDE.sin_port = pk_htons(poortnummer); WAARDE.sin_addr.s_addr = pk_htonl(ADRES);
    if (buffer_capaciteit) memcpy((void *)aanwijzingswaarde, &WAARDE, buffer_capaciteit);
    pk_socklen_t tijdsduur_WAARDE = sizeof(WAARDE); memcpy((void *)tijdsduur_wijzer, &tijdsduur_WAARDE, sizeof(tijdsduur_WAARDE));
}
extern uintptr_t Bord_Kanaal(uintptr_t, uintptr_t);
static intptr_t systeemeigen_Systeem_Bellen(gebruiker_frame *Bestand_invoer) {
    uintptr_t eersteWaarde = Bestand_invoer->register_gegevens[0], SECONDE_WAARDE = Bestand_invoer->register_gegevens[1], codepoint = Bestand_invoer->register_gegevens[2];
    char pad[65];
    int bestandsingang, resultaat;
    switch (Bestand_invoer->register_gegevens[8]) {
    case 0: return 1; // Eigen ABI 버전
    case 1: // write: wijzer 전체를 검사한 BACK_WAARDE tekstuitvoer/bestand wijzigen_WAARDE
        if (codepoint > 65536) return -22;
        if (!gebruiker_bereik(SECONDE_WAARDE, codepoint, 0)) return -14;
        if (eersteWaarde == 1 || eersteWaarde == 2) {
            uint64_t START_uitvoer=Klok_WAARDE();
            for (size_t rangindex = 0; rangindex < codepoint; rangindex++) Bord_Kanaal(eersteWaarde, ((const unsigned char *)SECONDE_WAARDE)[rangindex]);
            /* 큰 tty를 그린 kernel_WAARDE 시간만 돌려준다. EL0 berekening 기한은 늘리지 않는다. */
            if(interactief){
                deadline_TIJD+=Klok_WAARDE()-START_uitvoer;
                __asm__ volatile("msr cntp_cval_el0, %0; isb" :: "r"(deadline_TIJD) : "memory");
            }
            return codepoint;
        }
        if(eersteWaarde>=40&&socket_eindpunt_eigenaar(eersteWaarde)){
            size_t item_AANTAL=codepoint>512?512:codepoint;for(size_t rangindex=0;rangindex<item_AANTAL;rangindex++)plaatsJavaNetwerkgegevens(rangindex,((const unsigned char *)SECONDE_WAARDE)[rangindex]);return schrijfNaarJavaStroom(eersteWaarde,item_AANTAL);
        }
        bestandsingang = gekoppeldeBestandsdescriptor(eersteWaarde); if (bestandsingang < 0) return -9;
        return kernel_HR(pk_write(bestandsingang, (const void *)SECONDE_WAARDE, codepoint));
    case 2:
        if (codepoint > 65536) return -22;
        if (!gebruiker_bereik(SECONDE_WAARDE, codepoint, 1)) return -14;
        if (eersteWaarde == 0) {
            size_t item_AANTAL = 0;
            while (item_AANTAL < codepoint) {
                int teken_WAARDE = (int32_t)leesBordteken(); if (teken_WAARDE == -2) return item_AANTAL; if (teken_WAARDE < 0) break;
                ((unsigned char *)SECONDE_WAARDE)[item_AANTAL++] = teken_WAARDE;
            }
            return item_AANTAL ? (intptr_t)item_AANTAL : (codepoint ? -11 : 0);
        }
        if(eersteWaarde>=40&&socket_eindpunt_eigenaar(eersteWaarde)){
            resultaat=leesUitJavaStroom(eersteWaarde,codepoint>512?512:codepoint);if(resultaat>0)for(int rangindex=0;rangindex<resultaat;rangindex++)((unsigned char *)SECONDE_WAARDE)[rangindex]=haalJavaNetwerkgegevensOp(rangindex);return resultaat;
        }
        bestandsingang = gekoppeldeBestandsdescriptor(eersteWaarde); if (bestandsingang < 0) return -9;
        return kernel_HR(pk_read(bestandsingang, (void *)SECONDE_WAARDE, codepoint));
    case 3:
        resultaat = kopiëren_pad(eersteWaarde, pad); if (resultaat) return resultaat;
        if (SECONDE_WAARDE > 0x7ff) return -22;
        for (unsigned rangindex = 0; rangindex < 16; rangindex++) if (bestandslijst[rangindex] < 0) {
            bestandsingang = pk_open(pad, (int)SECONDE_WAARDE, 0600);
            if (bestandsingang < 0) return -foutnummer;
            bestandslijst[rangindex] = bestandsingang; return rangindex + 3;
        }
        return -24;
    case 4:
        if (socket_eindpunt_eigenaar(eersteWaarde)) { resultaat = Sluiten_socket_eindpunt(eersteWaarde); if (!resultaat) socketeindpunten[eersteWaarde - 32] = 0; return resultaat; }
        bestandsingang = gekoppeldeBestandsdescriptor(eersteWaarde); if (bestandsingang < 0) return -9;
        resultaat = pk_close(bestandsingang); if (!resultaat) bestandslijst[eersteWaarde - 3] = -1;
        return kernel_HR(resultaat);
    case 5:
        bestandsingang = gekoppeldeBestandsdescriptor(eersteWaarde); if (bestandsingang < 0) return -9;
        if (codepoint > 2) return -22;
        return kernel_HR(pk_lseek(bestandsingang, (int64_t)SECONDE_WAARDE, codepoint));
    case 7: return leesBordmilliseconden();
    case 8: { // brk: 별도 gebruikersruimte RW/NX heap_WAARDE, 새로 노출되는 페이지는 0으로 initialiseren
        if (!eersteWaarde) return heap_beëindigen;
        if (eersteWaarde < gebruiker_kopie_beëindigen || eersteWaarde > gebruiker_heap_beëindigen) return -12;
        uintptr_t oudePaginas = (heap_beëindigen + paginaformaat - 1) & ~(paginaformaat - 1);
        uintptr_t nieuwePaginas = (eersteWaarde + paginaformaat - 1) & ~(paginaformaat - 1);
        if (nieuwePaginas > oudePaginas) {
            for (uintptr_t gegevens_functie = oudePaginas; gegevens_functie < nieuwePaginas; gegevens_functie += paginaformaat) pagina_indeling(gegevens_functie, kernel_page, 0);
            synchroniseerTabellen();
            memset((void *)oudePaginas, 0, nieuwePaginas - oudePaginas);
            for (uintptr_t gegevens_functie = oudePaginas; gegevens_functie < nieuwePaginas; gegevens_functie += paginaformaat) pagina_indeling(gegevens_functie, gebruiker_lezen_schrijven, 3);
        } else {
            for (uintptr_t gegevens_functie = nieuwePaginas; gegevens_functie < oudePaginas; gegevens_functie += paginaformaat) {
                page_Lijst[(gegevens_functie - gebruiker_BASIS) / paginaformaat] = 0; Machtigingen_Lijst[(gegevens_functie - gebruiker_BASIS) / paginaformaat] = 0;
            }
        }
        heap_beëindigen = eersteWaarde; synchroniseerTabellen(); return eersteWaarde;
    }
    case 9:
        bestandsingang = gekoppeldeBestandsdescriptor(eersteWaarde); return bestandsingang < 0 ? -9 : kernel_HR(pk_size(bestandsingang));
    case 10:
        bestandsingang = gekoppeldeBestandsdescriptor(eersteWaarde); return bestandsingang < 0 ? -9 : kernel_HR(pk_ftruncate(bestandsingang, (int64_t)SECONDE_WAARDE));
    case 11:
        resultaat = kopiëren_pad(eersteWaarde, pad); return resultaat ? resultaat : kernel_HR(pk_unlink(pad));
    case 12:
        bestandsingang = gekoppeldeBestandsdescriptor(eersteWaarde); return bestandsingang < 0 ? -9 : kernel_HR(pk_fsync(bestandsingang));
    case 13: { // 그래픽 기초 API: gebruikersruimte 포인터로 MMIO/framebuffer를 직접 노출하지 않음
        uintptr_t aangevraagdeBreedte = Bestand_invoer->register_gegevens[3], aangevraagd_hoogte_WAARDE = Bestand_invoer->register_gegevens[4];
        if (!bordbeeldbuffer()) return -19;
        uintptr_t schermbereik = bordschermbreedte(), scherm_tijdsduur = Bord_scherm_hoogte();
        if (eersteWaarde > schermbereik || SECONDE_WAARDE > scherm_tijdsduur || aangevraagdeBreedte > schermbereik - eersteWaarde || aangevraagd_hoogte_WAARDE > scherm_tijdsduur - SECONDE_WAARDE) return -22;
        for (uintptr_t Y_coördinaat = SECONDE_WAARDE; Y_coördinaat < SECONDE_WAARDE + aangevraagd_hoogte_WAARDE; Y_coördinaat++) for (uintptr_t x_coördinaat = eersteWaarde; x_coördinaat < eersteWaarde + aangevraagdeBreedte; x_coördinaat++) Bord_pixel(x_coördinaat, Y_coördinaat, codepoint);
        return 0;
    }
    case 14: return (int32_t)leesBordteken();
    case 15: // args(-1,0,0)=item_AANTAL; args(index,buffer,capacity)=UTF-8 tijdsduur_WAARDE
        if (eersteWaarde == UINTPTR_MAX) return aantalDoorgestuurdeArgumenten;
        if (eersteWaarde >= aantalDoorgestuurdeArgumenten) return -22;
        if (codepoint <= lengteVanDoorgestuurdArgument[eersteWaarde]) return -36;
        if (!gebruiker_bereik(SECONDE_WAARDE, lengteVanDoorgestuurdArgument[eersteWaarde] + 1, 1)) return -14;
        memcpy((void *)SECONDE_WAARDE, doorgestuurdArgument[eersteWaarde], lengteVanDoorgestuurdArgument[eersteWaarde] + 1);
        return lengteVanDoorgestuurdArgument[eersteWaarde];
    case 16: // Interactive tty: cooperative wait renews the 2-second CPU deadline.
        if(eersteWaarde==0){if(!interactieveJavaShell())return -95;interactief=1;return Bord_Terminal(13);}
        if(eersteWaarde==2){interactief=0;return 0;}
        if(eersteWaarde==3)return Bord_Terminal(13);
        if(eersteWaarde!=1||!interactief)return -22;
        resultaat=(int32_t)leesBordteken();
        if(resultaat==-4096)return resultaat;
        START_TIMEOUT();return resultaat<0?-11:resultaat;
    case 17: { // 유한한 협력 wachten_WAARDE: communicatie 처리를 계속하며 CPU 독점 제한을 새로 시작한다.
        if (eersteWaarde > 100) return -22;
        uint64_t beëindigen_TIJD = Klok_WAARDE() + INTERVAL * eersteWaarde / 1000;
        do { inspecteerNetwerk(); inspecteerBestandsoverdracht(); __asm__ volatile("yield"); } while (Klok_WAARDE() < beëindigen_TIJD);
        START_TIMEOUT(); return 0;
    }
    case 18: { // kind(0), mkdir(1), rmdir(2); VFS가 경로와 bovenliggend_WAARDE·빈 폴더를 검사한다.
        if (SECONDE_WAARDE > 2) return -22;
        resultaat = kopiëren_pad(eersteWaarde, pad); if (resultaat) return resultaat;
        unsigned tijdsduur_WAARDE = 0; while (pad[tijdsduur_WAARDE]) tijdsduur_WAARDE++;
        resultaat = beginVanJavaPad(tijdsduur_WAARDE); if (resultaat < 0) return resultaat;
        for (unsigned rangindex = 0; rangindex < tijdsduur_WAARDE; rangindex++) padbyteVoorJava(rangindex, (unsigned char)pad[rangindex]);
        return SECONDE_WAARDE == 0 ? soortJavaVermelding() : SECONDE_WAARDE == 1 ? maakJavaMap() : verwijderJavaMap();
    }
    case 20:
        if(eersteWaarde==5){int teken_WAARDE=(int32_t)leesBordteken();if(teken_WAARDE==-4096)return teken_WAARDE;if(teken_WAARDE>=0)drukOpScherm(eigenaar_object,teken_WAARDE);START_TIMEOUT();}
        if(eersteWaarde==3&&codepoint){if(!interactieveJavaShell())return -95;interactief=1;Bord_Terminal(300);}
        return roepSchermAan(eigenaar_object,eersteWaarde,SECONDE_WAARDE,codepoint,Bestand_invoer->register_gegevens[3],Bestand_invoer->register_gegevens[4],Bestand_invoer->register_gegevens[5]);
    case 21:
        if(codepoint>127)return -22;if(!gebruiker_bereik(SECONDE_WAARDE,codepoint*sizeof(uint32_t),0))return -14;
        return scherm_sms(eigenaar_object,eersteWaarde,(const uint32_t *)SECONDE_WAARDE,codepoint);
    case 22: // scherm Grootte query_WAARDE: 0=breedte, 1=hoogte_WAARDE. 사용자에게 주소를 노출하지 않는다.
        if (eersteWaarde > 1) return -22;
        if (!bordbeeldbuffer()) return -19;
        return eersteWaarde == 0 ? bordschermbreedte() : Bord_scherm_hoogte();
    case 32:
        if (eersteWaarde != AF_INET) return -97;
        if(SECONDE_WAARDE==SOCK_STREAM&&(codepoint==0||codepoint==6))resultaat=maakJavaStroom();
        else if(SECONDE_WAARDE==SOCK_DGRAM&&(codepoint==0||codepoint==IPPROTO_UDP))resultaat=maakJavaNetwerksocket(eersteWaarde,SECONDE_WAARDE,codepoint);
        else return -93;
        if (resultaat >= 32 && resultaat < 56) socketeindpunten[resultaat - 32] = 1;
        return resultaat;
    case 33: {
        if (!socket_eindpunt_eigenaar(eersteWaarde)) return -9;
        struct pk_sockaddr_in ADRES;
        resultaat = ADRES_invoer(SECONDE_WAARDE, codepoint, &ADRES); if (resultaat) return resultaat;
        return eersteWaarde>=40?koppelJavaStroom(eersteWaarde,pk_htonl(ADRES.sin_addr.s_addr),pk_htons(ADRES.sin_port)):koppelJavaNetwerksocket(eersteWaarde, pk_htonl(ADRES.sin_addr.s_addr), pk_htons(ADRES.sin_port));
    }
    case 34: {
        if (!socket_eindpunt_eigenaar(eersteWaarde)) return -9;
        if(eersteWaarde>=40)return -95;
        if (Bestand_invoer->register_gegevens[3]) return -95;
        if (codepoint > 512) return -90;
        if (codepoint && !gebruiker_bereik(SECONDE_WAARDE, codepoint, 0)) return -14;
        struct pk_sockaddr_in ADRES;
        resultaat = ADRES_invoer(Bestand_invoer->register_gegevens[4], Bestand_invoer->register_gegevens[5], &ADRES); if (resultaat) return resultaat;
        for (unsigned rangindex = 0; rangindex < codepoint; rangindex++) plaatsJavaNetwerkgegevens(rangindex, ((const unsigned char *)SECONDE_WAARDE)[rangindex]);
        return verzendViaJavaNetwerk(eersteWaarde, pk_htonl(ADRES.sin_addr.s_addr), pk_htons(ADRES.sin_port), codepoint);
    }
    case 35: {
        if (!socket_eindpunt_eigenaar(eersteWaarde)) return -9;
        if(eersteWaarde>=40)return -95;
        if (Bestand_invoer->register_gegevens[3]) return -95;
        if (codepoint > 512) return -90;
        if (codepoint && !gebruiker_bereik(SECONDE_WAARDE, codepoint, 1)) return -14;
        pk_socklen_t buffer_capaciteit = 0;
        if (Bestand_invoer->register_gegevens[4]) { resultaat = ADRES_uitvoer_cheque(Bestand_invoer->register_gegevens[4], Bestand_invoer->register_gegevens[5], &buffer_capaciteit); if (resultaat) return resultaat; }
        resultaat = ontvangViaJavaNetwerk(eersteWaarde, codepoint); if (resultaat < 0) return resultaat;
        for (int rangindex = 0; rangindex < resultaat; rangindex++) ((unsigned char *)SECONDE_WAARDE)[rangindex] = haalJavaNetwerkgegevensOp(rangindex);
        if (Bestand_invoer->register_gegevens[4]) ADRES_uitvoer(Bestand_invoer->register_gegevens[4], Bestand_invoer->register_gegevens[5], buffer_capaciteit, externeJavaNetwerkaansluiting(eersteWaarde), wederpartijVanJavaNetwerk(eersteWaarde));
        return resultaat;
    }
    case 36: {
        if (!socket_eindpunt_eigenaar(eersteWaarde)) return -9;
        pk_socklen_t buffer_capaciteit;
        resultaat = ADRES_uitvoer_cheque(SECONDE_WAARDE, codepoint, &buffer_capaciteit); if (resultaat) return resultaat;
        ADRES_uitvoer(SECONDE_WAARDE,codepoint,buffer_capaciteit,eersteWaarde>=40?adresVanJavaStroom(eersteWaarde):adresVanJavaNetwerk(eersteWaarde),eersteWaarde>=40?poortVanJavaStroom(eersteWaarde):poortVanJavaNetwerk(eersteWaarde)); return 0;
    }
    case 37: {
        if(eersteWaarde<40||!socket_eindpunt_eigenaar(eersteWaarde))return -9;struct pk_sockaddr_in ADRES;
        resultaat=ADRES_invoer(SECONDE_WAARDE,codepoint,&ADRES);if(resultaat)return resultaat;
        return verbindJavaStroom(eersteWaarde,pk_htonl(ADRES.sin_addr.s_addr),pk_htons(ADRES.sin_port));
    }
    case 38: return eersteWaarde>=40&&socket_eindpunt_eigenaar(eersteWaarde)?luisterOpJavaStroom(eersteWaarde,SECONDE_WAARDE):-9;
    case 39:
        if(eersteWaarde<40||!socket_eindpunt_eigenaar(eersteWaarde))return -9;
        if(SECONDE_WAARDE||codepoint)return -95;resultaat=aanvaardJavaStroom(eersteWaarde);if(resultaat>=40&&resultaat<56)socketeindpunten[resultaat-32]=1;return resultaat;
    case 40: return eersteWaarde>=40&&socket_eindpunt_eigenaar(eersteWaarde)?wederpartijVanJavaStroom(eersteWaarde):-9;
    default: return -38; // wordtNietOndersteund 기능을 성공으로 가장하지 않음
    }
}
#include "linuxCompatibiliteit.inc"
static intptr_t systeemaanroep(gebruiker_frame *Bestand_invoer) {
    inspecteerNetwerk();
    return linuxABI ? linuxSysteemaanroep(Bestand_invoer) : systeemeigen_Systeem_Bellen(Bestand_invoer);
}
static void Retour_kernel(gebruiker_frame *Bestand_invoer, int resultaat) {
    Stop_TIMEOUT();
    Bestand_invoer->register_gegevens[0] = (uint64_t)(int64_t)resultaat;
    Bestand_invoer->opdracht_functie = (uintptr_t)gebruiker_Retour;
    Bestand_invoer->Status_CODE = 0x3c5; // EL1h, DAIF masked
}
int gebruikersuitzondering(gebruiker_frame *Bestand_invoer, unsigned SNIJPUNT) {
    if (!Actief || (Bestand_invoer->Status_CODE & 15) != 0) return 0;
    if (SNIJPUNT) {
        uint32_t erkenning_WAARDE = machine_register(IRQ_CPU_interface + 0xc), id_WAARDE = erkenning_WAARDE & 1023;
        if (id_WAARDE == 30) { Retour_kernel(Bestand_invoer, gebruiker_TIMEOUT); machine_register(IRQ_CPU_interface + 0x10) = erkenning_WAARDE; return 1; }
        if (id_WAARDE < 1020) machine_register(IRQ_CPU_interface + 0x10) = erkenning_WAARDE;
        return 1;
    }
    uint64_t uitzondering_Status; __asm__ volatile("mrs %0, esr_el1" : "=r"(uitzondering_Status));
    if (Klok_WAARDE() >= deadline_TIJD) { Retour_kernel(Bestand_invoer, gebruiker_TIMEOUT); return 1; }
    unsigned uitzondering_gebied = uitzondering_Status >> 26;
    if (uitzondering_gebied == 0x15 && (uitzondering_Status & 0xffff) == 0) {
        if (linuxABI ? Bestand_invoer->register_gegevens[8] == 93 || Bestand_invoer->register_gegevens[8] == 94 : Bestand_invoer->register_gegevens[8] == 6) Retour_kernel(Bestand_invoer, (int)(Bestand_invoer->register_gegevens[0] & 255));
        else {
            intptr_t resultaat=systeemaanroep(Bestand_invoer);
            if(resultaat==-4096&&interactief){
                opgeslagen[eigenaar_object].uitvoerbewerking_frame=*Bestand_invoer;opgeslagen[eigenaar_object].uitvoerbewerking_frame.opdracht_functie-=4;
                bewaarGebruikersFPUToestand(opgeslagen[eigenaar_object].drijvende_komma_Status);Retour_kernel(Bestand_invoer,gebruikerOnderbroken);
            }else Bestand_invoer->register_gegevens[0]=(uint64_t)resultaat;
        }
    } else Retour_kernel(Bestand_invoer, uitzondering_gebied == 0x24 ? gebruiker_gegevens_fout : uitzondering_gebied == 0x20 ? gebruiker_uitvoerbewerking_fout : gebruiker_nietig_instructie);
    return 1;
}

// 생성된 const ELF Groep_WAARDE: 실행은 반드시 app_f5044b9b 헤더 검증을 통과해야 한다.
typedef struct { const unsigned char *gegevens; size_t Grootte; unsigned doorgestuurdeWaarde; } app;
#include "programs.h"
static void *snapshot(unsigned plaatsingsindex){return (void *)(0x04000000ul+plaatsingsindex*(gebruiker_beëindigen-gebruiker_BASIS));}
static int Voltooien_app(int resultaat){
    opgeteldeGebruikerstijd[eigenaar_object]+=(uint32_t)leesBordmilliseconden()-gebruiker_uitvoerbewerking_TIJD[eigenaar_object];
    Stop_TIMEOUT();Actief=0;
    if(resultaat==gebruikerOnderbroken){
        bewaardProces *tekenreeks_gegevens=&opgeslagen[eigenaar_object];tekenreeks_gegevens->onderbroken_Status=1;tekenreeks_gegevens->interactief=interactief;tekenreeks_gegevens->linuxABI=linuxABI;tekenreeks_gegevens->dynamisch_geheugen=heap_beëindigen;tekenreeks_gegevens->argumentaantal=aantalDoorgestuurdeArgumenten;
        memcpy(tekenreeks_gegevens->Machtigingen_Lijst,Machtigingen_Lijst,sizeof(Machtigingen_Lijst));memcpy(tekenreeks_gegevens->bestandslijst,bestandslijst,sizeof(bestandslijst));memcpy(tekenreeks_gegevens->socketeindpunten,socketeindpunten,sizeof(socketeindpunten));
        memcpy(tekenreeks_gegevens->argument_MATRIX,doorgestuurdArgument,sizeof(doorgestuurdArgument));memcpy(tekenreeks_gegevens->lengteVanArgument,lengteVanDoorgestuurdArgument,sizeof(lengteVanDoorgestuurdArgument));
        for(unsigned rangindex=0;rangindex<gebruiker_page_AANTAL;rangindex++)if(Machtigingen_Lijst[rangindex])memcpy((unsigned char *)snapshot(eigenaar_object)+rangindex*paginaformaat,(void *)(gebruiker_BASIS+rangindex*paginaformaat),paginaformaat);
    }else{
        opgeslagen[eigenaar_object].onderbroken_Status=0;initialiseren_scherm(eigenaar_object);
        for(unsigned rangindex=0;rangindex<16;rangindex++)if(bestandslijst[rangindex]>=0)pk_close(bestandslijst[rangindex]);
        for(unsigned rangindex=0;rangindex<24;rangindex++)if(socketeindpunten[rangindex])Sluiten_socket_eindpunt(rangindex+32);
    }
    for(unsigned rangindex=0;rangindex<gebruiker_page_AANTAL;rangindex++){page_Lijst[rangindex]=0;Machtigingen_Lijst[rangindex]=0;}synchroniseerTabellen();return resultaat;
}
uintptr_t Bord_gebruikersbesturingselement(uintptr_t Actie){
    unsigned plaatsingsindex=Actie&15;if(plaatsingsindex>=4||Actief)return (uint32_t)-22;
    bewaardProces *tekenreeks_gegevens=&opgeslagen[plaatsingsindex];
    if(Actie>=32){if(tekenreeks_gegevens->onderbroken_Status){for(unsigned rangindex=0;rangindex<16;rangindex++)if(tekenreeks_gegevens->bestandslijst[rangindex]>=0)pk_close(tekenreeks_gegevens->bestandslijst[rangindex]);for(unsigned rangindex=0;rangindex<24;rangindex++)if(tekenreeks_gegevens->socketeindpunten[rangindex])Sluiten_socket_eindpunt(rangindex+32);}tekenreeks_gegevens->onderbroken_Status=0;initialiseren_scherm(plaatsingsindex);return 0;}
    if(Actie>=16)return tekenreeks_gegevens->onderbroken_Status;
    if(!tekenreeks_gegevens->onderbroken_Status)return (uint32_t)-22;
    eigenaar_object=plaatsingsindex;interactief=tekenreeks_gegevens->interactief;linuxABI=tekenreeks_gegevens->linuxABI;heap_beëindigen=tekenreeks_gegevens->dynamisch_geheugen;aantalDoorgestuurdeArgumenten=tekenreeks_gegevens->argumentaantal;
    memcpy(bestandslijst,tekenreeks_gegevens->bestandslijst,sizeof(bestandslijst));memcpy(socketeindpunten,tekenreeks_gegevens->socketeindpunten,sizeof(socketeindpunten));memcpy(doorgestuurdArgument,tekenreeks_gegevens->argument_MATRIX,sizeof(doorgestuurdArgument));memcpy(lengteVanDoorgestuurdArgument,tekenreeks_gegevens->lengteVanArgument,sizeof(lengteVanDoorgestuurdArgument));
    for(unsigned rangindex=0;rangindex<gebruiker_page_AANTAL;rangindex++)page_Lijst[rangindex]=(gebruiker_BASIS+rangindex*paginaformaat)|kernel_page;synchroniseerTabellen();
    memset((void *)gebruiker_BASIS,0,gebruiker_beëindigen-gebruiker_BASIS);
    for(unsigned rangindex=0;rangindex<gebruiker_page_AANTAL;rangindex++)if(tekenreeks_gegevens->Machtigingen_Lijst[rangindex])memcpy((void *)(gebruiker_BASIS+rangindex*paginaformaat),(unsigned char *)snapshot(plaatsingsindex)+rangindex*paginaformaat,paginaformaat);
    memcpy(Machtigingen_Lijst,tekenreeks_gegevens->Machtigingen_Lijst,sizeof(Machtigingen_Lijst));
    for(unsigned rangindex=0;rangindex<gebruiker_page_AANTAL;rangindex++){unsigned gegevens_functie=Machtigingen_Lijst[rangindex];page_Lijst[rangindex]=gegevens_functie?(gebruiker_BASIS+rangindex*paginaformaat)|(gegevens_functie==3?gebruiker_lezen_schrijven:gegevens_functie==5?leesEnStartGebruikersprogramma:gebruiker_alleen_lezen):0;}
    synchroniseerTabellen();__asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");Actief=1;tekenreeks_gegevens->onderbroken_Status=0;START_TIMEOUT();
    gebruiker_uitvoerbewerking_TIJD[eigenaar_object]=leesBordmilliseconden();
    return (uint32_t)Voltooien_app(gebruiker_cv(&tekenreeks_gegevens->uitvoerbewerking_frame,tekenreeks_gegevens->drijvende_komma_Status));
}
static int uitvoeren_app(const unsigned char *gegevens, size_t Grootte, unsigned doorgestuurdeWaarde, int linuxModus, const char *Naam) {
    if (Actief) return -16;
    eigenaar_object=Bord_Terminal(11);if(eigenaar_object<0||eigenaar_object>3||opgeslagen[eigenaar_object].onderbroken_Status)return -16;interactief=0;
    int geldig = valideerELF(gegevens, Grootte, linuxModus); if (geldig) return geldig;
    linuxABI = linuxModus;
    unsigned naam_INDEX=0;
    while (*Naam && naam_INDEX<31) gebruiker_opdracht_naam[eigenaar_object][naam_INDEX++]=(unsigned char)*Naam++;
    if (aantalDoorgestuurdeArgumenten && lengteVanDoorgestuurdArgument[0]) {
        if (naam_INDEX) gebruiker_opdracht_naam[eigenaar_object][naam_INDEX++]=' ';
        for (unsigned plaatsingsindex=0; plaatsingsindex<lengteVanDoorgestuurdArgument[0]; plaatsingsindex++) gebruiker_opdracht_naam[eigenaar_object][naam_INDEX++]=doorgestuurdArgument[0][plaatsingsindex];
    }
    gebruiker_opdracht_naam[eigenaar_object][naam_INDEX]=0; gebruikersnummer[eigenaar_object]=Volgende_gebruikersnummer++;
    if (Volgende_gebruikersnummer>0x7fffffffu) Volgende_gebruikersnummer=10;
    gebruiker_START_TIJD[eigenaar_object]=leesBordmilliseconden(); opgeteldeGebruikerstijd[eigenaar_object]=0;
    for (unsigned rangindex = 0; rangindex < gebruiker_page_AANTAL; rangindex++) page_Lijst[rangindex] = (gebruiker_BASIS + rangindex * paginaformaat) | kernel_page;
    synchroniseerTabellen();
    memset((void *)gebruiker_BASIS, 0, gebruiker_beëindigen - gebruiker_BASIS);
    memset(Machtigingen_Lijst, 0, sizeof(Machtigingen_Lijst));
    ELFBestandskop uitvoerbaar_header; memcpy(&uitvoerbaar_header, gegevens, sizeof(uitvoerbaar_header));
    for (unsigned rangindex = 0; rangindex < uitvoerbaar_header.app_header_AANTAL; rangindex++) {
        ELFProgramma gegevens_functie; memcpy(&gegevens_functie, gegevens + uitvoerbaar_header.app_header_VERSCHUIVING + rangindex * sizeof(gegevens_functie), sizeof(gegevens_functie));
        if (gegevens_functie.TYPE_gebied != 1 || !gegevens_functie.grootteVanGeheugensegment) continue;
        if (gegevens_functie.grootteVanBestandssegment) memcpy((void *)(uintptr_t)gegevens_functie.ADRES, gegevens + gegevens_functie.VERSCHUIVING_WAARDE, gegevens_functie.grootteVanBestandssegment);
        for (uintptr_t actueel_functie = gegevens_functie.ADRES & ~(paginaformaat - 1); actueel_functie < gegevens_functie.ADRES + gegevens_functie.grootteVanGeheugensegment; actueel_functie += paginaformaat) {
            Machtigingen_Lijst[(actueel_functie - gebruiker_BASIS) / paginaformaat] = (gegevens_functie.configuratie_BITS & 2) ? 3 : ((gegevens_functie.configuratie_BITS & 1) ? 5 : 1);
        }
    }
    for (uintptr_t actueel_functie = gebruiker_stack_ADRES; actueel_functie < gebruiker_beëindigen; actueel_functie += paginaformaat) Machtigingen_Lijst[(actueel_functie - gebruiker_BASIS) / paginaformaat] = 3;
    uintptr_t beginstapel = linuxModus ? linuxOpstartstapel(uitvoerbaar_header.beginpunt) : gebruiker_beëindigen;
    for (unsigned rangindex = 0; rangindex < gebruiker_page_AANTAL; rangindex++) {
        unsigned machtigingen = Machtigingen_Lijst[rangindex];
        page_Lijst[rangindex] = machtigingen ? (gebruiker_BASIS + rangindex * paginaformaat) | (machtigingen == 3 ? gebruiker_lezen_schrijven : machtigingen == 5 ? leesEnStartGebruikersprogramma : gebruiker_alleen_lezen) : 0;
    }
    synchroniseerTabellen();
    __asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");
    for (unsigned rangindex = 0; rangindex < 16; rangindex++) bestandslijst[rangindex] = -1;
    memset(socketeindpunten, 0, sizeof(socketeindpunten));
    heap_beëindigen = gebruiker_kopie_beëindigen;
    Actief = 1; START_TIMEOUT();
    gebruiker_uitvoerbewerking_TIJD[eigenaar_object]=leesBordmilliseconden();
    int resultaat = gebruiker_invoeren(uitvoerbaar_header.beginpunt, beginstapel, doorgestuurdeWaarde);
    return Voltooien_app(resultaat);
}
uintptr_t Bord_gebruiker_uitvoeren(uintptr_t ZOEKEN_INDEX) {
    if (ZOEKEN_INDEX >= sizeof(uitvoerbareVermeldingen) / sizeof(uitvoerbareVermeldingen[0])) return (uint32_t)-22;
    const char *Naam=ZOEKEN_INDEX==10?"javac":ZOEKEN_INDEX==11?"java":ZOEKEN_INDEX==12?"python":ZOEKEN_INDEX==13?"vi":ZOEKEN_INDEX==14?"jar":ZOEKEN_INDEX==15?"cc":ZOEKEN_INDEX==16?"jaot":"ELF";
    return (uint32_t)uitvoeren_app(uitvoerbareVermeldingen[ZOEKEN_INDEX].gegevens, uitvoerbareVermeldingen[ZOEKEN_INDEX].Grootte, uitvoerbareVermeldingen[ZOEKEN_INDEX].doorgestuurdeWaarde, 0, Naam);
}
static uintptr_t Uitvoeren_Bestand(int linuxModus) {
    static unsigned char kopie[16384];
    if (Actief || !aantalDoorgestuurdeArgumenten) return (uint32_t)-22;
    int bestandsingang = pk_open((const char *)doorgestuurdArgument[0], alleen_lezen_WAARDE, 0);
    if (bestandsingang < 0) return (uint32_t)-foutnummer;
    int Grootte = pk_size(bestandsingang);
    if (Grootte < 0 || (unsigned)Grootte > sizeof(kopie)) { pk_close(bestandsingang); return (uint32_t)-27; }
    int OPBRENGST_AANTAL = pk_read(bestandsingang, kopie, Grootte); pk_close(bestandsingang);
    if (OPBRENGST_AANTAL != Grootte) return (uint32_t)-5;
    return (uint32_t)uitvoeren_app(kopie, Grootte, 0, linuxModus, "");
}
uintptr_t Bord_gebruiker_Bestand(void) { return Uitvoeren_Bestand(0); }
uintptr_t linuxBestandVanBordgebruiker(void) { return Uitvoeren_Bestand(1); }
uintptr_t Bord_gebruiker_valideren(void) {
    for (unsigned rangindex = 0; rangindex < sizeof(ongeldigeUitvoerbareBestanden) / sizeof(ongeldigeUitvoerbareBestanden[0]); rangindex++)
        if (valideerGebruikersELF(ongeldigeUitvoerbareBestanden[rangindex].gegevens, ongeldigeUitvoerbareBestanden[rangindex].Grootte) != gebruiker_uitvoerbaar_fout) return rangindex + 1;
    return 0;
}

extern __typeof__(Bord_gebruiker_Bestand) board_user_file __attribute__((alias("Bord_gebruiker_Bestand")));
extern __typeof__(Bord_gebruiker_uitvoeren) board_user_run __attribute__((alias("Bord_gebruiker_uitvoeren")));
extern __typeof__(Bord_gebruiker_valideren) board_user_validate __attribute__((alias("Bord_gebruiker_valideren")));
extern __typeof__(Bord_gebruikersbesturingselement) board_user_control __attribute__((alias("Bord_gebruikersbesturingselement")));
extern __typeof__(gebruikersuitzondering) user_exception __attribute__((alias("gebruikersuitzondering")));
extern __typeof__(linuxBestandVanBordgebruiker) board_user_linux_file __attribute__((alias("linuxBestandVanBordgebruiker")));
extern __typeof__(argumentbyteVanBord) board_args_byte __attribute__((alias("argumentbyteVanBord")));
extern __typeof__(beginVanBordargumenten) board_args_begin __attribute__((alias("beginVanBordargumenten")));
extern __typeof__(valideerGebruikersELF) user_validate_elf __attribute__((alias("valideerGebruikersELF")));
extern __typeof__(initialiseerGebruikerssysteem) user_system_init __attribute__((alias("initialiseerGebruikerssysteem")));
