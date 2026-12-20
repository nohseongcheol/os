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
        mode_t Appangatorongeng = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Appangatorongeng);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Attarong, void *data, size_t size) {
    return (read)(Attarong, data, size);
}

static inline ssize_t SystemCalls_write(int Attarong, const void *data, size_t size) {
    return (write)(Attarong, data, size);
}

static inline int SystemCalls_close(int Attarong) {
    return (close)(Attarong);
}

static inline off_t seek(int Attarong, off_t position, int mode) {
    return (lseek)(Attarong, position, mode);
}

static inline int SystemCalls_sync(int Attarong) {
    return (fsync)(Attarong);
}

static inline int Abbiyang_attarong(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Attarong, const struct sockaddr *address, socklen_t size) {
    return (connect)(Attarong, address, size);
}
