#include "string.h"
size_t strlen(const char *stringa_dati) { const char *dati_funzione = stringa_dati; while (*dati_funzione) dati_funzione++; return dati_funzione - stringa_dati; }
int memcmp(const void *primoValore, const void *SECONDO_VALORE, size_t articolo_CONTA_NUMERI) { const unsigned char *coordinata_x = primoValore, *Y_coordinata = SECONDO_VALORE; while (articolo_CONTA_NUMERI--) { if (*coordinata_x != *Y_coordinata) return (int)*coordinata_x - *Y_coordinata; coordinata_x++; Y_coordinata++; } return 0; }
void *memmove(void *meta_dati, const void *stringa_dati, size_t articolo_CONTA_NUMERI) { unsigned char *coordinata_x = meta_dati; const unsigned char *Y_coordinata = stringa_dati; if (coordinata_x < Y_coordinata) { for (size_t indiceOrdinale = 0; indiceOrdinale < articolo_CONTA_NUMERI; indiceOrdinale++) coordinata_x[indiceOrdinale] = Y_coordinata[indiceOrdinale]; } else { while (articolo_CONTA_NUMERI) { articolo_CONTA_NUMERI--; coordinata_x[articolo_CONTA_NUMERI] = Y_coordinata[articolo_CONTA_NUMERI]; } } return meta_dati; }
int strncmp(const char *primoValore, const char *SECONDO_VALORE, size_t articolo_CONTA_NUMERI) { while (articolo_CONTA_NUMERI--) { unsigned char coordinata_x = *primoValore++, Y_coordinata = *SECONDO_VALORE++; if (coordinata_x != Y_coordinata) return (int)coordinata_x-Y_coordinata; if (!coordinata_x) return 0; } return 0; }
/* lwIP only uses this for small decimal interface numbers. */
long strtol(const char *stringa_dati, char **chiudere_SCARTO, int sfondo_VALORE) {
    const char *START_SCARTO = stringa_dati; unsigned long VALORE = 0; int Codifica_VALORE = 1, qualsiasiValore = 0;
    while (*stringa_dati == ' ' || (*stringa_dati >= 9 && *stringa_dati <= 13)) stringa_dati++;
    if (*stringa_dati == '-' || *stringa_dati == '+') { if (*stringa_dati == '-') Codifica_VALORE = -1; stringa_dati++; }
    if (sfondo_VALORE == 0) sfondo_VALORE = 10;
    while (*stringa_dati >= '0' && *stringa_dati <= '9' && *stringa_dati - '0' < sfondo_VALORE) {
        unsigned cifra_VALORE = *stringa_dati++ - '0'; qualsiasiValore = 1;
        if (VALORE > (0x7ffffffffffffffful - cifra_VALORE) / (unsigned)sfondo_VALORE) VALORE = 0x7ffffffffffffffful;
        else VALORE = VALORE * sfondo_VALORE + cifra_VALORE;
    }
    if (chiudere_SCARTO) *chiudere_SCARTO = (char *)(qualsiasiValore ? stringa_dati : START_SCARTO); return Codifica_VALORE > 0 ? (long)VALORE : -(long)VALORE;
}
int atoi(const char *stringa_dati) { return (int)strtol(stringa_dati, 0, 10); }
