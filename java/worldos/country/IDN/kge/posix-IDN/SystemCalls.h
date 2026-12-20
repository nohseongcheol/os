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
        mode_t Pangaturan = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Pangaturan);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Bondol, void *data, size_t Ukuran) {
    return (read)(Bondol, data, Ukuran);
}

static inline ssize_t SystemCalls_write(int Bondol, const void *data, size_t Ukuran) {
    return (write)(Bondol, data, Ukuran);
}

static inline int SystemCalls_close(int Bondol) {
    return (close)(Bondol);
}

static inline off_t seek(int Bondol, off_t position, int mode) {
    return (lseek)(Bondol, position, mode);
}

static inline int SystemCalls_sync(int Bondol) {
    return (fsync)(Bondol);
}

static inline int Hapus_berkas(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Bondol, const struct sockaddr *address, socklen_t Ukuran) {
    return (connect)(Bondol, address, Ukuran);
}
