#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int עפֿן(const char *path, int מאָדע, ...) {
    if ((מאָדע & O_CREAT)
#ifdef O_TMPFILE
        || (מאָדע & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, מאָדע);
        mode_t איינשטעלונגען = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, מאָדע, איינשטעלונגען);
    }
    return (open)(path, מאָדע);
}

static inline ssize_t SystemCalls_read(int טעקע, void *data, size_t גרײס) {
    return (read)(טעקע, data, גרײס);
}

static inline ssize_t SystemCalls_write(int טעקע, const void *data, size_t גרײס) {
    return (write)(טעקע, data, גרײס);
}

static inline int פֿאַרמאַך(int טעקע) {
    return (close)(טעקע);
}

static inline off_t seek(int טעקע, off_t position, int מאָדע) {
    return (lseek)(טעקע, position, מאָדע);
}

static inline int SystemCalls_sync(int טעקע) {
    return (fsync)(טעקע);
}

static inline int מעק_אויס_טעקע(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int טעקע, const struct sockaddr *address, socklen_t גרײס) {
    return (connect)(טעקע, address, גרײס);
}
