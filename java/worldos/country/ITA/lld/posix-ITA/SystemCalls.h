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
        mode_t Impostaziuns = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Impostaziuns);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Documënt, void *data, size_t Grandëza) {
    return (read)(Documënt, data, Grandëza);
}

static inline ssize_t SystemCalls_write(int Documënt, const void *data, size_t Grandëza) {
    return (write)(Documënt, data, Grandëza);
}

static inline int SystemCalls_close(int Documënt) {
    return (close)(Documënt);
}

static inline off_t seek(int Documënt, off_t position, int mode) {
    return (lseek)(Documënt, position, mode);
}

static inline int SystemCalls_sync(int Documënt) {
    return (fsync)(Documënt);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Documënt, const struct sockaddr *address, socklen_t Grandëza) {
    return (connect)(Documënt, address, Grandëza);
}
