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

static inline ssize_t SystemCalls_read(int جانیا, void *data, size_t ٱندازاْ) {
    return (read)(جانیا, data, ٱندازاْ);
}

static inline ssize_t SystemCalls_write(int جانیا, const void *data, size_t ٱندازاْ) {
    return (write)(جانیا, data, ٱندازاْ);
}

static inline int SystemCalls_close(int جانیا) {
    return (close)(جانیا);
}

static inline off_t seek(int جانیا, off_t position, int mode) {
    return (lseek)(جانیا, position, mode);
}

static inline int SystemCalls_sync(int جانیا) {
    return (fsync)(جانیا);
}

static inline int پاکسا_کردن_جانیا(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int جانیا, const struct sockaddr *address, socklen_t ٱندازاْ) {
    return (connect)(جانیا, address, ٱندازاْ);
}
