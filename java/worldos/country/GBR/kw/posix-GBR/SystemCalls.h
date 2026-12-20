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
        mode_t Settyansow = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Settyansow);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Restren, void *data, size_t Myns) {
    return (read)(Restren, data, Myns);
}

static inline ssize_t SystemCalls_write(int Restren, const void *data, size_t Myns) {
    return (write)(Restren, data, Myns);
}

static inline int SystemCalls_close(int Restren) {
    return (close)(Restren);
}

static inline off_t seek(int Restren, off_t position, int mode) {
    return (lseek)(Restren, position, mode);
}

static inline int SystemCalls_sync(int Restren) {
    return (fsync)(Restren);
}

static inline int Dilea_an_restren(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Restren, const struct sockaddr *address, socklen_t Myns) {
    return (connect)(Restren, address, Myns);
}
