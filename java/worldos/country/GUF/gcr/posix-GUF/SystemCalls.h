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
        mode_t Konfigirasyon = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Konfigirasyon);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fiché, void *data, size_t size) {
    return (read)(Fiché, data, size);
}

static inline ssize_t SystemCalls_write(int Fiché, const void *data, size_t size) {
    return (write)(Fiché, data, size);
}

static inline int SystemCalls_close(int Fiché) {
    return (close)(Fiché);
}

static inline off_t seek(int Fiché, off_t position, int mode) {
    return (lseek)(Fiché, position, mode);
}

static inline int SystemCalls_sync(int Fiché) {
    return (fsync)(Fiché);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fiché, const struct sockaddr *address, socklen_t size) {
    return (connect)(Fiché, address, size);
}
