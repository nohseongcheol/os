#include "../naamgeving/koppelnamenVanMachinecode.h"
#include "BestandsABI.h"
// 표준 C++ bibliotheek 없는 freestanding C++11 app_f5044b9b. 커널에 statisch_WAARDE 링크한다.
extern "C" uintptr_t testCppProgrammas(void) {
    const char Inhoud_WAARDE[] = "C++ → Java kernel_WAARDE · 한글 😀";
    unsigned char gelezenWaarde[sizeof(Inhoud_WAARDE)] = {};
    int bestand = open_Bestand("tests.txt", lezen_schrijven | MaakAanBijOntbreken | afkappen_Inhoud, 0600);
    if (bestand < 0) return 1;
    if (schrijven_Bestand_gegevens(bestand, Inhoud_WAARDE, sizeof(Inhoud_WAARDE)) != sizeof(Inhoud_WAARDE)) return 2;
    if (zoeken_Bestand(bestand, 0, VanafHetBegin) != 0) return 3;
    if (leesBestandsgegevens(bestand, gelezenWaarde, sizeof(gelezenWaarde)) != sizeof(gelezenWaarde)) return 4;
    for (size_t rangindex = 0; rangindex < sizeof(Inhoud_WAARDE); rangindex++) if (gelezenWaarde[rangindex] != (unsigned char)Inhoud_WAARDE[rangindex]) return 5;
    if (leesBestandsgegevens(bestand, gelezenWaarde, 1) != 0) return 6;
    if (doorvoeren_Files(bestand) != -1 || foutnummer != 38) return 7;
    if (Sluiten_Bestand(bestand) || Sluiten_Bestand(bestand) != -1 || foutnummer != 9) return 8;
    bestand = open_Bestand("tests.txt", alleen_lezen_WAARDE);
    if (bestand < 0 || schrijven_Bestand_gegevens(bestand, Inhoud_WAARDE, 1) != -1 || foutnummer != 9) return 9;
    if (Sluiten_Bestand(bestand)) return 10;
    bestand = open_Bestand("tests.txt", lezen_schrijven | voegAchteraanToe);
    if (bestand < 0 || zoeken_Bestand(bestand, 0, VanafHetBegin) != 0 || schrijven_Bestand_gegevens(bestand, "!", 1) != 1 || bestandsgrootte(bestand) != sizeof(Inhoud_WAARDE) + 1) return 11;
    if (set_Bestand_tijdsduur(bestand, 2) || zoeken_Bestand(bestand, 4, VanafHetBegin) != 4) return 12;
    // append는 매 write 때 EOF를 사용한다.
    if (schrijven_Bestand_gegevens(bestand, "x", 1) != 1 || bestandsgrootte(bestand) != 3 || Sluiten_Bestand(bestand)) return 13;
    bestand = open_Bestand("구멍.bin", lezen_schrijven | MaakAanBijOntbreken | afkappen_Inhoud, 0600);
    if (bestand < 0 || zoeken_Bestand(bestand, 3, VanafHetBegin) != 3 || schrijven_Bestand_gegevens(bestand, "z", 1) != 1) return 14;
    if (zoeken_Bestand(bestand, 0, VanafHetBegin) != 0 || leesBestandsgegevens(bestand, gelezenWaarde, 4) != 4 || gelezenWaarde[0] || gelezenWaarde[1] || gelezenWaarde[2] || gelezenWaarde[3] != 'z') return 15;
    if (verwijderen_Bestand_invoer_naam("구멍.bin") || bestandsgrootte(bestand) != 4 || Sluiten_Bestand(bestand)) return 16;
    if (open_Bestand("구멍.bin", alleen_lezen_WAARDE) != -1 || foutnummer != 2) return 17;
    if (open_Bestand("tests.txt", lezen_schrijven | maakNieuwBestand, 0600) != -1 || foutnummer != 17) return 18;
    if (open_Bestand("../verbodenWaarde", alleen_lezen_WAARDE) != -1) return 19;
    return 0;
}

extern "C" {
extern __typeof__(testCppProgrammas) cpp_test __attribute__((alias("testCppProgrammas")));
}
