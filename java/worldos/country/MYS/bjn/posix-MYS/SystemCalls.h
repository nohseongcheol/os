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

static inline ssize_t SystemCalls_read(int Barakas, void *data, size_t Ukuran) {
    return (read)(Barakas, data, Ukuran);
}

static inline ssize_t SystemCalls_write(int Barakas, const void *data, size_t Ukuran) {
    return (write)(Barakas, data, Ukuran);
}

static inline int SystemCalls_close(int Barakas) {
    return (close)(Barakas);
}

static inline off_t seek(int Barakas, off_t position, int mode) {
    return (lseek)(Barakas, position, mode);
}

static inline int SystemCalls_sync(int Barakas) {
    return (fsync)(Barakas);
}

static inline int Hapus_barakas(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Barakas, const struct sockaddr *address, socklen_t Ukuran) {
    return (connect)(Barakas, address, Ukuran);
}
