#include "../../Именование/ИменаСвязыванияМашинногоКода.h"
#ifndef собственный_сеть_компилятор_Заголовок
#define собственный_сеть_компилятор_Заголовок
#include <stdint.h>
#include <stddef.h>
#define LWIP_NO_INTTYPES_H 1
#define LWIP_NO_CTYPE_H 1
#define LWIP_PLATFORM_DIAG(координата_X) ((void)0)
extern void аварийнаяОстановкаЯдра(const char *) __attribute__((noreturn));
#define LWIP_PLATFORM_ASSERT(координата_X) аварийнаяОстановкаЯдра(координата_X)
#endif
