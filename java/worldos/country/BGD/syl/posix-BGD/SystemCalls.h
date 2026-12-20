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
        mode_t ꠑꠤꠇꠑꠣꠇ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ꠑꠤꠇꠑꠣꠇ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ꠚꠣꠁꠟ, void *data, size_t ꠍꠣꠁꠎ) {
    return (read)(ꠚꠣꠁꠟ, data, ꠍꠣꠁꠎ);
}

static inline ssize_t SystemCalls_write(int ꠚꠣꠁꠟ, const void *data, size_t ꠍꠣꠁꠎ) {
    return (write)(ꠚꠣꠁꠟ, data, ꠍꠣꠁꠎ);
}

static inline int SystemCalls_close(int ꠚꠣꠁꠟ) {
    return (close)(ꠚꠣꠁꠟ);
}

static inline off_t seek(int ꠚꠣꠁꠟ, off_t position, int mode) {
    return (lseek)(ꠚꠣꠁꠟ, position, mode);
}

static inline int SystemCalls_sync(int ꠚꠣꠁꠟ) {
    return (fsync)(ꠚꠣꠁꠟ);
}

static inline int ꠚꠣꠁꠟ_ꠙꠣꠟꠣꠁꠖꠦꠁꠘ(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ꠚꠣꠁꠟ, const struct sockaddr *address, socklen_t ꠍꠣꠁꠎ) {
    return (connect)(ꠚꠣꠁꠟ, address, ꠍꠣꠁꠎ);
}
