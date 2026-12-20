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
        mode_t Atô = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Atô);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Beureukah, void *data, size_t Rayek) {
    return (read)(Beureukah, data, Rayek);
}

static inline ssize_t SystemCalls_write(int Beureukah, const void *data, size_t Rayek) {
    return (write)(Beureukah, data, Rayek);
}

static inline int SystemCalls_close(int Beureukah) {
    return (close)(Beureukah);
}

static inline off_t seek(int Beureukah, off_t position, int mode) {
    return (lseek)(Beureukah, position, mode);
}

static inline int SystemCalls_sync(int Beureukah) {
    return (fsync)(Beureukah);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Beureukah, const struct sockaddr *address, socklen_t Rayek) {
    return (connect)(Beureukah, address, Rayek);
}
