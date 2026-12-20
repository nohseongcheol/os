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
        mode_t Ϩⲁⲛϫⲓⲛⲥⲉⲙⲛⲓ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Ϩⲁⲛϫⲓⲛⲥⲉⲙⲛⲓ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Ⲡⲕⲟⲓϩⲓ, void *data, size_t size) {
    return (read)(Ⲡⲕⲟⲓϩⲓ, data, size);
}

static inline ssize_t SystemCalls_write(int Ⲡⲕⲟⲓϩⲓ, const void *data, size_t size) {
    return (write)(Ⲡⲕⲟⲓϩⲓ, data, size);
}

static inline int SystemCalls_close(int Ⲡⲕⲟⲓϩⲓ) {
    return (close)(Ⲡⲕⲟⲓϩⲓ);
}

static inline off_t seek(int Ⲡⲕⲟⲓϩⲓ, off_t position, int mode) {
    return (lseek)(Ⲡⲕⲟⲓϩⲓ, position, mode);
}

static inline int SystemCalls_sync(int Ⲡⲕⲟⲓϩⲓ) {
    return (fsync)(Ⲡⲕⲟⲓϩⲓ);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Ⲡⲕⲟⲓϩⲓ, const struct sockaddr *address, socklen_t size) {
    return (connect)(Ⲡⲕⲟⲓϩⲓ, address, size);
}
