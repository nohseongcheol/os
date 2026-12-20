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

static inline ssize_t SystemCalls_read(int 计算机文件, void *data, size_t size) {
    return (read)(计算机文件, data, size);
}

static inline ssize_t SystemCalls_write(int 计算机文件, const void *data, size_t size) {
    return (write)(计算机文件, data, size);
}

static inline int SystemCalls_close(int 计算机文件) {
    return (close)(计算机文件);
}

static inline off_t seek(int 计算机文件, off_t position, int mode) {
    return (lseek)(计算机文件, position, mode);
}

static inline int SystemCalls_sync(int 计算机文件) {
    return (fsync)(计算机文件);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int 计算机文件, const struct sockaddr *address, socklen_t size) {
    return (connect)(计算机文件, address, size);
}
