#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *पाथ, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t मांडावळी = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(पाथ, mode, मांडावळी);
    }
    return (open)(पाथ, mode);
}

static inline ssize_t SystemCalls_read(int फायल, void *डेटा, size_t size) {
    return (read)(फायल, डेटा, size);
}

static inline ssize_t बरोवचें(int फायल, const void *डेटा, size_t size) {
    return (write)(फायल, डेटा, size);
}

static inline int SystemCalls_close(int फायल) {
    return (close)(फायल);
}

static inline off_t seek(int फायल, off_t position, int mode) {
    return (lseek)(फायल, position, mode);
}

static inline int SystemCalls_sync(int फायल) {
    return (fsync)(फायल);
}

static inline int SystemCalls_remove(const char *पाथ) {
    return (unlink)(पाथ);
}

static inline int SystemCalls_connect(int फायल, const struct sockaddr *address, socklen_t size) {
    return (connect)(फायल, address, size);
}
