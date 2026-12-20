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
        mode_t Itefyinisawu = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Itefyinisawu);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Eyooniheryo, void *data, size_t size) {
    return (read)(Eyooniheryo, data, size);
}

static inline ssize_t SystemCalls_write(int Eyooniheryo, const void *data, size_t size) {
    return (write)(Eyooniheryo, data, size);
}

static inline int SystemCalls_close(int Eyooniheryo) {
    return (close)(Eyooniheryo);
}

static inline off_t seek(int Eyooniheryo, off_t position, int mode) {
    return (lseek)(Eyooniheryo, position, mode);
}

static inline int SystemCalls_sync(int Eyooniheryo) {
    return (fsync)(Eyooniheryo);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Eyooniheryo, const struct sockaddr *address, socklen_t size) {
    return (connect)(Eyooniheryo, address, size);
}
