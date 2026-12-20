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
        mode_t Dagiti_pannakaisaad = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Dagiti_pannakaisaad);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Papeles, void *data, size_t Kadakkel) {
    return (read)(Papeles, data, Kadakkel);
}

static inline ssize_t SystemCalls_write(int Papeles, const void *data, size_t Kadakkel) {
    return (write)(Papeles, data, Kadakkel);
}

static inline int SystemCalls_close(int Papeles) {
    return (close)(Papeles);
}

static inline off_t seek(int Papeles, off_t position, int mode) {
    return (lseek)(Papeles, position, mode);
}

static inline int SystemCalls_sync(int Papeles) {
    return (fsync)(Papeles);
}

static inline int Ikkaten_ti_papeles(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Papeles, const struct sockaddr *address, socklen_t Kadakkel) {
    return (connect)(Papeles, address, Kadakkel);
}
