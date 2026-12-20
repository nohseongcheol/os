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
        mode_t Katatapan = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Katatapan);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fail, void *data, size_t Tipong) {
    return (read)(Fail, data, Tipong);
}

static inline ssize_t SystemCalls_write(int Fail, const void *data, size_t Tipong) {
    return (write)(Fail, data, Tipong);
}

static inline int SystemCalls_close(int Fail) {
    return (close)(Fail);
}

static inline off_t seek(int Fail, off_t position, int mode) {
    return (lseek)(Fail, position, mode);
}

static inline int SystemCalls_sync(int Fail) {
    return (fsync)(Fail);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fail, const struct sockaddr *address, socklen_t Tipong) {
    return (connect)(Fail, address, Tipong);
}
