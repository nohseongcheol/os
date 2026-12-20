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
        mode_t Fiafai_aga = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Fiafai_aga);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Koga, void *data, size_t size) {
    return (read)(Koga, data, size);
}

static inline ssize_t SystemCalls_write(int Koga, const void *data, size_t size) {
    return (write)(Koga, data, size);
}

static inline int SystemCalls_close(int Koga) {
    return (close)(Koga);
}

static inline off_t seek(int Koga, off_t position, int mode) {
    return (lseek)(Koga, position, mode);
}

static inline int SystemCalls_sync(int Koga) {
    return (fsync)(Koga);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Koga, const struct sockaddr *address, socklen_t size) {
    return (connect)(Koga, address, size);
}
