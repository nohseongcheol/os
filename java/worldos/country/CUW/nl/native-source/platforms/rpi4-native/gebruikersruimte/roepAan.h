#ifndef systeemeigen_gebruiker_Bellen_header
#define systeemeigen_gebruiker_Bellen_header
#include <stdint.h>
#include <stddef.h>
// JKOROS ABI v1: x8=roepAan INDEX, x0..x5=argumenten, x0=resultaat/negatieveWaarde fout. Linux ABI 아님.
static inline intptr_t doeGebruikersaanroep(uintptr_t INDEX, uintptr_t eersteOperand, uintptr_t SECONDE_operand, uintptr_t derdeOperand,
                                uintptr_t vierdeOperand, uintptr_t vijfdeOperand, uintptr_t zesdeOperand) {
    register uintptr_t register_nul __asm__("x0") = eersteOperand;
    register uintptr_t registerEen __asm__("x1") = SECONDE_operand;
    register uintptr_t registerTwee __asm__("x2") = derdeOperand;
    register uintptr_t registerDrie __asm__("x3") = vierdeOperand;
    register uintptr_t registerVier __asm__("x4") = vijfdeOperand;
    register uintptr_t registerVijf __asm__("x5") = zesdeOperand;
    register uintptr_t registerAcht __asm__("x8") = INDEX;
    __asm__ volatile("svc #0" : "+r"(register_nul) : "r"(registerEen), "r"(registerTwee), "r"(registerDrie), "r"(registerVier), "r"(registerVijf), "r"(registerAcht) : "memory", "cc");
    return (intptr_t)register_nul;
}
static inline intptr_t scherm_rechthoek(unsigned x_coördinaat, unsigned Y_coördinaat, unsigned aangevraagdeBreedte, unsigned aangevraagd_hoogte_WAARDE, unsigned RGBKleur) {
    return doeGebruikersaanroep(13, x_coördinaat, Y_coördinaat, RGBKleur, aangevraagdeBreedte, aangevraagd_hoogte_WAARDE, 0);
}
static inline intptr_t gebruiker_Geheugen_beëindigen(uintptr_t einde) { return doeGebruikersaanroep(8, einde, 0, 0, 0, 0, 0); }
static inline intptr_t leesSchermbreedte(void) { return doeGebruikersaanroep(22, 0, 0, 0, 0, 0, 0); }
static inline intptr_t leesSchermhoogte(void) { return doeGebruikersaanroep(22, 1, 0, 0, 0, 0, 0); }
static inline intptr_t wachtOpSchermtoets(void) {
    intptr_t resultaat = doeGebruikersaanroep(16, 0, 0, 0, 0, 0, 0);
    if (resultaat < 0) return resultaat;
    do { resultaat = doeGebruikersaanroep(16, 1, 0, 0, 0, 0, 0); } while (resultaat == -11);
    doeGebruikersaanroep(16, 2, 0, 0, 0, 0, 0);
    return resultaat;
}
static inline intptr_t gebruiker_argument_AANTAL(void) { return doeGebruikersaanroep(15, UINTPTR_MAX, 0, 0, 0, 0, 0); }
static inline intptr_t gebruiker_argument(unsigned INDEX, char *Inhoud_WAARDE, size_t Grootte) {
    return doeGebruikersaanroep(15, INDEX, (uintptr_t)Inhoud_WAARDE, Grootte, 0, 0, 0);
}
#endif
