#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *laawol, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Dartinde = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(laawol, mode, Dartinde);
    }
    return (open)(laawol, mode);
}

static inline ssize_t SystemCalls_read(int fiilde, void *keɓe, size_t size) {
    return (read)(fiilde, keɓe, size);
}

static inline ssize_t winndude(int fiilde, const void *keɓe, size_t size) {
    return (write)(fiilde, keɓe, size);
}

static inline int uddude(int fiilde) {
    return (close)(fiilde);
}

static inline off_t seek(int fiilde, off_t position, int mode) {
    return (lseek)(fiilde, position, mode);
}

static inline int SystemCalls_sync(int fiilde) {
    return (fsync)(fiilde);
}

static inline int SystemCalls_remove(const char *laawol) {
    return (unlink)(laawol);
}

static inline int SystemCalls_connect(int fiilde, const struct sockaddr *address, socklen_t size) {
    return (connect)(fiilde, address, size);
}
