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
        mode_t ᱥᱟᱡᱟᱣᱠᱚ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ᱥᱟᱡᱟᱣᱠᱚ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ᱨᱮᱫ, void *data, size_t size) {
    return (read)(ᱨᱮᱫ, data, size);
}

static inline ssize_t SystemCalls_write(int ᱨᱮᱫ, const void *data, size_t size) {
    return (write)(ᱨᱮᱫ, data, size);
}

static inline int SystemCalls_close(int ᱨᱮᱫ) {
    return (close)(ᱨᱮᱫ);
}

static inline off_t seek(int ᱨᱮᱫ, off_t position, int mode) {
    return (lseek)(ᱨᱮᱫ, position, mode);
}

static inline int SystemCalls_sync(int ᱨᱮᱫ) {
    return (fsync)(ᱨᱮᱫ);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ᱨᱮᱫ, const struct sockaddr *address, socklen_t size) {
    return (connect)(ᱨᱮᱫ, address, size);
}
