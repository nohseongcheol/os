#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int فتح_ملف(const char *ملف_إدخال_اسم, int فتح_إعدادات, ...);
int فتح_ملف_e47823fb(const char *ملف_إدخال_اسم, mode_t منح_الإذن);
ssize_t يقرأ_ملف_بيانات(int واصف_الملف, void *بيانات, size_t عدد_البايتات);
ssize_t كتابة_ملف_بيانات(int واصف_الملف, const void *بيانات, size_t عدد_البايتات);
int يغلق_ملف(int واصف_الملف);
off_t يبحث_ملف(int واصف_الملف, off_t إزاحة_قيمة, int يعرض_جذر);
int مضاعفة_واصف_الملف(int واصف_الملف);
int مضاعفة_واصف_الملف_في_الموضع(int واصف_الملف, int الواصف_الجديد);
int يزيل_ملف_إدخال_اسم(const char *ملف_إدخال_اسم);
int ضبط_طول_الملف(int واصف_الملف, off_t عدد_البايتات);
int تثبيت_تخزين_الملفات(int واصف_الملف);
int يقرأ_ملف_توفر(int واصف_الملف, struct stat *حالة_قيمة);
int التحكم_بواصف_الملف(int واصف_الملف, int أمر, ...);
#ifdef __cplusplus
}
#endif
#define للقراءة_فقط_قيمة O_RDONLY
#define قيمة_الكتابة_فقط O_WRONLY
#define مقروء_مكتوب O_RDWR
#define إنشاء_عند_الغياب O_CREAT
#define إنشاء_ملف_جديد (O_CREAT | O_EXCL)
#define يقتطع_المحتويات O_TRUNC
#define إلحاق_بالنهاية O_APPEND
#define تجاوز_الانتظار O_NONBLOCK
#define من_البداية SEEK_SET
#define حديث_جذر SEEK_CUR
#define إنهاء_مكالمة_نقطة_الأصل SEEK_END
#define حالة_الملف stat
typedef size_t نوع_عدد_البايتات;
typedef ssize_t نوع_نتيجة_الدخل_والخرج;
typedef off_t ملف_إزاحة_نوع;
#endif
