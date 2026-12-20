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
        mode_t Səbəro = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Səbəro);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fajl, void *data, size_t Pamjə) {
    return (read)(Fajl, data, Pamjə);
}

static inline ssize_t SystemCalls_write(int Fajl, const void *data, size_t Pamjə) {
    return (write)(Fajl, data, Pamjə);
}

static inline int SystemCalls_close(int Fajl) {
    return (close)(Fajl);
}

static inline off_t seek(int Fajl, off_t position, int mode) {
    return (lseek)(Fajl, position, mode);
}

static inline int SystemCalls_sync(int Fajl) {
    return (fsync)(Fajl);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fajl, const struct sockaddr *address, socklen_t Pamjə) {
    return (connect)(Fajl, address, Pamjə);
}
