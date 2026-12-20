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

static inline ssize_t SystemCalls_read(int Q_ipi, void *data, size_t size) {
    return (read)(Q_ipi, data, size);
}

static inline ssize_t SystemCalls_write(int Q_ipi, const void *data, size_t size) {
    return (write)(Q_ipi, data, size);
}

static inline int SystemCalls_close(int Q_ipi) {
    return (close)(Q_ipi);
}

static inline off_t seek(int Q_ipi, off_t position, int mode) {
    return (lseek)(Q_ipi, position, mode);
}

static inline int SystemCalls_sync(int Q_ipi) {
    return (fsync)(Q_ipi);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Q_ipi, const struct sockaddr *address, socklen_t size) {
    return (connect)(Q_ipi, address, size);
}
