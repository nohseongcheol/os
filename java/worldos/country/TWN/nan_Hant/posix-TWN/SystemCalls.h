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
        mode_t 設定 = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, 設定);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int 檔案, void *data, size_t size) {
    return (read)(檔案, data, size);
}

static inline ssize_t SystemCalls_write(int 檔案, const void *data, size_t size) {
    return (write)(檔案, data, size);
}

static inline int SystemCalls_close(int 檔案) {
    return (close)(檔案);
}

static inline off_t seek(int 檔案, off_t position, int mode) {
    return (lseek)(檔案, position, mode);
}

static inline int SystemCalls_sync(int 檔案) {
    return (fsync)(檔案);
}

static inline int 刣檔案(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int 檔案, const struct sockaddr *address, socklen_t size) {
    return (connect)(檔案, address, size);
}
