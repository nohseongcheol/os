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
        mode_t pha = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, pha);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Pusu_patas, void *data, size_t size) {
    return (read)(Pusu_patas, data, size);
}

static inline ssize_t SystemCalls_write(int Pusu_patas, const void *data, size_t size) {
    return (write)(Pusu_patas, data, size);
}

static inline int SystemCalls_close(int Pusu_patas) {
    return (close)(Pusu_patas);
}

static inline off_t seek(int Pusu_patas, off_t position, int mode) {
    return (lseek)(Pusu_patas, position, mode);
}

static inline int SystemCalls_sync(int Pusu_patas) {
    return (fsync)(Pusu_patas);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Pusu_patas, const struct sockaddr *address, socklen_t size) {
    return (connect)(Pusu_patas, address, size);
}
