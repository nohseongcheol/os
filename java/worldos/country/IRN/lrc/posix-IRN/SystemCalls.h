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
        mode_t میزوکاریا = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, میزوکاریا);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int جانؽا, void *data, size_t أنازە) {
    return (read)(جانؽا, data, أنازە);
}

static inline ssize_t SystemCalls_write(int جانؽا, const void *data, size_t أنازە) {
    return (write)(جانؽا, data, أنازە);
}

static inline int SystemCalls_close(int جانؽا) {
    return (close)(جانؽا);
}

static inline off_t seek(int جانؽا, off_t position, int mode) {
    return (lseek)(جانؽا, position, mode);
}

static inline int SystemCalls_sync(int جانؽا) {
    return (fsync)(جانؽا);
}

static inline int فایل_نه_پاک_کو(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int جانؽا, const struct sockaddr *address, socklen_t أنازە) {
    return (connect)(جانؽا, address, أنازە);
}
