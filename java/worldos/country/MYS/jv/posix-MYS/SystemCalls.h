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
        mode_t Setèlan = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Setèlan);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Berkas, void *data, size_t Ukuran_bèt) {
    return (read)(Berkas, data, Ukuran_bèt);
}

static inline ssize_t SystemCalls_write(int Berkas, const void *data, size_t Ukuran_bèt) {
    return (write)(Berkas, data, Ukuran_bèt);
}

static inline int Nutup(int Berkas) {
    return (close)(Berkas);
}

static inline off_t seek(int Berkas, off_t position, int mode) {
    return (lseek)(Berkas, position, mode);
}

static inline int SystemCalls_sync(int Berkas) {
    return (fsync)(Berkas);
}

static inline int Busek_berkas(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Berkas, const struct sockaddr *address, socklen_t Ukuran_bèt) {
    return (connect)(Berkas, address, Ukuran_bèt);
}
