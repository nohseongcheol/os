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

static inline ssize_t SystemCalls_read(int Dattei, void *data, size_t Byte) {
    return (read)(Dattei, data, Byte);
}

static inline ssize_t SystemCalls_write(int Dattei, const void *data, size_t Byte) {
    return (write)(Dattei, data, Byte);
}

static inline int SystemCalls_close(int Dattei) {
    return (close)(Dattei);
}

static inline off_t seek(int Dattei, off_t position, int mode) {
    return (lseek)(Dattei, position, mode);
}

static inline int SystemCalls_sync(int Dattei) {
    return (fsync)(Dattei);
}

static inline int Schmieß_de_Dattei_fott(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Dattei, const struct sockaddr *address, socklen_t Byte) {
    return (connect)(Dattei, address, Byte);
}
