#ifndef أصلي_مستخدم_يتصل_عنوان
#define أصلي_مستخدم_يتصل_عنوان
#include <stdint.h>
#include <stddef.h>
// JKOROS ABI v1: x8=استدعاء فهرس, x0..x5=وسائط, x0=نتيجة/قيمة_سالبة خطأ. Linux ABI 아님.
static inline intptr_t استدعاء_شفرة_المستخدم(uintptr_t فهرس, uintptr_t المعامل_الأول, uintptr_t المعامل_الثاني, uintptr_t المعامل_الثالث,
                                uintptr_t المعامل_الرابع, uintptr_t المعامل_الخامس, uintptr_t المعامل_السادس) {
    register uintptr_t سجل_صفر __asm__("x0") = المعامل_الأول;
    register uintptr_t المسجل_الأول __asm__("x1") = المعامل_الثاني;
    register uintptr_t المسجل_الثاني __asm__("x2") = المعامل_الثالث;
    register uintptr_t المسجل_الثالث __asm__("x3") = المعامل_الرابع;
    register uintptr_t المسجل_الرابع __asm__("x4") = المعامل_الخامس;
    register uintptr_t المسجل_الخامس __asm__("x5") = المعامل_السادس;
    register uintptr_t المسجل_الثامن __asm__("x8") = فهرس;
    __asm__ volatile("svc #0" : "+r"(سجل_صفر) : "r"(المسجل_الأول), "r"(المسجل_الثاني), "r"(المسجل_الثالث), "r"(المسجل_الرابع), "r"(المسجل_الخامس), "r"(المسجل_الثامن) : "memory", "cc");
    return (intptr_t)سجل_صفر;
}
static inline intptr_t مستطيل_الشاشة(unsigned الإحداثي_س, unsigned الزر_Y_إحداثيات, unsigned قيمة_العرض_المطلوب, unsigned مطلوب_ارتفاع_قيمة, unsigned لون_RGB) {
    return استدعاء_شفرة_المستخدم(13, الإحداثي_س, الزر_Y_إحداثيات, لون_RGB, قيمة_العرض_المطلوب, مطلوب_ارتفاع_قيمة, 0);
}
static inline intptr_t مستخدم_ذاكرة_إنهاء_مكالمة(uintptr_t النهاية) { return استدعاء_شفرة_المستخدم(8, النهاية, 0, 0, 0, 0, 0); }
static inline intptr_t قراءة_عرض_الشاشة(void) { return استدعاء_شفرة_المستخدم(22, 0, 0, 0, 0, 0, 0); }
static inline intptr_t قراءة_ارتفاع_الشاشة(void) { return استدعاء_شفرة_المستخدم(22, 1, 0, 0, 0, 0, 0); }
static inline intptr_t انتظار_مفتاح_الشاشة(void) {
    intptr_t نتيجة = استدعاء_شفرة_المستخدم(16, 0, 0, 0, 0, 0, 0);
    if (نتيجة < 0) return نتيجة;
    do { نتيجة = استدعاء_شفرة_المستخدم(16, 1, 0, 0, 0, 0, 0); } while (نتيجة == -11);
    استدعاء_شفرة_المستخدم(16, 2, 0, 0, 0, 0, 0);
    return نتيجة;
}
static inline intptr_t عدد_وسائط_المستخدم(void) { return استدعاء_شفرة_المستخدم(15, UINTPTR_MAX, 0, 0, 0, 0, 0); }
static inline intptr_t مستخدم_وسيطة(unsigned فهرس, char *محتوى_قيمة, size_t حجم) {
    return استدعاء_شفرة_المستخدم(15, فهرس, (uintptr_t)محتوى_قيمة, حجم, 0, 0, 0);
}
#endif
