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
        mode_t Poŋgilanɛ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Poŋgilanɛ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Mambo, void *data, size_t size) {
    return (read)(Mambo, data, size);
}

static inline ssize_t SystemCalls_write(int Mambo, const void *data, size_t size) {
    return (write)(Mambo, data, size);
}

static inline int SystemCalls_close(int Mambo) {
    return (close)(Mambo);
}

static inline off_t seek(int Mambo, off_t position, int mode) {
    return (lseek)(Mambo, position, mode);
}

static inline int SystemCalls_sync(int Mambo) {
    return (fsync)(Mambo);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Mambo, const struct sockaddr *address, socklen_t size) {
    return (connect)(Mambo, address, size);
}
