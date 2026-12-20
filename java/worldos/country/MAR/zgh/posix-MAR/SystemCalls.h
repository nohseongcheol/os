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
        mode_t ⵜⵉⵙⵖⴰⵍ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ⵜⵉⵙⵖⴰⵍ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ⴰⴼⴰⵢⵍⵓ, void *data, size_t size) {
    return (read)(ⴰⴼⴰⵢⵍⵓ, data, size);
}

static inline ssize_t SystemCalls_write(int ⴰⴼⴰⵢⵍⵓ, const void *data, size_t size) {
    return (write)(ⴰⴼⴰⵢⵍⵓ, data, size);
}

static inline int SystemCalls_close(int ⴰⴼⴰⵢⵍⵓ) {
    return (close)(ⴰⴼⴰⵢⵍⵓ);
}

static inline off_t seek(int ⴰⴼⴰⵢⵍⵓ, off_t position, int mode) {
    return (lseek)(ⴰⴼⴰⵢⵍⵓ, position, mode);
}

static inline int SystemCalls_sync(int ⴰⴼⴰⵢⵍⵓ) {
    return (fsync)(ⴰⴼⴰⵢⵍⵓ);
}

static inline int ⴽⴽⵙ_ⴰⴼⴰⵢⵍⵓ(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ⴰⴼⴰⵢⵍⵓ, const struct sockaddr *address, socklen_t size) {
    return (connect)(ⴰⴼⴰⵢⵍⵓ, address, size);
}
