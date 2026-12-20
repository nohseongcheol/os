#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Ochish(const char *yo_l, int Rejim, ...) {
    if ((Rejim & O_CREAT)
#ifdef O_TMPFILE
        || (Rejim & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Rejim);
        mode_t Moslamalar = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(yo_l, Rejim, Moslamalar);
    }
    return (open)(yo_l, Rejim);
}

static inline ssize_t Oʻqish(int Fayl, void *ma_lumotlar, size_t Hajmi) {
    return (read)(Fayl, ma_lumotlar, Hajmi);
}

static inline ssize_t Yozish(int Fayl, const void *ma_lumotlar, size_t Hajmi) {
    return (write)(Fayl, ma_lumotlar, Hajmi);
}

static inline int Yopish(int Fayl) {
    return (close)(Fayl);
}

static inline off_t seek(int Fayl, off_t Holati, int Rejim) {
    return (lseek)(Fayl, Holati, Rejim);
}

static inline int SystemCalls_sync(int Fayl) {
    return (fsync)(Fayl);
}

static inline int Olib_tashlash(const char *yo_l) {
    return (unlink)(yo_l);
}

static inline int Ulanish(int Fayl, const struct sockaddr *address, socklen_t Hajmi) {
    return (connect)(Fayl, address, Hajmi);
}
