#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int کھولیں(const char *راستہ_2, int فائل_کھولنے_کا_طریقہ, ...) {
    if ((فائل_کھولنے_کا_طریقہ & O_CREAT)
#ifdef O_TMPFILE
        || (فائل_کھولنے_کا_طریقہ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list دلائل;
        va_start(دلائل, فائل_کھولنے_کا_طریقہ);
        mode_t ترتیبات = va_arg(دلائل, mode_t);
        va_end(دلائل);
        return (open)(راستہ_2, فائل_کھولنے_کا_طریقہ, ترتیبات);
    }
    return (open)(راستہ_2, فائل_کھولنے_کا_طریقہ);
}

static inline ssize_t پڑھیں(int فائل_کا_نام, void *کوائف, size_t حجم) {
    return (read)(فائل_کا_نام, کوائف, حجم);
}

static inline ssize_t لکھیں(int فائل_کا_نام, const void *کوائف, size_t حجم) {
    return (write)(فائل_کا_نام, کوائف, حجم);
}

static inline int بند_کریں(int فائل_کا_نام) {
    return (close)(فائل_کا_نام);
}

static inline off_t فائل_میں_مقام_بدلیں(int فائل_کا_نام, off_t مقام, int فائل_کھولنے_کا_طریقہ) {
    return (lseek)(فائل_کا_نام, مقام, فائل_کھولنے_کا_طریقہ);
}

static inline int فائل_ہم_وقت_کریں(int فائل_کا_نام) {
    return (fsync)(فائل_کا_نام);
}

static inline int حذف_کریں(const char *راستہ_2) {
    return (unlink)(راستہ_2);
}

static inline int متصل_ہوں(int فائل_کا_نام, const struct sockaddr *نیٹ_ورک_پتا, socklen_t حجم) {
    return (connect)(فائل_کا_نام, نیٹ_ورک_پتا, حجم);
}
