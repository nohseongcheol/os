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
        mode_t Мурахасшиву = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Мурахасшиву);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Сурат, void *data, size_t size) {
    return (read)(Сурат, data, size);
}

static inline ssize_t SystemCalls_write(int Сурат, const void *data, size_t size) {
    return (write)(Сурат, data, size);
}

static inline int SystemCalls_close(int Сурат) {
    return (close)(Сурат);
}

static inline off_t seek(int Сурат, off_t position, int mode) {
    return (lseek)(Сурат, position, mode);
}

static inline int SystemCalls_sync(int Сурат) {
    return (fsync)(Сурат);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Сурат, const struct sockaddr *address, socklen_t size) {
    return (connect)(Сурат, address, size);
}
