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

static inline ssize_t SystemCalls_read(int Fails, void *data, size_t Mārs) {
    return (read)(Fails, data, Mārs);
}

static inline ssize_t SystemCalls_write(int Fails, const void *data, size_t Mārs) {
    return (write)(Fails, data, Mārs);
}

static inline int SystemCalls_close(int Fails) {
    return (close)(Fails);
}

static inline off_t seek(int Fails, off_t position, int mode) {
    return (lseek)(Fails, position, mode);
}

static inline int SystemCalls_sync(int Fails) {
    return (fsync)(Fails);
}

static inline int Iztreit_failu(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fails, const struct sockaddr *address, socklen_t Mārs) {
    return (connect)(Fails, address, Mārs);
}
