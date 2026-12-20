#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Sazlawlar = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Sazlawlar);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fayl_beti, void *data, size_t Kólem) {
    return (read)(Fayl_beti, data, Kólem);
}

static inline ssize_t SystemCalls_write(int Fayl_beti, const void *data, size_t Kólem) {
    return (write)(Fayl_beti, data, Kólem);
}

static inline int SystemCalls_close(int Fayl_beti) {
    return (close)(Fayl_beti);
}

static inline off_t seek(int Fayl_beti, off_t position, int mode) {
    return (lseek)(Fayl_beti, position, mode);
}

static inline int SystemCalls_sync(int Fayl_beti) {
    return (fsync)(Fayl_beti);
}

static inline int Fayldı_óshiriw(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fayl_beti, const struct sockaddr *address, socklen_t Kólem) {
    return (connect)(Fayl_beti, address, Kólem);
}
