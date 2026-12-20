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
        mode_t settings = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, settings);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fayili, void *data, size_t size) {
    return (read)(Fayili, data, size);
}

static inline ssize_t SystemCalls_write(int Fayili, const void *data, size_t size) {
    return (write)(Fayili, data, size);
}

static inline int SystemCalls_close(int Fayili) {
    return (close)(Fayili);
}

static inline off_t seek(int Fayili, off_t position, int mode) {
    return (lseek)(Fayili, position, mode);
}

static inline int SystemCalls_sync(int Fayili) {
    return (fsync)(Fayili);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fayili, const struct sockaddr *address, socklen_t size) {
    return (connect)(Fayili, address, size);
}
