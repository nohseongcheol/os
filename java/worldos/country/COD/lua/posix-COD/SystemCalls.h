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
        mode_t Bulongolodi = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Bulongolodi);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Kasheta_ka_mfishii, void *data, size_t size) {
    return (read)(Kasheta_ka_mfishii, data, size);
}

static inline ssize_t SystemCalls_write(int Kasheta_ka_mfishii, const void *data, size_t size) {
    return (write)(Kasheta_ka_mfishii, data, size);
}

static inline int SystemCalls_close(int Kasheta_ka_mfishii) {
    return (close)(Kasheta_ka_mfishii);
}

static inline off_t seek(int Kasheta_ka_mfishii, off_t position, int mode) {
    return (lseek)(Kasheta_ka_mfishii, position, mode);
}

static inline int SystemCalls_sync(int Kasheta_ka_mfishii) {
    return (fsync)(Kasheta_ka_mfishii);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Kasheta_ka_mfishii, const struct sockaddr *address, socklen_t size) {
    return (connect)(Kasheta_ka_mfishii, address, size);
}
