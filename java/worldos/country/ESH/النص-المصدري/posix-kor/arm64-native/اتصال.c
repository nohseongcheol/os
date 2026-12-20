#include "واجهة_الملفات_الثنائية.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int result(int قيمة) {
    if (قيمة < 0) { رقم_الخطأ = -قيمة; return -1; }
    return قيمة;
}
static int إرسال_المسار_إلى_النواة(const char *مسار) {
    if (!مسار) return result(-14);
    size_t length = 0;
    while (length < 64 && مسار[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t منخفض_قيمة = 0; منخفض_قيمة < length; منخفض_قيمة++)
        if (result(jfs_path_byte(منخفض_قيمة, (unsigned char)مسار[منخفض_قيمة])) < 0) return -1;
    return 0;
}
int فتح_ملف(const char *مسار, int فتح_إعدادات, ...) {
    // حديث_عنصر 파일에는 أذونات 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (إرسال_المسار_إلى_النواة(مسار) < 0) return -1;
    return result(jfs_open(فتح_إعدادات));
}
نوع_نتيجة_الدخل_والخرج يقرأ_ملف_بيانات(int fd, void *بيانات, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!بيانات && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *بيانات_منصب = بيانات;
    size_t done = 0;
    while (done < count) {
        int قيمة = jfs_read(fd);
        if (قيمة < 0) return done ? (نوع_نتيجة_الدخل_والخرج)done : result(قيمة);
        if (قيمة == 256) break;
        بيانات_منصب[done++] = قيمة;
    }
    return done;
}
نوع_نتيجة_الدخل_والخرج كتابة_ملف_بيانات(int fd, const void *بيانات, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!بيانات && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *بيانات_منصب = بيانات;
    size_t done = 0;
    while (done < count) {
        int قيمة = jfs_write(fd, بيانات_منصب[done]);
        if (قيمة < 0) return done ? (نوع_نتيجة_الدخل_والخرج)done : result(قيمة);
        done++;
    }
    return done;
}
int يغلق_ملف(int fd) { return result(jfs_close(fd)); }
ملف_إزاحة_نوع يبحث_ملف(int fd, ملف_إزاحة_نوع إزاحة_قيمة, int يبحث_نقطة_الأصل) {
    if (إزاحة_قيمة < -16384 || إزاحة_قيمة > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)إزاحة_قيمة, يبحث_نقطة_الأصل));
}
int يزيل_ملف_إدخال_اسم(const char *مسار) { return إرسال_المسار_إلى_النواة(مسار) < 0 ? -1 : result(jfs_unlink()); }
int ضبط_طول_الملف(int fd, ملف_إزاحة_نوع حجم) {
    if (حجم < 0 || حجم > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)حجم));
}
int تثبيت_تخزين_الملفات(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 قيمة_الخطأ_المنطقي 응답하지 않는다.
}
int حجم_الملف(int fd) { return result(jfs_size(fd)); }

/* ملف 함수도 독립된 العربية دالة_قيمة 심볼로 제공한다. */
int pk_open(const char *مسار,int أسلوب_الوضع,...) { return فتح_ملف(مسار,أسلوب_الوضع); }
نوع_نتيجة_الدخل_والخرج pk_read(int ملف,void *بيانات,size_t عدد_العناصر) { return يقرأ_ملف_بيانات(ملف,بيانات,عدد_العناصر); }
نوع_نتيجة_الدخل_والخرج pk_write(int ملف,const void *بيانات,size_t عدد_العناصر) { return كتابة_ملف_بيانات(ملف,بيانات,عدد_العناصر); }
int pk_close(int ملف) { return يغلق_ملف(ملف); }
ملف_إزاحة_نوع pk_lseek(int ملف,ملف_إزاحة_نوع بُعْد,int يعرض_جذر) { return يبحث_ملف(ملف,بُعْد,يعرض_جذر); }
int pk_unlink(const char *مسار) { return يزيل_ملف_إدخال_اسم(مسار); }
int pk_ftruncate(int ملف,ملف_إزاحة_نوع حجم) { return ضبط_طول_الملف(ملف,حجم); }
int pk_fsync(int ملف) { return تثبيت_تخزين_الملفات(ملف); }
int pk_size(int ملف) { return حجم_الملف(ملف); }
