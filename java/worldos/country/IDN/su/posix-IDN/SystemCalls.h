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

static inline ssize_t SystemCalls_read(int Gambar, void *data, size_t Badagna) {
    return (read)(Gambar, data, Badagna);
}

static inline ssize_t SystemCalls_write(int Gambar, const void *data, size_t Badagna) {
    return (write)(Gambar, data, Badagna);
}

static inline int SystemCalls_close(int Gambar) {
    return (close)(Gambar);
}

static inline off_t seek(int Gambar, off_t position, int mode) {
    return (lseek)(Gambar, position, mode);
}

static inline int SystemCalls_sync(int Gambar) {
    return (fsync)(Gambar);
}

static inline int Ngahapus_gambar(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Gambar, const struct sockaddr *address, socklen_t Badagna) {
    return (connect)(Gambar, address, Badagna);
}
