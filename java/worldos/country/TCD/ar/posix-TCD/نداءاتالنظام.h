#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int فتح(const char *مسار, int نمط, ...) {
    if ((نمط & O_CREAT)
#ifdef O_TMPFILE
        || (نمط & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list وسائط;
        va_start(وسائط, نمط);
        mode_t إعدادات = va_arg(وسائط, mode_t);
        va_end(وسائط);
        return (open)(مسار, نمط, إعدادات);
    }
    return (open)(مسار, نمط);
}

static inline ssize_t قراءة(int ملف, void *بيانات, size_t حجم) {
    return (read)(ملف, بيانات, حجم);
}

static inline ssize_t كتابة(int ملف, const void *بيانات, size_t حجم) {
    return (write)(ملف, بيانات, حجم);
}

static inline int إغلاق(int ملف) {
    return (close)(ملف);
}

static inline off_t نقلالموضع(int ملف, off_t موضع, int نمط) {
    return (lseek)(ملف, موضع, نمط);
}

static inline int مزامنة(int ملف) {
    return (fsync)(ملف);
}

static inline int إزالة(const char *مسار) {
    return (unlink)(مسار);
}

static inline int اتصال(int ملف, const struct sockaddr *عنوان, socklen_t حجم) {
    return (connect)(ملف, عنوان, حجم);
}
