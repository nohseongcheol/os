#include "BestandsABI.h"
#include "roepAan.h"
static int initialisatiewaarde;
static volatile int beginzaad = 72;
static volatile double drijvende_komma_seed = 1.25;
static int aantalVernietigingen;
struct test_initialisatie { test_initialisatie() { initialisatiewaarde = beginzaad + 1; } } initialiseerStatischeVelden;
class Automatisch_Bestand {
    int INDEX;
public:
    explicit Automatisch_Bestand(const char *Naam) : INDEX(open_Bestand(Naam, lezen_schrijven | MaakAanBijOntbreken | afkappen_Inhoud, 0600)) {}
    ~Automatisch_Bestand() { if (INDEX >= 0) Sluiten_Bestand(INDEX); aantalVernietigingen++; }
    int descriptorvermelding() const { return INDEX; }
};
extern "C" int START_gebruiker_app(int) {
    if (initialisatiewaarde != 73 || doeGebruikersaanroep(0, 0, 0, 0, 0, 0, 0) != 1) return 1;
    double drijvende_komma_WAARDE = drijvende_komma_seed * 2.0 + 0.5;
    if (doeGebruikersaanroep(0, 0, 0, 0, 0, 0, 0) != 1 || drijvende_komma_WAARDE != 3.0) return 16;
    static const char Inhoud_WAARDE[] = "EL0 C++ → posix-kor → Java bestand · 안녕하세요 😀\n";
    char gelezenWaarde[sizeof(Inhoud_WAARDE)] = {};
    {
        Automatisch_Bestand bestand("gebruikersruimte.txt");
        int INDEX = bestand.descriptorvermelding();
        if (INDEX < 0 || schrijven_Bestand_gegevens(INDEX, Inhoud_WAARDE, sizeof(Inhoud_WAARDE)) != sizeof(Inhoud_WAARDE)) return 2;
        if (zoeken_Bestand(INDEX, 0, VanafHetBegin) || leesBestandsgegevens(INDEX, gelezenWaarde, sizeof(gelezenWaarde)) != sizeof(gelezenWaarde)) return 3;
        for (unsigned rangindex = 0; rangindex < sizeof(Inhoud_WAARDE); rangindex++) if (gelezenWaarde[rangindex] != Inhoud_WAARDE[rangindex]) return 4;
    }
    if (aantalVernietigingen != 1) return 5;
    if (schrijven_Bestand_gegevens(1, Inhoud_WAARDE, sizeof(Inhoud_WAARDE) - 1) != sizeof(Inhoud_WAARDE) - 1) return 6;
    uintptr_t ondersteVermelding = gebruiker_Geheugen_beëindigen(0);
    if (ondersteVermelding != 0x02c00000 || gebruiker_Geheugen_beëindigen(ondersteVermelding + 8192) != (intptr_t)(ondersteVermelding + 8192)) return 7;
    volatile unsigned char *Geheugen_WAARDE = (volatile unsigned char *)ondersteVermelding;
    if (Geheugen_WAARDE[0] || Geheugen_WAARDE[8191]) return 8;
    Geheugen_WAARDE[8191] = 137;
    if (gebruiker_Geheugen_beëindigen(ondersteVermelding) != (intptr_t)ondersteVermelding || gebruiker_Geheugen_beëindigen(ondersteVermelding + 8192) != (intptr_t)(ondersteVermelding + 8192) || Geheugen_WAARDE[8191]) return 9;
    // 잘못된 gebruikersruimte wijzer/번호는 오류이며 커널을 중단하지 않는다.
    if (schrijven_Bestand_gegevens(1, (const void *)0x80000, 8) != -1 || foutnummer != 14) return 10;
    if (leesBestandsgegevens(0, (void *)Inhoud_WAARDE, 1) != -1 || foutnummer != 14) return 11;
    if (doeGebruikersaanroep(999, 0, 0, 0, 0, 0, 0) != -38) return 12;
    intptr_t schermbereik = leesSchermbreedte(), scherm_tijdsduur = leesSchermhoogte();
    if (schermbereik <= 0 || scherm_tijdsduur <= 0 || doeGebruikersaanroep(13, schermbereik-1, scherm_tijdsduur-1, 0, 2, 2, 0) != -22) return 13;
    if (scherm_rechthoek(470, 310, 80, 60, 0x40c050)) return 14;
    // 프로세스 Einde_app 시 열린 서술자가 자동 정리되어야 한다.
    if (open_Bestand("gebruikersruimte.txt", alleen_lezen_WAARDE) < 0) return 15;
    return 0;
}
