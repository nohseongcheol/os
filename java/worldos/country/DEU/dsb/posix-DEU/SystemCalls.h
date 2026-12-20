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
        mode_t Nastajenja = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Nastajenja);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Dataja, void *data, size_t Wjelikosć_byte) {
    return (read)(Dataja, data, Wjelikosć_byte);
}

static inline ssize_t SystemCalls_write(int Dataja, const void *data, size_t Wjelikosć_byte) {
    return (write)(Dataja, data, Wjelikosć_byte);
}

static inline int SystemCalls_close(int Dataja) {
    return (close)(Dataja);
}

static inline off_t seek(int Dataja, off_t position, int mode) {
    return (lseek)(Dataja, position, mode);
}

static inline int SystemCalls_sync(int Dataja) {
    return (fsync)(Dataja);
}

static inline int Wulašowaś_dataje(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Dataja, const struct sockaddr *address, socklen_t Wjelikosć_byte) {
    return (connect)(Dataja, address, Wjelikosć_byte);
}
