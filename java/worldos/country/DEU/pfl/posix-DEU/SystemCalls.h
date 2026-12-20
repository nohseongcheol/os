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

static inline ssize_t SystemCalls_read(int Dadai, void *data, size_t Greeß) {
    return (read)(Dadai, data, Greeß);
}

static inline ssize_t SystemCalls_write(int Dadai, const void *data, size_t Greeß) {
    return (write)(Dadai, data, Greeß);
}

static inline int SystemCalls_close(int Dadai) {
    return (close)(Dadai);
}

static inline off_t seek(int Dadai, off_t position, int mode) {
    return (lseek)(Dadai, position, mode);
}

static inline int SystemCalls_sync(int Dadai) {
    return (fsync)(Dadai);
}

static inline int Dadai_lesche(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Dadai, const struct sockaddr *address, socklen_t Greeß) {
    return (connect)(Dadai, address, Greeß);
}
