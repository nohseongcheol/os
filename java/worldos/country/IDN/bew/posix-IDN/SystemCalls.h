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
        mode_t Penyetèlan = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Penyetèlan);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Gepokan, void *data, size_t Ukuran) {
    return (read)(Gepokan, data, Ukuran);
}

static inline ssize_t SystemCalls_write(int Gepokan, const void *data, size_t Ukuran) {
    return (write)(Gepokan, data, Ukuran);
}

static inline int SystemCalls_close(int Gepokan) {
    return (close)(Gepokan);
}

static inline off_t seek(int Gepokan, off_t position, int mode) {
    return (lseek)(Gepokan, position, mode);
}

static inline int SystemCalls_sync(int Gepokan) {
    return (fsync)(Gepokan);
}

static inline int Apus_gepokan(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Gepokan, const struct sockaddr *address, socklen_t Ukuran) {
    return (connect)(Gepokan, address, Ukuran);
}
