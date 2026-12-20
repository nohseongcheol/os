#include "../../Nomenclatura/NomesDeLigaçãoMáquina.h"
#ifndef nativo_rede_compilador_Cabeçalho
#define nativo_rede_compilador_Cabeçalho
#include <stdint.h>
#include <stddef.h>
#define LWIP_NO_INTTYPES_H 1
#define LWIP_NO_CTYPE_H 1
#define LWIP_PLATFORM_DIAG(coordenada_X) ((void)0)
extern void falhaFatalDoNúcleo(const char *) __attribute__((noreturn));
#define LWIP_PLATFORM_ASSERT(coordenada_X) falhaFatalDoNúcleo(coordenada_X)
#endif
