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
        mode_t Yystellige = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Yystellige);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Bildli, void *data, size_t Gressi) {
    return (read)(Bildli, data, Gressi);
}

static inline ssize_t SystemCalls_write(int Bildli, const void *data, size_t Gressi) {
    return (write)(Bildli, data, Gressi);
}

static inline int SystemCalls_close(int Bildli) {
    return (close)(Bildli);
}

static inline off_t seek(int Bildli, off_t position, int mode) {
    return (lseek)(Bildli, position, mode);
}

static inline int SystemCalls_sync(int Bildli) {
    return (fsync)(Bildli);
}

static inline int Lesch_d_Datei(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Bildli, const struct sockaddr *address, socklen_t Gressi) {
    return (connect)(Bildli, address, Gressi);
}
