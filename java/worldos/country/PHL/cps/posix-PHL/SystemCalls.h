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

static inline ssize_t SystemCalls_read(int Akta, void *data, size_t size) {
    return (read)(Akta, data, size);
}

static inline ssize_t SystemCalls_write(int Akta, const void *data, size_t size) {
    return (write)(Akta, data, size);
}

static inline int SystemCalls_close(int Akta) {
    return (close)(Akta);
}

static inline off_t seek(int Akta, off_t position, int mode) {
    return (lseek)(Akta, position, mode);
}

static inline int SystemCalls_sync(int Akta) {
    return (fsync)(Akta);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Akta, const struct sockaddr *address, socklen_t size) {
    return (connect)(Akta, address, size);
}
