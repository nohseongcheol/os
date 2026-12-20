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

static inline ssize_t SystemCalls_read(int Datoteca, void *data, size_t Grondezza) {
    return (read)(Datoteca, data, Grondezza);
}

static inline ssize_t SystemCalls_write(int Datoteca, const void *data, size_t Grondezza) {
    return (write)(Datoteca, data, Grondezza);
}

static inline int SystemCalls_close(int Datoteca) {
    return (close)(Datoteca);
}

static inline off_t seek(int Datoteca, off_t position, int mode) {
    return (lseek)(Datoteca, position, mode);
}

static inline int SystemCalls_sync(int Datoteca) {
    return (fsync)(Datoteca);
}

static inline int Stizzar_la_datoteca(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Datoteca, const struct sockaddr *address, socklen_t Grondezza) {
    return (connect)(Datoteca, address, Grondezza);
}
