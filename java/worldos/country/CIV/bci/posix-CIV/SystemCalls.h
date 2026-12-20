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
        mode_t Liké_siésiélè_moun = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Liké_siésiélè_moun);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Floua, void *data, size_t Sounzoulè) {
    return (read)(Floua, data, Sounzoulè);
}

static inline ssize_t SystemCalls_write(int Floua, const void *data, size_t Sounzoulè) {
    return (write)(Floua, data, Sounzoulè);
}

static inline int SystemCalls_close(int Floua) {
    return (close)(Floua);
}

static inline off_t seek(int Floua, off_t position, int mode) {
    return (lseek)(Floua, position, mode);
}

static inline int SystemCalls_sync(int Floua) {
    return (fsync)(Floua);
}

static inline int Nounnoun_floua_nga(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Floua, const struct sockaddr *address, socklen_t Sounzoulè) {
    return (connect)(Floua, address, Sounzoulè);
}
