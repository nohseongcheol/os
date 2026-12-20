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

static inline ssize_t SystemCalls_read(int فایل, void *data, size_t اندازه) {
    return (read)(فایل, data, اندازه);
}

static inline ssize_t SystemCalls_write(int فایل, const void *data, size_t اندازه) {
    return (write)(فایل, data, اندازه);
}

static inline int SystemCalls_close(int فایل) {
    return (close)(فایل);
}

static inline off_t seek(int فایل, off_t position, int mode) {
    return (lseek)(فایل, position, mode);
}

static inline int SystemCalls_sync(int فایل) {
    return (fsync)(فایل);
}

static inline int فایلی_پاک_کورتین(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int فایل, const struct sockaddr *address, socklen_t اندازه) {
    return (connect)(فایل, address, اندازه);
}
