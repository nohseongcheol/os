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
        mode_t Konfigurason = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Konfigurason);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fixeru, void *data, size_t size) {
    return (read)(Fixeru, data, size);
}

static inline ssize_t SystemCalls_write(int Fixeru, const void *data, size_t size) {
    return (write)(Fixeru, data, size);
}

static inline int SystemCalls_close(int Fixeru) {
    return (close)(Fixeru);
}

static inline off_t seek(int Fixeru, off_t position, int mode) {
    return (lseek)(Fixeru, position, mode);
}

static inline int SystemCalls_sync(int Fixeru) {
    return (fsync)(Fixeru);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fixeru, const struct sockaddr *address, socklen_t size) {
    return (connect)(Fixeru, address, size);
}
