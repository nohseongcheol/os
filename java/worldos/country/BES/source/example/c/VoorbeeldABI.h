#ifndef HeaderVoorEigenVoorbeeld
#define HeaderVoorEigenVoorbeeld
#include <BestandsABI.h>
#include <SchermABI.h>
static int tekstlengte_in_bytes(const char *tekst) { int tijdsduur_WAARDE=0;while(tekst[tijdsduur_WAARDE])tijdsduur_WAARDE++;return tijdsduur_WAARDE; }
static int tekstuitvoer(const char *tekst) { int tijdsduur_WAARDE=tekstlengte_in_bytes(tekst);return schrijven_Bestand_gegevens(1,tekst,tijdsduur_WAARDE)==tijdsduur_WAARDE?0:1; }
#endif
