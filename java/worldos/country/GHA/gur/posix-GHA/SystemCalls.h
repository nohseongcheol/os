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
        mode_t Sɛkerɛ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Sɛkerɛ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Faali, void *data, size_t size) {
    return (read)(Faali, data, size);
}

static inline ssize_t SystemCalls_write(int Faali, const void *data, size_t size) {
    return (write)(Faali, data, size);
}

static inline int SystemCalls_close(int Faali) {
    return (close)(Faali);
}

static inline off_t seek(int Faali, off_t position, int mode) {
    return (lseek)(Faali, position, mode);
}

static inline int SystemCalls_sync(int Faali) {
    return (fsync)(Faali);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Faali, const struct sockaddr *address, socklen_t size) {
    return (connect)(Faali, address, size);
}
