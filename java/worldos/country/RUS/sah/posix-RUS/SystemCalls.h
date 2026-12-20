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
        mode_t Туруоруулар = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Туруоруулар);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Билэ, void *data, size_t Кээмэйэ) {
    return (read)(Билэ, data, Кээмэйэ);
}

static inline ssize_t SystemCalls_write(int Билэ, const void *data, size_t Кээмэйэ) {
    return (write)(Билэ, data, Кээмэйэ);
}

static inline int SystemCalls_close(int Билэ) {
    return (close)(Билэ);
}

static inline off_t seek(int Билэ, off_t position, int mode) {
    return (lseek)(Билэ, position, mode);
}

static inline int SystemCalls_sync(int Билэ) {
    return (fsync)(Билэ);
}

static inline int Билэни_сот(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Билэ, const struct sockaddr *address, socklen_t Кээмэйэ) {
    return (connect)(Билэ, address, Кээмэйэ);
}
