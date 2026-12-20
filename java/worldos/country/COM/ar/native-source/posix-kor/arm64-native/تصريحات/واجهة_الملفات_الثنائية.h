#ifndef JKOROS_ARM64_NATIVE_FILE_H
#define JKOROS_ARM64_NATIVE_FILE_H
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t نوع_نتيجة_الدخل_والخرج;
typedef size_t نوع_عدد_البايتات;
typedef int64_t ملف_إزاحة_نوع;
int *pk_errno_location(void);
int pk_open(const char *مسار, int فتح_إعدادات, ...);
نوع_نتيجة_الدخل_والخرج pk_read(int fd, void *بيانات, size_t count);
نوع_نتيجة_الدخل_والخرج pk_write(int fd, const void *بيانات, size_t count);
int pk_close(int fd);
ملف_إزاحة_نوع pk_lseek(int fd, ملف_إزاحة_نوع إزاحة_قيمة, int يبحث_نقطة_الأصل);
int pk_unlink(const char *مسار);
int pk_ftruncate(int fd, ملف_إزاحة_نوع حجم);
int pk_fsync(int fd);
int pk_size(int fd);
int فتح_ملف(const char *مسار, int أسلوب_الوضع, ...);
نوع_نتيجة_الدخل_والخرج يقرأ_ملف_بيانات(int ملف, void *بيانات, size_t عدد_العناصر);
نوع_نتيجة_الدخل_والخرج كتابة_ملف_بيانات(int ملف, const void *بيانات, size_t عدد_العناصر);
int يغلق_ملف(int ملف);
ملف_إزاحة_نوع يبحث_ملف(int ملف, ملف_إزاحة_نوع بُعْد, int يعرض_جذر);
int يزيل_ملف_إدخال_اسم(const char *مسار);
int ضبط_طول_الملف(int ملف, ملف_إزاحة_نوع حجم);
int تثبيت_تخزين_الملفات(int ملف);
int حجم_الملف(int ملف);
#ifdef __cplusplus
}
#endif
#define رقم_الخطأ (*pk_errno_location())
#define للقراءة_فقط_قيمة 0
#define قيمة_الكتابة_فقط 1
#define مقروء_مكتوب 2
#define إنشاء_عند_الغياب 0x40
#define إنشاء_ملف_جديد 0xc0
#define يقتطع_المحتويات 0x200
#define إلحاق_بالنهاية 0x400
#define من_البداية 0
#define حديث_جذر 1
#define إنهاء_مكالمة_نقطة_الأصل 2
#endif
