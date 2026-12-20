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
        mode_t Giigissota = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Giigissota);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fayliya, void *data, size_t size) {
    return (read)(Fayliya, data, size);
}

static inline ssize_t SystemCalls_write(int Fayliya, const void *data, size_t size) {
    return (write)(Fayliya, data, size);
}

static inline int SystemCalls_close(int Fayliya) {
    return (close)(Fayliya);
}

static inline off_t seek(int Fayliya, off_t position, int mode) {
    return (lseek)(Fayliya, position, mode);
}

static inline int SystemCalls_sync(int Fayliya) {
    return (fsync)(Fayliya);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fayliya, const struct sockaddr *address, socklen_t size) {
    return (connect)(Fayliya, address, size);
}
