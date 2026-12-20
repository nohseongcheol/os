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
        mode_t Preferenze = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Preferenze);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Schedariu, void *data, size_t size) {
    return (read)(Schedariu, data, size);
}

static inline ssize_t SystemCalls_write(int Schedariu, const void *data, size_t size) {
    return (write)(Schedariu, data, size);
}

static inline int SystemCalls_close(int Schedariu) {
    return (close)(Schedariu);
}

static inline off_t seek(int Schedariu, off_t position, int mode) {
    return (lseek)(Schedariu, position, mode);
}

static inline int SystemCalls_sync(int Schedariu) {
    return (fsync)(Schedariu);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Schedariu, const struct sockaddr *address, socklen_t size) {
    return (connect)(Schedariu, address, size);
}
