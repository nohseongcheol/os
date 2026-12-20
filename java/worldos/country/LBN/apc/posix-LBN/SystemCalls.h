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
        mode_t الإعدادات = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, الإعدادات);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int فايل, void *data, size_t size) {
    return (read)(فايل, data, size);
}

static inline ssize_t SystemCalls_write(int فايل, const void *data, size_t size) {
    return (write)(فايل, data, size);
}

static inline int SystemCalls_close(int فايل) {
    return (close)(فايل);
}

static inline off_t seek(int فايل, off_t position, int mode) {
    return (lseek)(فايل, position, mode);
}

static inline int SystemCalls_sync(int فايل) {
    return (fsync)(فايل);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int فايل, const struct sockaddr *address, socklen_t size) {
    return (connect)(فايل, address, size);
}
