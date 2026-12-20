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
        mode_t Mga_setting = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Mga_setting);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Payl, void *data, size_t size) {
    return (read)(Payl, data, size);
}

static inline ssize_t SystemCalls_write(int Payl, const void *data, size_t size) {
    return (write)(Payl, data, size);
}

static inline int SystemCalls_close(int Payl) {
    return (close)(Payl);
}

static inline off_t seek(int Payl, off_t position, int mode) {
    return (lseek)(Payl, position, mode);
}

static inline int SystemCalls_sync(int Payl) {
    return (fsync)(Payl);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Payl, const struct sockaddr *address, socklen_t size) {
    return (connect)(Payl, address, size);
}
