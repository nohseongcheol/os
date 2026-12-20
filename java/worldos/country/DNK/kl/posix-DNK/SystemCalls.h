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

static inline ssize_t SystemCalls_read(int Assiliaq, void *data, size_t size) {
    return (read)(Assiliaq, data, size);
}

static inline ssize_t SystemCalls_write(int Assiliaq, const void *data, size_t size) {
    return (write)(Assiliaq, data, size);
}

static inline int SystemCalls_close(int Assiliaq) {
    return (close)(Assiliaq);
}

static inline off_t seek(int Assiliaq, off_t position, int mode) {
    return (lseek)(Assiliaq, position, mode);
}

static inline int SystemCalls_sync(int Assiliaq) {
    return (fsync)(Assiliaq);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Assiliaq, const struct sockaddr *address, socklen_t size) {
    return (connect)(Assiliaq, address, size);
}
