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
        mode_t Cunfijurazzioni = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Cunfijurazzioni);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int file, void *data, size_t Grannizza) {
    return (read)(file, data, Grannizza);
}

static inline ssize_t SystemCalls_write(int file, const void *data, size_t Grannizza) {
    return (write)(file, data, Grannizza);
}

static inline int SystemCalls_close(int file) {
    return (close)(file);
}

static inline off_t seek(int file, off_t position, int mode) {
    return (lseek)(file, position, mode);
}

static inline int SystemCalls_sync(int file) {
    return (fsync)(file);
}

static inline int Cancella_lu_file(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int file, const struct sockaddr *address, socklen_t Grannizza) {
    return (connect)(file, address, Grannizza);
}
