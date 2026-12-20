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
        mode_t Konfigirasyon = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Konfigirasyon);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fichye, void *data, size_t size) {
    return (read)(Fichye, data, size);
}

static inline ssize_t SystemCalls_write(int Fichye, const void *data, size_t size) {
    return (write)(Fichye, data, size);
}

static inline int SystemCalls_close(int Fichye) {
    return (close)(Fichye);
}

static inline off_t seek(int Fichye, off_t position, int mode) {
    return (lseek)(Fichye, position, mode);
}

static inline int SystemCalls_sync(int Fichye) {
    return (fsync)(Fichye);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fichye, const struct sockaddr *address, socklen_t size) {
    return (connect)(Fichye, address, size);
}
