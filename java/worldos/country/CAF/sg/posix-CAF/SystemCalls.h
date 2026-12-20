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
        mode_t A_ngbakuru_ti_kussala = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, A_ngbakuru_ti_kussala);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int A_yeke_wara_ni, void *data, size_t size) {
    return (read)(A_yeke_wara_ni, data, size);
}

static inline ssize_t SystemCalls_write(int A_yeke_wara_ni, const void *data, size_t size) {
    return (write)(A_yeke_wara_ni, data, size);
}

static inline int SystemCalls_close(int A_yeke_wara_ni) {
    return (close)(A_yeke_wara_ni);
}

static inline off_t seek(int A_yeke_wara_ni, off_t position, int mode) {
    return (lseek)(A_yeke_wara_ni, position, mode);
}

static inline int SystemCalls_sync(int A_yeke_wara_ni) {
    return (fsync)(A_yeke_wara_ni);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int A_yeke_wara_ni, const struct sockaddr *address, socklen_t size) {
    return (connect)(A_yeke_wara_ni, address, size);
}
