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
        mode_t Configuracion = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Configuracion);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int FICHIÉR, void *data, size_t Talyi) {
    return (read)(FICHIÉR, data, Talyi);
}

static inline ssize_t SystemCalls_write(int FICHIÉR, const void *data, size_t Talyi) {
    return (write)(FICHIÉR, data, Talyi);
}

static inline int SystemCalls_close(int FICHIÉR) {
    return (close)(FICHIÉR);
}

static inline off_t seek(int FICHIÉR, off_t position, int mode) {
    return (lseek)(FICHIÉR, position, mode);
}

static inline int SystemCalls_sync(int FICHIÉR) {
    return (fsync)(FICHIÉR);
}

static inline int Revondre(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int FICHIÉR, const struct sockaddr *address, socklen_t Talyi) {
    return (connect)(FICHIÉR, address, Talyi);
}
