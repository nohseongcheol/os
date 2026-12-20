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
        mode_t Trürümün = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Trürümün);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Eltukawün, void *data, size_t size) {
    return (read)(Eltukawün, data, size);
}

static inline ssize_t SystemCalls_write(int Eltukawün, const void *data, size_t size) {
    return (write)(Eltukawün, data, size);
}

static inline int SystemCalls_close(int Eltukawün) {
    return (close)(Eltukawün);
}

static inline off_t seek(int Eltukawün, off_t position, int mode) {
    return (lseek)(Eltukawün, position, mode);
}

static inline int SystemCalls_sync(int Eltukawün) {
    return (fsync)(Eltukawün);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Eltukawün, const struct sockaddr *address, socklen_t size) {
    return (connect)(Eltukawün, address, size);
}
