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
        mode_t строи = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, строи);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int дѣло, void *data, size_t мѣра) {
    return (read)(дѣло, data, мѣра);
}

static inline ssize_t SystemCalls_write(int дѣло, const void *data, size_t мѣра) {
    return (write)(дѣло, data, мѣра);
}

static inline int SystemCalls_close(int дѣло) {
    return (close)(дѣло);
}

static inline off_t seek(int дѣло, off_t position, int mode) {
    return (lseek)(дѣло, position, mode);
}

static inline int SystemCalls_sync(int дѣло) {
    return (fsync)(дѣло);
}

static inline int дѣла_поничьжєниѥ(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int дѣло, const struct sockaddr *address, socklen_t мѣра) {
    return (connect)(дѣло, address, мѣра);
}
