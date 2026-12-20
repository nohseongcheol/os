#include "BestandsABI.h"
class bericht_Manager {
    int INDEX;
public:
    bericht_Manager(const char *Naam) : INDEX(open_Bestand(Naam, lezen_schrijven | MaakAanBijOntbreken | afkappen_Inhoud, 0600)) {}
    ~bericht_Manager() { if (INDEX >= 0) Sluiten_Bestand(INDEX); }
    typeVanIOResultaat Schrijven(const char *gegevens, byte_AANTAL_TYPE Grootte) { return schrijven_Bestand_gegevens(INDEX, gegevens, Grootte); }
};
extern "C" int START_gebruiker_app(int argumenten) {
    (void)argumenten;
    const char begroeting[] = "C++에서 한글 클래스와 posix-kor roepAan\n";
    bericht_Manager Guides("C++Begroeting.txt");
    schrijven_Bestand_gegevens(1, begroeting, sizeof(begroeting) - 1);
    return Guides.Schrijven(begroeting, sizeof(begroeting) - 1) == sizeof(begroeting) - 1 ? 0 : 1;
}
