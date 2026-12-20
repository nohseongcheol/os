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
        mode_t Parametri = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Parametri);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Arkivo, void *data, size_t Grandeso) {
    return (read)(Arkivo, data, Grandeso);
}

static inline ssize_t SystemCalls_write(int Arkivo, const void *data, size_t Grandeso) {
    return (write)(Arkivo, data, Grandeso);
}

static inline int SystemCalls_close(int Arkivo) {
    return (close)(Arkivo);
}

static inline off_t seek(int Arkivo, off_t position, int mode) {
    return (lseek)(Arkivo, position, mode);
}

static inline int SystemCalls_sync(int Arkivo) {
    return (fsync)(Arkivo);
}

static inline int Efacar_arkivo(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Arkivo, const struct sockaddr *address, socklen_t Grandeso) {
    return (connect)(Arkivo, address, Grandeso);
}
