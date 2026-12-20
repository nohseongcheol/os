#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Raba(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumeanttat;
        va_start(Argumeanttat, mode);
        mode_t Ásahusat = va_arg(Argumeanttat, mode_t);
        va_end(Argumeanttat);
        return (open)(path, mode, Ásahusat);
    }
    return (open)(path, mode);
}

static inline ssize_t Loga(int Fiila, void *data, size_t Sturrodat) {
    return (read)(Fiila, data, Sturrodat);
}

static inline ssize_t Čále(int Fiila, const void *data, size_t Sturrodat) {
    return (write)(Fiila, data, Sturrodat);
}

static inline int Gidde(int Fiila) {
    return (close)(Fiila);
}

static inline off_t seek(int Fiila, off_t position, int mode) {
    return (lseek)(Fiila, position, mode);
}

static inline int SystemCalls_sync(int Fiila) {
    return (fsync)(Fiila);
}

static inline int Váldde_eret(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fiila, const struct sockaddr *address, socklen_t Sturrodat) {
    return (connect)(Fiila, address, Sturrodat);
}
