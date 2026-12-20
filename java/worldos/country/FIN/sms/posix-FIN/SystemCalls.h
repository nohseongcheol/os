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
        mode_t Asetõõzz = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Asetõõzz);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Teâttõs, void *data, size_t Šorradvuõtt) {
    return (read)(Teâttõs, data, Šorradvuõtt);
}

static inline ssize_t SystemCalls_write(int Teâttõs, const void *data, size_t Šorradvuõtt) {
    return (write)(Teâttõs, data, Šorradvuõtt);
}

static inline int SystemCalls_close(int Teâttõs) {
    return (close)(Teâttõs);
}

static inline off_t seek(int Teâttõs, off_t position, int mode) {
    return (lseek)(Teâttõs, position, mode);
}

static inline int SystemCalls_sync(int Teâttõs) {
    return (fsync)(Teâttõs);
}

static inline int Jaukkâd_teâttõõzz(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Teâttõs, const struct sockaddr *address, socklen_t Šorradvuõtt) {
    return (connect)(Teâttõs, address, Šorradvuõtt);
}
