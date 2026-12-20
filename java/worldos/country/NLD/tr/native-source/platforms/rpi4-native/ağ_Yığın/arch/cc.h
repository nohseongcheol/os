#include "../../adlandırma/makineBağlantıAdları.h"
#ifndef yerel_ağ_derleyici_Başlık
#define yerel_ağ_derleyici_Başlık
#include <stdint.h>
#include <stddef.h>
#define LWIP_NO_INTTYPES_H 1
#define LWIP_NO_CTYPE_H 1
#define LWIP_PLATFORM_DIAG(x_koordinatı) ((void)0)
extern void çekirdekPaniği(const char *) __attribute__((noreturn));
#define LWIP_PLATFORM_ASSERT(x_koordinatı) çekirdekPaniği(x_koordinatı)
#endif
