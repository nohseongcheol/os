#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ખોલો(const char *પથ, int સ્થિતિ, ...) {
    if ((સ્થિતિ & O_CREAT)
#ifdef O_TMPFILE
        || (સ્થિતિ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list દલીલો;
        va_start(દલીલો, સ્થિતિ);
        mode_t સુયોજના = va_arg(દલીલો, mode_t);
        va_end(દલીલો);
        return (open)(પથ, સ્થિતિ, સુયોજના);
    }
    return (open)(પથ, સ્થિતિ);
}

static inline ssize_t વાંચો(int ફાઈલ, void *ડેટા, size_t માપ) {
    return (read)(ફાઈલ, ડેટા, માપ);
}

static inline ssize_t લખો(int ફાઈલ, const void *ડેટા, size_t માપ) {
    return (write)(ફાઈલ, ડેટા, માપ);
}

static inline int બંધ_કરો(int ફાઈલ) {
    return (close)(ફાઈલ);
}

static inline off_t ફાઇલનુંસ્થાનબદલો(int ફાઈલ, off_t સ્થાન, int સ્થિતિ) {
    return (lseek)(ફાઈલ, સ્થાન, સ્થિતિ);
}

static inline int ફાઇલસમન્વિતકરો(int ફાઈલ) {
    return (fsync)(ફાઈલ);
}

static inline int દૂર_કરો(const char *પથ) {
    return (unlink)(પથ);
}

static inline int સંપર્ક_કરો(int ફાઈલ, const struct sockaddr *નેટવર્ક_સરનામું, socklen_t માપ) {
    return (connect)(ફાઈલ, નેટવર્ક_સરનામું, માપ);
}
