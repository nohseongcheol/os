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
        mode_t Pangatoran = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Pangatoran);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Bhengkek, void *data, size_t size) {
    return (read)(Bhengkek, data, size);
}

static inline ssize_t SystemCalls_write(int Bhengkek, const void *data, size_t size) {
    return (write)(Bhengkek, data, size);
}

static inline int SystemCalls_close(int Bhengkek) {
    return (close)(Bhengkek);
}

static inline off_t seek(int Bhengkek, off_t position, int mode) {
    return (lseek)(Bhengkek, position, mode);
}

static inline int SystemCalls_sync(int Bhengkek) {
    return (fsync)(Bhengkek);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Bhengkek, const struct sockaddr *address, socklen_t size) {
    return (connect)(Bhengkek, address, size);
}
