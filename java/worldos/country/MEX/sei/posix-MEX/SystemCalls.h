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

static inline ssize_t SystemCalls_read(int Ciúchan, void *data, size_t Bajlip) {
    return (read)(Ciúchan, data, Bajlip);
}

static inline ssize_t SystemCalls_write(int Ciúchan, const void *data, size_t Bajlip) {
    return (write)(Ciúchan, data, Bajlip);
}

static inline int SystemCalls_close(int Ciúchan) {
    return (close)(Ciúchan);
}

static inline off_t seek(int Ciúchan, off_t position, int mode) {
    return (lseek)(Ciúchan, position, mode);
}

static inline int SystemCalls_sync(int Ciúchan) {
    return (fsync)(Ciúchan);
}

static inline int Ciúchan_delatan(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Ciúchan, const struct sockaddr *address, socklen_t Bajlip) {
    return (connect)(Ciúchan, address, Bajlip);
}
