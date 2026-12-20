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
        mode_t सैटिंग्स = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, सैटिंग्स);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int संचिका, void *data, size_t size) {
    return (read)(संचिका, data, size);
}

static inline ssize_t SystemCalls_write(int संचिका, const void *data, size_t size) {
    return (write)(संचिका, data, size);
}

static inline int SystemCalls_close(int संचिका) {
    return (close)(संचिका);
}

static inline off_t seek(int संचिका, off_t position, int mode) {
    return (lseek)(संचिका, position, mode);
}

static inline int SystemCalls_sync(int संचिका) {
    return (fsync)(संचिका);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int संचिका, const struct sockaddr *address, socklen_t size) {
    return (connect)(संचिका, address, size);
}
