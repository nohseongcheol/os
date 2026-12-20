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
        mode_t Saray_setting = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Saray_setting);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Say_File, void *data, size_t size) {
    return (read)(Say_File, data, size);
}

static inline ssize_t SystemCalls_write(int Say_File, const void *data, size_t size) {
    return (write)(Say_File, data, size);
}

static inline int SystemCalls_close(int Say_File) {
    return (close)(Say_File);
}

static inline off_t seek(int Say_File, off_t position, int mode) {
    return (lseek)(Say_File, position, mode);
}

static inline int SystemCalls_sync(int Say_File) {
    return (fsync)(Say_File);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Say_File, const struct sockaddr *address, socklen_t size) {
    return (connect)(Say_File, address, size);
}
