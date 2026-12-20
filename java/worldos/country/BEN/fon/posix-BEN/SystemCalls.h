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
        mode_t Tito_é_ba_wɛ_é_ɖé_é = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Tito_é_ba_wɛ_é_ɖé_é);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Wégba, void *data, size_t size) {
    return (read)(Wégba, data, size);
}

static inline ssize_t SystemCalls_write(int Wégba, const void *data, size_t size) {
    return (write)(Wégba, data, size);
}

static inline int SystemCalls_close(int Wégba) {
    return (close)(Wégba);
}

static inline off_t seek(int Wégba, off_t position, int mode) {
    return (lseek)(Wégba, position, mode);
}

static inline int SystemCalls_sync(int Wégba) {
    return (fsync)(Wégba);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Wégba, const struct sockaddr *address, socklen_t size) {
    return (connect)(Wégba, address, size);
}
