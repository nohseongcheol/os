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
        mode_t Ensadīnsenei = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Ensadīnsenei);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Zūrbrukis, void *data, size_t Debban) {
    return (read)(Zūrbrukis, data, Debban);
}

static inline ssize_t SystemCalls_write(int Zūrbrukis, const void *data, size_t Debban) {
    return (write)(Zūrbrukis, data, Debban);
}

static inline int SystemCalls_close(int Zūrbrukis) {
    return (close)(Zūrbrukis);
}

static inline off_t seek(int Zūrbrukis, off_t position, int mode) {
    return (lseek)(Zūrbrukis, position, mode);
}

static inline int SystemCalls_sync(int Zūrbrukis) {
    return (fsync)(Zūrbrukis);
}

static inline int Āupausinais_zūrbrukin(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Zūrbrukis, const struct sockaddr *address, socklen_t Debban) {
    return (connect)(Zūrbrukis, address, Debban);
}
