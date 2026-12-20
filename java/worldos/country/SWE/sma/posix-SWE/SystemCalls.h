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

static inline ssize_t SystemCalls_read(int fijle, void *data, size_t Stoerre) {
    return (read)(fijle, data, Stoerre);
}

static inline ssize_t SystemCalls_write(int fijle, const void *data, size_t Stoerre) {
    return (write)(fijle, data, Stoerre);
}

static inline int SystemCalls_close(int fijle) {
    return (close)(fijle);
}

static inline off_t seek(int fijle, off_t position, int mode) {
    return (lseek)(fijle, position, mode);
}

static inline int SystemCalls_sync(int fijle) {
    return (fsync)(fijle);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int fijle, const struct sockaddr *address, socklen_t Stoerre) {
    return (connect)(fijle, address, Stoerre);
}
