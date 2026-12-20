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
        mode_t Jarímóŋá = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Jarímóŋá);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Gomôrgo, void *data, size_t size) {
    return (read)(Gomôrgo, data, size);
}

static inline ssize_t SystemCalls_write(int Gomôrgo, const void *data, size_t size) {
    return (write)(Gomôrgo, data, size);
}

static inline int SystemCalls_close(int Gomôrgo) {
    return (close)(Gomôrgo);
}

static inline off_t seek(int Gomôrgo, off_t position, int mode) {
    return (lseek)(Gomôrgo, position, mode);
}

static inline int SystemCalls_sync(int Gomôrgo) {
    return (fsync)(Gomôrgo);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Gomôrgo, const struct sockaddr *address, socklen_t size) {
    return (connect)(Gomôrgo, address, size);
}
