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
        mode_t Mga_setting = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Mga_setting);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Paypay, void *data, size_t Kadako) {
    return (read)(Paypay, data, Kadako);
}

static inline ssize_t SystemCalls_write(int Paypay, const void *data, size_t Kadako) {
    return (write)(Paypay, data, Kadako);
}

static inline int SystemCalls_close(int Paypay) {
    return (close)(Paypay);
}

static inline off_t seek(int Paypay, off_t position, int mode) {
    return (lseek)(Paypay, position, mode);
}

static inline int SystemCalls_sync(int Paypay) {
    return (fsync)(Paypay);
}

static inline int Igpara_an_file(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Paypay, const struct sockaddr *address, socklen_t Kadako) {
    return (connect)(Paypay, address, Kadako);
}
