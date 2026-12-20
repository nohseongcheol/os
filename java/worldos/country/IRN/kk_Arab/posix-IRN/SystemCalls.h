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
        mode_t settings = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, settings);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int فايل_بەتى, void *data, size_t مولشەرى) {
    return (read)(فايل_بەتى, data, مولشەرى);
}

static inline ssize_t SystemCalls_write(int فايل_بەتى, const void *data, size_t مولشەرى) {
    return (write)(فايل_بەتى, data, مولشەرى);
}

static inline int SystemCalls_close(int فايل_بەتى) {
    return (close)(فايل_بەتى);
}

static inline off_t seek(int فايل_بەتى, off_t position, int mode) {
    return (lseek)(فايل_بەتى, position, mode);
}

static inline int SystemCalls_sync(int فايل_بەتى) {
    return (fsync)(فايل_بەتى);
}

static inline int فايلدى_جويۋ(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int فايل_بەتى, const struct sockaddr *address, socklen_t مولشەرى) {
    return (connect)(فايل_بەتى, address, مولشەرى);
}
