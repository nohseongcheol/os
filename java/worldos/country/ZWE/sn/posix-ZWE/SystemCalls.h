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
        mode_t Marongero = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Marongero);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fayera, void *data, size_t Makuriro) {
    return (read)(Fayera, data, Makuriro);
}

static inline ssize_t SystemCalls_write(int Fayera, const void *data, size_t Makuriro) {
    return (write)(Fayera, data, Makuriro);
}

static inline int SystemCalls_close(int Fayera) {
    return (close)(Fayera);
}

static inline off_t seek(int Fayera, off_t position, int mode) {
    return (lseek)(Fayera, position, mode);
}

static inline int SystemCalls_sync(int Fayera) {
    return (fsync)(Fayera);
}

static inline int Bharanura_fayera(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fayera, const struct sockaddr *address, socklen_t Makuriro) {
    return (connect)(Fayera, address, Makuriro);
}
