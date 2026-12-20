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

static inline ssize_t SystemCalls_read(int Abruozdielis, void *data, size_t Dėdloms) {
    return (read)(Abruozdielis, data, Dėdloms);
}

static inline ssize_t SystemCalls_write(int Abruozdielis, const void *data, size_t Dėdloms) {
    return (write)(Abruozdielis, data, Dėdloms);
}

static inline int SystemCalls_close(int Abruozdielis) {
    return (close)(Abruozdielis);
}

static inline off_t seek(int Abruozdielis, off_t position, int mode) {
    return (lseek)(Abruozdielis, position, mode);
}

static inline int SystemCalls_sync(int Abruozdielis) {
    return (fsync)(Abruozdielis);
}

static inline int Trintė_faila(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Abruozdielis, const struct sockaddr *address, socklen_t Dėdloms) {
    return (connect)(Abruozdielis, address, Dėdloms);
}
