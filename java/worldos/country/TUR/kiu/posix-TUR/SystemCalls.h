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
        mode_t settings = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, settings);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Dosya, void *data, size_t Ebad) {
    return (read)(Dosya, data, Ebad);
}

static inline ssize_t SystemCalls_write(int Dosya, const void *data, size_t Ebad) {
    return (write)(Dosya, data, Ebad);
}

static inline int SystemCalls_close(int Dosya) {
    return (close)(Dosya);
}

static inline off_t seek(int Dosya, off_t position, int mode) {
    return (lseek)(Dosya, position, mode);
}

static inline int SystemCalls_sync(int Dosya) {
    return (fsync)(Dosya);
}

static inline int Dosya_bestere(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Dosya, const struct sockaddr *address, socklen_t Ebad) {
    return (connect)(Dosya, address, Ebad);
}
