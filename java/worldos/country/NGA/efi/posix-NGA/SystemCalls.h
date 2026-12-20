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
        mode_t Ndutịm = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Ndutịm);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int N̄wetnnịm_n̄kpọ, void *data, size_t size) {
    return (read)(N̄wetnnịm_n̄kpọ, data, size);
}

static inline ssize_t SystemCalls_write(int N̄wetnnịm_n̄kpọ, const void *data, size_t size) {
    return (write)(N̄wetnnịm_n̄kpọ, data, size);
}

static inline int SystemCalls_close(int N̄wetnnịm_n̄kpọ) {
    return (close)(N̄wetnnịm_n̄kpọ);
}

static inline off_t seek(int N̄wetnnịm_n̄kpọ, off_t position, int mode) {
    return (lseek)(N̄wetnnịm_n̄kpọ, position, mode);
}

static inline int SystemCalls_sync(int N̄wetnnịm_n̄kpọ) {
    return (fsync)(N̄wetnnịm_n̄kpọ);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int N̄wetnnịm_n̄kpọ, const struct sockaddr *address, socklen_t size) {
    return (connect)(N̄wetnnịm_n̄kpọ, address, size);
}
