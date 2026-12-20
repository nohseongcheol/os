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
        mode_t سیٹنگاں = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, سیٹنگاں);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int فائل, void *data, size_t قد) {
    return (read)(فائل, data, قد);
}

static inline ssize_t SystemCalls_write(int فائل, const void *data, size_t قد) {
    return (write)(فائل, data, قد);
}

static inline int SystemCalls_close(int فائل) {
    return (close)(فائل);
}

static inline off_t seek(int فائل, off_t position, int mode) {
    return (lseek)(فائل, position, mode);
}

static inline int SystemCalls_sync(int فائل) {
    return (fsync)(فائل);
}

static inline int فائل_ہٹاؤ(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int فائل, const struct sockaddr *address, socklen_t قد) {
    return (connect)(فائل, address, قد);
}
