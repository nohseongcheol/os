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
        mode_t پاراميترات = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, پاراميترات);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int فيشي, void *data, size_t لحجم) {
    return (read)(فيشي, data, لحجم);
}

static inline ssize_t SystemCalls_write(int فيشي, const void *data, size_t لحجم) {
    return (write)(فيشي, data, لحجم);
}

static inline int SystemCalls_close(int فيشي) {
    return (close)(فيشي);
}

static inline off_t seek(int فيشي, off_t position, int mode) {
    return (lseek)(فيشي, position, mode);
}

static inline int SystemCalls_sync(int فيشي) {
    return (fsync)(فيشي);
}

static inline int سيپريمي_كولشي(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int فيشي, const struct sockaddr *address, socklen_t لحجم) {
    return (connect)(فيشي, address, لحجم);
}
