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
        mode_t تتڤن = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, تتڤن);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int فاءيل, void *data, size_t ساءيز) {
    return (read)(فاءيل, data, ساءيز);
}

static inline ssize_t SystemCalls_write(int فاءيل, const void *data, size_t ساءيز) {
    return (write)(فاءيل, data, ساءيز);
}

static inline int SystemCalls_close(int فاءيل) {
    return (close)(فاءيل);
}

static inline off_t seek(int فاءيل, off_t position, int mode) {
    return (lseek)(فاءيل, position, mode);
}

static inline int SystemCalls_sync(int فاءيل) {
    return (fsync)(فاءيل);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int فاءيل, const struct sockaddr *address, socklen_t ساءيز) {
    return (connect)(فاءيل, address, ساءيز);
}
