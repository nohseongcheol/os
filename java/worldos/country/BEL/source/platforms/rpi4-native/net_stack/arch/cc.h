#include "../../naamgeving/koppelnamenVanMachinecode.h"
#ifndef systeemeigen_net_compiler_header
#define systeemeigen_net_compiler_header
#include <stdint.h>
#include <stddef.h>
#define LWIP_NO_INTTYPES_H 1
#define LWIP_NO_CTYPE_H 1
#define LWIP_PLATFORM_DIAG(x_coördinaat) ((void)0)
extern void kernelpaniek(const char *) __attribute__((noreturn));
#define LWIP_PLATFORM_ASSERT(x_coördinaat) kernelpaniek(x_coördinaat)
#endif
