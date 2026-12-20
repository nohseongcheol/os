#include "../naamgeving/koppelnamenVanMachinecode.h"
#include "roepAan.h"
typedef void (*initialisatiemethode)(void);
extern initialisatiemethode __init_array_start[], __init_array_end[], __fini_array_start[], __fini_array_end[];
extern int START_gebruiker_app(int);
int gebruiker_START(int doorgestuurdeWaarde) {
    for (initialisatiemethode *gegevens_functie = __init_array_start; gegevens_functie < __init_array_end; gegevens_functie++) (*gegevens_functie)();
    int resultaat = START_gebruiker_app(doorgestuurdeWaarde);
    for (initialisatiemethode *gegevens_functie = __fini_array_end; gegevens_functie != __fini_array_start;) (*--gegevens_functie)();
    return resultaat;
}
void *memset(void *gegevens_functie, int WAARDE, size_t invoer_AANTAL_8f7753a1) { unsigned char *doel_gegevens = gegevens_functie; while (invoer_AANTAL_8f7753a1--) *doel_gegevens++ = WAARDE; return gegevens_functie; }
void *memcpy(void *doel_gegevens, const void *tekenreeks_gegevens, size_t invoer_AANTAL_8f7753a1) { unsigned char *eersteWaarde = doel_gegevens; const unsigned char *SECONDE_WAARDE = tekenreeks_gegevens; while (invoer_AANTAL_8f7753a1--) *eersteWaarde++ = *SECONDE_WAARDE++; return doel_gegevens; }

extern __typeof__(gebruiker_START) user_start __attribute__((alias("gebruiker_START")));
