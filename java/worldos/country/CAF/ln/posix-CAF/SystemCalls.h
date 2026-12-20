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
        mode_t Palamɛ́tɛlɛ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Palamɛ́tɛlɛ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Kásá, void *data, size_t size) {
    return (read)(Kásá, data, size);
}

static inline ssize_t SystemCalls_write(int Kásá, const void *data, size_t size) {
    return (write)(Kásá, data, size);
}

static inline int SystemCalls_close(int Kásá) {
    return (close)(Kásá);
}

static inline off_t seek(int Kásá, off_t position, int mode) {
    return (lseek)(Kásá, position, mode);
}

static inline int SystemCalls_sync(int Kásá) {
    return (fsync)(Kásá);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Kásá, const struct sockaddr *address, socklen_t size) {
    return (connect)(Kásá, address, size);
}
