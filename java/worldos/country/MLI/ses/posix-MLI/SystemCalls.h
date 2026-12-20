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

static inline ssize_t SystemCalls_read(int Tuku, void *data, size_t Azzaati) {
    return (read)(Tuku, data, Azzaati);
}

static inline ssize_t SystemCalls_write(int Tuku, const void *data, size_t Azzaati) {
    return (write)(Tuku, data, Azzaati);
}

static inline int SystemCalls_close(int Tuku) {
    return (close)(Tuku);
}

static inline off_t seek(int Tuku, off_t position, int mode) {
    return (lseek)(Tuku, position, mode);
}

static inline int SystemCalls_sync(int Tuku) {
    return (fsync)(Tuku);
}

static inline int Tuku_tuusu(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Tuku, const struct sockaddr *address, socklen_t Azzaati) {
    return (connect)(Tuku, address, Azzaati);
}
