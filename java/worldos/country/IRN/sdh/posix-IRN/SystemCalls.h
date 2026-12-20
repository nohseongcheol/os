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
        mode_t تەنزیمەیل = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, تەنزیمەیل);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int پەڕگە, void *data, size_t ئەنازە) {
    return (read)(پەڕگە, data, ئەنازە);
}

static inline ssize_t SystemCalls_write(int پەڕگە, const void *data, size_t ئەنازە) {
    return (write)(پەڕگە, data, ئەنازە);
}

static inline int SystemCalls_close(int پەڕگە) {
    return (close)(پەڕگە);
}

static inline off_t seek(int پەڕگە, off_t position, int mode) {
    return (lseek)(پەڕگە, position, mode);
}

static inline int SystemCalls_sync(int پەڕگە) {
    return (fsync)(پەڕگە);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int پەڕگە, const struct sockaddr *address, socklen_t ئەنازە) {
    return (connect)(پەڕگە, address, ئەنازە);
}
