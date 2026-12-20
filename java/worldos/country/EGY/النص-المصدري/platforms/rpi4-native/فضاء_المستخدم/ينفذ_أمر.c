#include "../التسمية/أسماء_الربط_الآلي.h"
#include "استدعاء.h"
typedef void (*طريقة_التهيئة)(void);
extern طريقة_التهيئة __init_array_start[], __init_array_end[], __fini_array_start[], __fini_array_end[];
extern int بدء_مستخدم_تطبيق(int);
int مستخدم_بدء(int القيمة_الممررة) {
    for (طريقة_التهيئة *بيانات_منصب = __init_array_start; بيانات_منصب < __init_array_end; بيانات_منصب++) (*بيانات_منصب)();
    int نتيجة = بدء_مستخدم_تطبيق(القيمة_الممررة);
    for (طريقة_التهيئة *بيانات_منصب = __fini_array_end; بيانات_منصب != __fini_array_start;) (*--بيانات_منصب)();
    return نتيجة;
}
void *memset(void *بيانات_منصب, int قيمة, size_t عدد_المدخلات_المسجلة) { unsigned char *وجهة_بيانات = بيانات_منصب; while (عدد_المدخلات_المسجلة--) *وجهة_بيانات++ = قيمة; return بيانات_منصب; }
void *memcpy(void *وجهة_بيانات, const void *سلسلة_بيانات, size_t عدد_المدخلات_المسجلة) { unsigned char *القيمة_الأولى = وجهة_بيانات; const unsigned char *القيمة_الثانية = سلسلة_بيانات; while (عدد_المدخلات_المسجلة--) *القيمة_الأولى++ = *القيمة_الثانية++; return وجهة_بيانات; }

extern __typeof__(مستخدم_بدء) user_start __attribute__((alias("مستخدم_بدء")));
