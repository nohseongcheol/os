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

static inline ssize_t SystemCalls_read(int ファイル, void *data, size_t size) {
    return (read)(ファイル, data, size);
}

static inline ssize_t SystemCalls_write(int ファイル, const void *data, size_t size) {
    return (write)(ファイル, data, size);
}

static inline int SystemCalls_close(int ファイル) {
    return (close)(ファイル);
}

static inline off_t seek(int ファイル, off_t position, int mode) {
    return (lseek)(ファイル, position, mode);
}

static inline int SystemCalls_sync(int ファイル) {
    return (fsync)(ファイル);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ファイル, const struct sockaddr *address, socklen_t size) {
    return (connect)(ファイル, address, size);
}
