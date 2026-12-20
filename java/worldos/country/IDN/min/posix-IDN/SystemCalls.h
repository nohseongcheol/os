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

static inline ssize_t SystemCalls_read(int Berkas, void *data, size_t Ukuaran) {
    return (read)(Berkas, data, Ukuaran);
}

static inline ssize_t SystemCalls_write(int Berkas, const void *data, size_t Ukuaran) {
    return (write)(Berkas, data, Ukuaran);
}

static inline int SystemCalls_close(int Berkas) {
    return (close)(Berkas);
}

static inline off_t seek(int Berkas, off_t position, int mode) {
    return (lseek)(Berkas, position, mode);
}

static inline int SystemCalls_sync(int Berkas) {
    return (fsync)(Berkas);
}

static inline int Hapuih_berkas(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Berkas, const struct sockaddr *address, socklen_t Ukuaran) {
    return (connect)(Berkas, address, Ukuaran);
}
