#include "../../التسمية/أسماء_الربط_الآلي.h"
#ifndef أصلي_شبكة_محول_برمجي_عنوان
#define أصلي_شبكة_محول_برمجي_عنوان
#include <stdint.h>
#include <stddef.h>
#define LWIP_NO_INTTYPES_H 1
#define LWIP_NO_CTYPE_H 1
#define LWIP_PLATFORM_DIAG(الإحداثي_س) ((void)0)
extern void عطل_النواة_القاتل(const char *) __attribute__((noreturn));
#define LWIP_PLATFORM_ASSERT(الإحداثي_س) عطل_النواة_القاتل(الإحداثي_س)
#endif
