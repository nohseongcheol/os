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
        mode_t Prifirènzi = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Prifirènzi);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Ischedàriu, void *data, size_t Misuri_in_byte) {
    return (read)(Ischedàriu, data, Misuri_in_byte);
}

static inline ssize_t SystemCalls_write(int Ischedàriu, const void *data, size_t Misuri_in_byte) {
    return (write)(Ischedàriu, data, Misuri_in_byte);
}

static inline int SystemCalls_close(int Ischedàriu) {
    return (close)(Ischedàriu);
}

static inline off_t seek(int Ischedàriu, off_t position, int mode) {
    return (lseek)(Ischedàriu, position, mode);
}

static inline int SystemCalls_sync(int Ischedàriu) {
    return (fsync)(Ischedàriu);
}

static inline int Canzella_lu_file(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Ischedàriu, const struct sockaddr *address, socklen_t Misuri_in_byte) {
    return (connect)(Ischedàriu, address, Misuri_in_byte);
}
