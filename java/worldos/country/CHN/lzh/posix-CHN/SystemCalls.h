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
        mode_t 簿註 = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, 簿註);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int 檔, void *data, size_t 幅_位元組) {
    return (read)(檔, data, 幅_位元組);
}

static inline ssize_t SystemCalls_write(int 檔, const void *data, size_t 幅_位元組) {
    return (write)(檔, data, 幅_位元組);
}

static inline int SystemCalls_close(int 檔) {
    return (close)(檔);
}

static inline off_t seek(int 檔, off_t position, int mode) {
    return (lseek)(檔, position, mode);
}

static inline int SystemCalls_sync(int 檔) {
    return (fsync)(檔);
}

static inline int 刪檔(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int 檔, const struct sockaddr *address, socklen_t 幅_位元組) {
    return (connect)(檔, address, 幅_位元組);
}
