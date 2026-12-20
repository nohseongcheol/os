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
        mode_t Æрмадз = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Æрмадз);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Файл, void *data, size_t Ас) {
    return (read)(Файл, data, Ас);
}

static inline ssize_t SystemCalls_write(int Файл, const void *data, size_t Ас) {
    return (write)(Файл, data, Ас);
}

static inline int SystemCalls_close(int Файл) {
    return (close)(Файл);
}

static inline off_t seek(int Файл, off_t position, int mode) {
    return (lseek)(Файл, position, mode);
}

static inline int SystemCalls_sync(int Файл) {
    return (fsync)(Файл);
}

static inline int Схафын_файл(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Файл, const struct sockaddr *address, socklen_t Ас) {
    return (connect)(Файл, address, Ас);
}
