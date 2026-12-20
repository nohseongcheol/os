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
        mode_t Modi = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Modi);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fasciculus, void *data, size_t Magnitudo) {
    return (read)(Fasciculus, data, Magnitudo);
}

static inline ssize_t SystemCalls_write(int Fasciculus, const void *data, size_t Magnitudo) {
    return (write)(Fasciculus, data, Magnitudo);
}

static inline int SystemCalls_close(int Fasciculus) {
    return (close)(Fasciculus);
}

static inline off_t seek(int Fasciculus, off_t position, int mode) {
    return (lseek)(Fasciculus, position, mode);
}

static inline int SystemCalls_sync(int Fasciculus) {
    return (fsync)(Fasciculus);
}

static inline int Fasciculum_delere(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fasciculus, const struct sockaddr *address, socklen_t Magnitudo) {
    return (connect)(Fasciculus, address, Magnitudo);
}
