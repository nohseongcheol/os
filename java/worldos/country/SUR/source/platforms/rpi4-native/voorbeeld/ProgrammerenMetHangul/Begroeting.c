#include "BestandsABI.h"
int START_gebruiker_app(int argumenten) {
    (void)argumenten;
    const char begroeting[] = "C에서 한글 이름과 posix-kor roepAan\n";
    int Guides = open_Bestand("C인사.txt", lezen_schrijven | MaakAanBijOntbreken | afkappen_Inhoud, 0600);
    if (Guides < 0) return 1;
    typeVanIOResultaat vastgelegdAantal = schrijven_Bestand_gegevens(Guides, begroeting, sizeof(begroeting) - 1);
    Sluiten_Bestand(Guides);
    schrijven_Bestand_gegevens(1, begroeting, sizeof(begroeting) - 1);
    return vastgelegdAantal == sizeof(begroeting) - 1 ? 0 : 2;
}
