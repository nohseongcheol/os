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

static inline ssize_t SystemCalls_read(int COADAN, void *data, size_t Mooadys) {
    return (read)(COADAN, data, Mooadys);
}

static inline ssize_t SystemCalls_write(int COADAN, const void *data, size_t Mooadys) {
    return (write)(COADAN, data, Mooadys);
}

static inline int SystemCalls_close(int COADAN) {
    return (close)(COADAN);
}

static inline off_t seek(int COADAN, off_t position, int mode) {
    return (lseek)(COADAN, position, mode);
}

static inline int SystemCalls_sync(int COADAN) {
    return (fsync)(COADAN);
}

static inline int Scryss_y_coadan(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int COADAN, const struct sockaddr *address, socklen_t Mooadys) {
    return (connect)(COADAN, address, Mooadys);
}
