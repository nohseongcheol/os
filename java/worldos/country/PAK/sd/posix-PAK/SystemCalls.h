#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *راههه, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t سيٽنگون = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(راههه, mode, سيٽنگون);
    }
    return (open)(راههه, mode);
}

static inline ssize_t SystemCalls_read(int فائل, void *ڪوائف, size_t ماپَ) {
    return (read)(فائل, ڪوائف, ماپَ);
}

static inline ssize_t لکو(int فائل, const void *ڪوائف, size_t ماپَ) {
    return (write)(فائل, ڪوائف, ماپَ);
}

static inline int SystemCalls_close(int فائل) {
    return (close)(فائل);
}

static inline off_t seek(int فائل, off_t position, int mode) {
    return (lseek)(فائل, position, mode);
}

static inline int SystemCalls_sync(int فائل) {
    return (fsync)(فائل);
}

static inline int فائيل_ڊاهيو(const char *راههه) {
    return (unlink)(راههه);
}

static inline int SystemCalls_connect(int فائل, const struct sockaddr *address, socklen_t ماپَ) {
    return (connect)(فائل, address, ماپَ);
}
