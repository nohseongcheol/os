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
        mode_t སྒྲིག_བཀོད = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, སྒྲིག_བཀོད);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ཡིག_ཆ, void *data, size_t ཆེ_ཆུང) {
    return (read)(ཡིག_ཆ, data, ཆེ_ཆུང);
}

static inline ssize_t SystemCalls_write(int ཡིག_ཆ, const void *data, size_t ཆེ_ཆུང) {
    return (write)(ཡིག_ཆ, data, ཆེ_ཆུང);
}

static inline int SystemCalls_close(int ཡིག_ཆ) {
    return (close)(ཡིག_ཆ);
}

static inline off_t seek(int ཡིག_ཆ, off_t position, int mode) {
    return (lseek)(ཡིག_ཆ, position, mode);
}

static inline int SystemCalls_sync(int ཡིག_ཆ) {
    return (fsync)(ཡིག_ཆ);
}

static inline int ཡིག_ཆ_སུབས_ཤིག(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ཡིག_ཆ, const struct sockaddr *address, socklen_t ཆེ_ཆུང) {
    return (connect)(ཡིག_ཆ, address, ཆེ_ཆུང);
}
