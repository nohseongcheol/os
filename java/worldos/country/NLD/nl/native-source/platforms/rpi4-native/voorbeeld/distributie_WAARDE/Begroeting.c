#include <BestandsABI.h>
#if defined(__linux__) || !defined(__JKOROS__) || __STDC_HOSTED__
#error This sample must be compiled with the native guest cc command.
#endif

int main(int argumentaantal, char **argument_Lijst) {
    if (argumentaantal < 1 || !argument_Lijst[0]) return 2;
    const char begroeting[] = "Eigen 커널의 C와 Nederlands POSIX\n";
    int Guides = open_Bestand("Begroeting.txt", lezen_schrijven | MaakAanBijOntbreken | afkappen_Inhoud, 0600);
    if (Guides < 0) return 1;
    typeVanIOResultaat tijdsduur_WAARDE = schrijven_Bestand_gegevens(Guides, begroeting, sizeof(begroeting) - 1);
    Sluiten_Bestand(Guides);
    schrijven_Bestand_gegevens(1, begroeting, sizeof(begroeting) - 1);
    return tijdsduur_WAARDE == sizeof(begroeting) - 1 ? 0 : 3;
}
