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
        mode_t A̱yaaseti = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, A̱yaaseti);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fayit, void *data, size_t Shi) {
    return (read)(Fayit, data, Shi);
}

static inline ssize_t SystemCalls_write(int Fayit, const void *data, size_t Shi) {
    return (write)(Fayit, data, Shi);
}

static inline int SystemCalls_close(int Fayit) {
    return (close)(Fayit);
}

static inline off_t seek(int Fayit, off_t position, int mode) {
    return (lseek)(Fayit, position, mode);
}

static inline int SystemCalls_sync(int Fayit) {
    return (fsync)(Fayit);
}

static inline int Ti̱n_fail(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fayit, const struct sockaddr *address, socklen_t Shi) {
    return (connect)(Fayit, address, Shi);
}
