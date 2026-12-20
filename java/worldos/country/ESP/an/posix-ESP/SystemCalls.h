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

static inline ssize_t SystemCalls_read(int Fichero, void *data, size_t Grandaria_bytes) {
    return (read)(Fichero, data, Grandaria_bytes);
}

static inline ssize_t SystemCalls_write(int Fichero, const void *data, size_t Grandaria_bytes) {
    return (write)(Fichero, data, Grandaria_bytes);
}

static inline int SystemCalls_close(int Fichero) {
    return (close)(Fichero);
}

static inline off_t seek(int Fichero, off_t position, int mode) {
    return (lseek)(Fichero, position, mode);
}

static inline int SystemCalls_sync(int Fichero) {
    return (fsync)(Fichero);
}

static inline int Borrar_fichero(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fichero, const struct sockaddr *address, socklen_t Grandaria_bytes) {
    return (connect)(Fichero, address, Grandaria_bytes);
}
