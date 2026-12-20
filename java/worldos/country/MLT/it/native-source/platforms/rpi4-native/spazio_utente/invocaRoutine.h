#ifndef nativo_USER_Chiama_Intestazione
#define nativo_USER_Chiama_Intestazione
#include <stdint.h>
#include <stddef.h>
// JKOROS ABI v1: x8=invocaRoutine INDICE, x0..x5=argomenti, x0=risultato/negativo_VALORE errore. Linux ABI 아님.
static inline intptr_t invocaCodiceUtente(uintptr_t INDICE, uintptr_t primoOperando, uintptr_t SECONDO_operando, uintptr_t terzoOperando,
                                uintptr_t quartoOperando, uintptr_t quintoOperando, uintptr_t sestoOperando) {
    register uintptr_t registro_zero __asm__("x0") = primoOperando;
    register uintptr_t primoRegistro __asm__("x1") = SECONDO_operando;
    register uintptr_t secondoRegistro __asm__("x2") = terzoOperando;
    register uintptr_t terzoRegistro __asm__("x3") = quartoOperando;
    register uintptr_t quartoRegistro __asm__("x4") = quintoOperando;
    register uintptr_t quintoRegistro __asm__("x5") = sestoOperando;
    register uintptr_t ottavoRegistro __asm__("x8") = INDICE;
    __asm__ volatile("svc #0" : "+r"(registro_zero) : "r"(primoRegistro), "r"(secondoRegistro), "r"(terzoRegistro), "r"(quartoRegistro), "r"(quintoRegistro), "r"(ottavoRegistro) : "memory", "cc");
    return (intptr_t)registro_zero;
}
static inline intptr_t schermata_rettangolo(unsigned coordinata_x, unsigned Y_coordinata, unsigned larghezzaRichiesta, unsigned richiesto_altezza_VALORE, unsigned coloreRGB) {
    return invocaCodiceUtente(13, coordinata_x, Y_coordinata, coloreRGB, larghezzaRichiesta, richiesto_altezza_VALORE, 0);
}
static inline intptr_t USER_Memoria_chiudere(uintptr_t estremoFinale) { return invocaCodiceUtente(8, estremoFinale, 0, 0, 0, 0, 0); }
static inline intptr_t leggiLarghezzaDelloSchermo(void) { return invocaCodiceUtente(22, 0, 0, 0, 0, 0, 0); }
static inline intptr_t leggiAltezzaDelloSchermo(void) { return invocaCodiceUtente(22, 1, 0, 0, 0, 0, 0); }
static inline intptr_t attendiTastoDelloSchermo(void) {
    intptr_t risultato = invocaCodiceUtente(16, 0, 0, 0, 0, 0, 0);
    if (risultato < 0) return risultato;
    do { risultato = invocaCodiceUtente(16, 1, 0, 0, 0, 0, 0); } while (risultato == -11);
    invocaCodiceUtente(16, 2, 0, 0, 0, 0, 0);
    return risultato;
}
static inline intptr_t USER_argomento_CONTA_NUMERI(void) { return invocaCodiceUtente(15, UINTPTR_MAX, 0, 0, 0, 0, 0); }
static inline intptr_t USER_argomento(unsigned INDICE, char *Contenuto_VALORE, size_t Dimensione) {
    return invocaCodiceUtente(15, INDICE, (uintptr_t)Contenuto_VALORE, Dimensione, 0, 0, 0);
}
#endif
