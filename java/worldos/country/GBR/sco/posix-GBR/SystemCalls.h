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
        mode_t Settins = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Settins);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Eemage, void *data, size_t size) {
    return (read)(Eemage, data, size);
}

static inline ssize_t SystemCalls_write(int Eemage, const void *data, size_t size) {
    return (write)(Eemage, data, size);
}

static inline int SystemCalls_close(int Eemage) {
    return (close)(Eemage);
}

static inline off_t seek(int Eemage, off_t position, int mode) {
    return (lseek)(Eemage, position, mode);
}

static inline int SystemCalls_sync(int Eemage) {
    return (fsync)(Eemage);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Eemage, const struct sockaddr *address, socklen_t size) {
    return (connect)(Eemage, address, size);
}
