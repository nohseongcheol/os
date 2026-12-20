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
        mode_t Onineen̄ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Onineen̄);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Failu, void *data, size_t size) {
    return (read)(Failu, data, size);
}

static inline ssize_t SystemCalls_write(int Failu, const void *data, size_t size) {
    return (write)(Failu, data, size);
}

static inline int SystemCalls_close(int Failu) {
    return (close)(Failu);
}

static inline off_t seek(int Failu, off_t position, int mode) {
    return (lseek)(Failu, position, mode);
}

static inline int SystemCalls_sync(int Failu) {
    return (fsync)(Failu);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Failu, const struct sockaddr *address, socklen_t size) {
    return (connect)(Failu, address, size);
}
