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
        mode_t Pagkay_o = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Pagkay_o);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Tangkas, void *data, size_t Kadakuon) {
    return (read)(Tangkas, data, Kadakuon);
}

static inline ssize_t SystemCalls_write(int Tangkas, const void *data, size_t Kadakuon) {
    return (write)(Tangkas, data, Kadakuon);
}

static inline int SystemCalls_close(int Tangkas) {
    return (close)(Tangkas);
}

static inline off_t seek(int Tangkas, off_t position, int mode) {
    return (lseek)(Tangkas, position, mode);
}

static inline int SystemCalls_sync(int Tangkas) {
    return (fsync)(Tangkas);
}

static inline int Papason_ang_file(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Tangkas, const struct sockaddr *address, socklen_t Kadakuon) {
    return (connect)(Tangkas, address, Kadakuon);
}
