#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include "invocaRoutine.h"
typedef void (*inizializzatore_metodo)(void);
extern inizializzatore_metodo __init_array_start[], __init_array_end[], __fini_array_start[], __fini_array_end[];
extern int START_USER_app(int);
int USER_START(int valoreInoltrato) {
    for (inizializzatore_metodo *dati_funzione = __init_array_start; dati_funzione < __init_array_end; dati_funzione++) (*dati_funzione)();
    int risultato = START_USER_app(valoreInoltrato);
    for (inizializzatore_metodo *dati_funzione = __fini_array_end; dati_funzione != __fini_array_start;) (*--dati_funzione)();
    return risultato;
}
void *memset(void *dati_funzione, int VALORE, size_t voce_CONTA_NUMERI) { unsigned char *meta_dati = dati_funzione; while (voce_CONTA_NUMERI--) *meta_dati++ = VALORE; return dati_funzione; }
void *memcpy(void *meta_dati, const void *stringa_dati, size_t voce_CONTA_NUMERI) { unsigned char *primoValore = meta_dati; const unsigned char *SECONDO_VALORE = stringa_dati; while (voce_CONTA_NUMERI--) *primoValore++ = *SECONDO_VALORE++; return meta_dati; }

extern __typeof__(USER_START) user_start __attribute__((alias("USER_START")));
