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
        mode_t Manga_seting = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Manga_seting);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Inayap, void *data, size_t size) {
    return (read)(Inayap, data, size);
}

static inline ssize_t SystemCalls_write(int Inayap, const void *data, size_t size) {
    return (write)(Inayap, data, size);
}

static inline int SystemCalls_close(int Inayap) {
    return (close)(Inayap);
}

static inline off_t seek(int Inayap, off_t position, int mode) {
    return (lseek)(Inayap, position, mode);
}

static inline int SystemCalls_sync(int Inayap) {
    return (fsync)(Inayap);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Inayap, const struct sockaddr *address, socklen_t size) {
    return (connect)(Inayap, address, size);
}
