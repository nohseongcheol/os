#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *راہ, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t سیٹنگاں = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(راہ, mode, سیٹنگاں);
    }
    return (open)(راہ, mode);
}

static inline ssize_t SystemCalls_read(int فائل, void *کوائف, size_t size) {
    return (read)(فائل, کوائف, size);
}

static inline ssize_t لکھو(int فائل, const void *کوائف, size_t size) {
    return (write)(فائل, کوائف, size);
}

static inline int بند_کرو(int فائل) {
    return (close)(فائل);
}

static inline off_t seek(int فائل, off_t position, int mode) {
    return (lseek)(فائل, position, mode);
}

static inline int SystemCalls_sync(int فائل) {
    return (fsync)(فائل);
}

static inline int SystemCalls_remove(const char *راہ) {
    return (unlink)(راہ);
}

static inline int SystemCalls_connect(int فائل, const struct sockaddr *address, socklen_t size) {
    return (connect)(فائل, address, size);
}
