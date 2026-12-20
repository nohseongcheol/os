#include <واجهة_الملفات_الثنائية.h>
#include "حدود_الاستدعاء.h"

int رقم_الخطأ;
int نتيجة_الاستدعاء(int نتيجة) {
    if (نتيجة < 0) { رقم_الخطأ = -نتيجة; return -1; }
    return نتيجة;
}
int فتح_ملف(const char *ملف_إدخال_اسم, int فتح_إعدادات, ...) {
    mode_t منح_الإذن = 0;
    if (فتح_إعدادات & O_CREAT) {
        __builtin_va_list وسائط;
        __builtin_va_start(وسائط, فتح_إعدادات);
        منح_الإذن = __builtin_va_arg(وسائط, mode_t);
        __builtin_va_end(وسائط);
    }
    return نتيجة_الاستدعاء(jkoros_syscall(30, (int)ملف_إدخال_اسم, فتح_إعدادات, منح_الإذن, 0, 0));
}
int فتح_ملف_e47823fb(const char *ملف_إدخال_اسم, mode_t منح_الإذن) { return فتح_ملف(ملف_إدخال_اسم, O_WRONLY | O_CREAT | O_TRUNC, منح_الإذن); }
ssize_t يقرأ_ملف_بيانات(int واصف_الملف, void *بيانات, size_t عدد_البايتات) {
    return نتيجة_الاستدعاء(jkoros_syscall(31, واصف_الملف, (int)بيانات, عدد_البايتات, 0, 0));
}
ssize_t كتابة_ملف_بيانات(int واصف_الملف, const void *بيانات, size_t عدد_البايتات) {
    return نتيجة_الاستدعاء(jkoros_syscall(32, واصف_الملف, (int)بيانات, عدد_البايتات, 0, 0));
}
int يغلق_ملف(int واصف_الملف) { return نتيجة_الاستدعاء(jkoros_syscall(33, واصف_الملف, 0, 0, 0, 0)); }
off_t يبحث_ملف(int واصف_الملف, off_t إزاحة_قيمة, int يعرض_جذر) {
    return نتيجة_الاستدعاء(jkoros_syscall(34, واصف_الملف, إزاحة_قيمة, يعرض_جذر, 0, 0));
}
int مضاعفة_واصف_الملف(int واصف_الملف) { return نتيجة_الاستدعاء(jkoros_syscall(35, واصف_الملف, 0, 0, 0, 0)); }
int مضاعفة_واصف_الملف_في_الموضع(int واصف_الملف, int الواصف_الجديد) { return نتيجة_الاستدعاء(jkoros_syscall(36, واصف_الملف, الواصف_الجديد, 0, 0, 0)); }
int يقرأ_ملف_توفر(int واصف_الملف, struct stat *حالة_قيمة) { return نتيجة_الاستدعاء(jkoros_syscall(37, واصف_الملف, (int)حالة_قيمة, 0, 0, 0)); }
int يزيل_ملف_إدخال_اسم(const char *ملف_إدخال_اسم) { return نتيجة_الاستدعاء(jkoros_syscall(38, (int)ملف_إدخال_اسم, 0, 0, 0, 0)); }
int ضبط_طول_الملف(int واصف_الملف, off_t عدد_البايتات) { return نتيجة_الاستدعاء(jkoros_syscall(39, واصف_الملف, عدد_البايتات, 0, 0, 0)); }
int تثبيت_تخزين_الملفات(int واصف_الملف) { return نتيجة_الاستدعاء(jkoros_syscall(47, واصف_الملف, 0, 0, 0, 0)); }
int التحكم_بواصف_الملف(int واصف_الملف, int أمر, ...) {
    int قيمة = 0;
    if (أمر == F_DUPFD || أمر == F_DUPFD_CLOEXEC || أمر == F_SETFD || أمر == F_SETFL) {
        __builtin_va_list وسائط;
        __builtin_va_start(وسائط, أمر); قيمة = __builtin_va_arg(وسائط, int); __builtin_va_end(وسائط);
    }
    return نتيجة_الاستدعاء(jkoros_syscall(40, واصف_الملف, أمر, قيمة, 0, 0));
}

int open(const char *ملف_إدخال_اسم, int فتح_إعدادات, ...) {
    mode_t منح_الإذن = 0;
    if (فتح_إعدادات & O_CREAT) {
        __builtin_va_list وسائط;
        __builtin_va_start(وسائط, فتح_إعدادات);
        منح_الإذن = __builtin_va_arg(وسائط, mode_t);
        __builtin_va_end(وسائط);
    }
    return فتح_ملف(ملف_إدخال_اسم, فتح_إعدادات, منح_الإذن);
}
int creat(const char *ملف_إدخال_اسم, mode_t منح_الإذن) {
    return فتح_ملف_e47823fb(ملف_إدخال_اسم, منح_الإذن);
}
ssize_t read(int واصف_الملف, void *بيانات, size_t عدد_البايتات) {
    return يقرأ_ملف_بيانات(واصف_الملف, بيانات, عدد_البايتات);
}
ssize_t write(int واصف_الملف, const void *بيانات, size_t عدد_البايتات) {
    return كتابة_ملف_بيانات(واصف_الملف, بيانات, عدد_البايتات);
}
int close(int واصف_الملف) {
    return يغلق_ملف(واصف_الملف);
}
off_t lseek(int واصف_الملف, off_t إزاحة_قيمة, int يعرض_جذر) {
    return يبحث_ملف(واصف_الملف, إزاحة_قيمة, يعرض_جذر);
}
int dup(int واصف_الملف) {
    return مضاعفة_واصف_الملف(واصف_الملف);
}
int dup2(int واصف_الملف, int الواصف_الجديد) {
    return مضاعفة_واصف_الملف_في_الموضع(واصف_الملف, الواصف_الجديد);
}
int unlink(const char *ملف_إدخال_اسم) {
    return يزيل_ملف_إدخال_اسم(ملف_إدخال_اسم);
}
int ftruncate(int واصف_الملف, off_t عدد_البايتات) {
    return ضبط_طول_الملف(واصف_الملف, عدد_البايتات);
}
int fsync(int واصف_الملف) {
    return تثبيت_تخزين_الملفات(واصف_الملف);
}
int fstat(int واصف_الملف, struct stat *حالة_قيمة) {
    return يقرأ_ملف_توفر(واصف_الملف, حالة_قيمة);
}
int fcntl(int واصف_الملف, int أمر, ...) {
    int قيمة = 0;
    if (أمر == F_DUPFD || أمر == F_DUPFD_CLOEXEC || أمر == F_SETFD || أمر == F_SETFL) {
        __builtin_va_list وسائط;
        __builtin_va_start(وسائط, أمر); قيمة = __builtin_va_arg(وسائط, int); __builtin_va_end(وسائط);
    }
    return التحكم_بواصف_الملف(واصف_الملف, أمر, قيمة);
}
