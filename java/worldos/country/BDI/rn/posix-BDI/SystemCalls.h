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
        mode_t Imiterere = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Imiterere);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Dosiye, void *data, size_t size) {
    return (read)(Dosiye, data, size);
}

static inline ssize_t SystemCalls_write(int Dosiye, const void *data, size_t size) {
    return (write)(Dosiye, data, size);
}

static inline int SystemCalls_close(int Dosiye) {
    return (close)(Dosiye);
}

static inline off_t seek(int Dosiye, off_t position, int mode) {
    return (lseek)(Dosiye, position, mode);
}

static inline int SystemCalls_sync(int Dosiye) {
    return (fsync)(Dosiye);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Dosiye, const struct sockaddr *address, socklen_t size) {
    return (connect)(Dosiye, address, size);
}
