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
        mode_t Аравтнемат = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Аравтнемат);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Файла, void *data, size_t Покшолма) {
    return (read)(Файла, data, Покшолма);
}

static inline ssize_t SystemCalls_write(int Файла, const void *data, size_t Покшолма) {
    return (write)(Файла, data, Покшолма);
}

static inline int SystemCalls_close(int Файла) {
    return (close)(Файла);
}

static inline off_t seek(int Файла, off_t position, int mode) {
    return (lseek)(Файла, position, mode);
}

static inline int SystemCalls_sync(int Файла) {
    return (fsync)(Файла);
}

static inline int Нардамс_файланть(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Файла, const struct sockaddr *address, socklen_t Покшолма) {
    return (connect)(Файла, address, Покшолма);
}
