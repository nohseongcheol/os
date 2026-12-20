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
        mode_t सेटिङ्ग्स् = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, सेटिङ्ग्स्);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int सञ्चिका, void *data, size_t आकार) {
    return (read)(सञ्चिका, data, आकार);
}

static inline ssize_t SystemCalls_write(int सञ्चिका, const void *data, size_t आकार) {
    return (write)(सञ्चिका, data, आकार);
}

static inline int SystemCalls_close(int सञ्चिका) {
    return (close)(सञ्चिका);
}

static inline off_t seek(int सञ्चिका, off_t position, int mode) {
    return (lseek)(सञ्चिका, position, mode);
}

static inline int SystemCalls_sync(int सञ्चिका) {
    return (fsync)(सञ्चिका);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int सञ्चिका, const struct sockaddr *address, socklen_t आकार) {
    return (connect)(सञ्चिका, address, आकार);
}
