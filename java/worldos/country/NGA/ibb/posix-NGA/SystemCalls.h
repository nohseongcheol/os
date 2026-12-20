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
        mode_t Nto_ukpungo_mkpo = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Nto_ukpungo_mkpo);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Nwed, void *data, size_t size) {
    return (read)(Nwed, data, size);
}

static inline ssize_t SystemCalls_write(int Nwed, const void *data, size_t size) {
    return (write)(Nwed, data, size);
}

static inline int SystemCalls_close(int Nwed) {
    return (close)(Nwed);
}

static inline off_t seek(int Nwed, off_t position, int mode) {
    return (lseek)(Nwed, position, mode);
}

static inline int SystemCalls_sync(int Nwed) {
    return (fsync)(Nwed);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Nwed, const struct sockaddr *address, socklen_t size) {
    return (connect)(Nwed, address, size);
}
