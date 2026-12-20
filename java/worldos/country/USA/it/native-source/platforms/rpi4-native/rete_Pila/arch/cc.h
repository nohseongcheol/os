#include "../../Denominazione/NomiDiCollegamentoMacchina.h"
#ifndef nativo_rete_compilatore_Intestazione
#define nativo_rete_compilatore_Intestazione
#include <stdint.h>
#include <stddef.h>
#define LWIP_NO_INTTYPES_H 1
#define LWIP_NO_CTYPE_H 1
#define LWIP_PLATFORM_DIAG(coordinata_x) ((void)0)
extern void erroreFataleDelNucleo(const char *) __attribute__((noreturn));
#define LWIP_PLATFORM_ASSERT(coordinata_x) erroreFataleDelNucleo(coordinata_x)
#endif
