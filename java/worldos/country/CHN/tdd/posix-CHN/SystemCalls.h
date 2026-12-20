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
        mode_t ᥐᥣᥢ_ᥖᥒᥲ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ᥐᥣᥢ_ᥖᥒᥲ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ᥜᥣᥭᥱ, void *data, size_t size) {
    return (read)(ᥜᥣᥭᥱ, data, size);
}

static inline ssize_t SystemCalls_write(int ᥜᥣᥭᥱ, const void *data, size_t size) {
    return (write)(ᥜᥣᥭᥱ, data, size);
}

static inline int SystemCalls_close(int ᥜᥣᥭᥱ) {
    return (close)(ᥜᥣᥭᥱ);
}

static inline off_t seek(int ᥜᥣᥭᥱ, off_t position, int mode) {
    return (lseek)(ᥜᥣᥭᥱ, position, mode);
}

static inline int SystemCalls_sync(int ᥜᥣᥭᥱ) {
    return (fsync)(ᥜᥣᥭᥱ);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ᥜᥣᥭᥱ, const struct sockaddr *address, socklen_t size) {
    return (connect)(ᥜᥣᥭᥱ, address, size);
}
