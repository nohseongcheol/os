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
        mode_t Ašetukšet = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Ašetukšet);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Faili, void *data, size_t size) {
    return (read)(Faili, data, size);
}

static inline ssize_t SystemCalls_write(int Faili, const void *data, size_t size) {
    return (write)(Faili, data, size);
}

static inline int SystemCalls_close(int Faili) {
    return (close)(Faili);
}

static inline off_t seek(int Faili, off_t position, int mode) {
    return (lseek)(Faili, position, mode);
}

static inline int SystemCalls_sync(int Faili) {
    return (fsync)(Faili);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Faili, const struct sockaddr *address, socklen_t size) {
    return (connect)(Faili, address, size);
}
