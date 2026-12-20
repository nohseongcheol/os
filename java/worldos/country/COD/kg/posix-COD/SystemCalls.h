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
        mode_t Baparametre = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Baparametre);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fisyé, void *data, size_t deezolo) {
    return (read)(Fisyé, data, deezolo);
}

static inline ssize_t SystemCalls_write(int Fisyé, const void *data, size_t deezolo) {
    return (write)(Fisyé, data, deezolo);
}

static inline int SystemCalls_close(int Fisyé) {
    return (close)(Fisyé);
}

static inline off_t seek(int Fisyé, off_t position, int mode) {
    return (lseek)(Fisyé, position, mode);
}

static inline int SystemCalls_sync(int Fisyé) {
    return (fsync)(Fisyé);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fisyé, const struct sockaddr *address, socklen_t deezolo) {
    return (connect)(Fisyé, address, deezolo);
}
