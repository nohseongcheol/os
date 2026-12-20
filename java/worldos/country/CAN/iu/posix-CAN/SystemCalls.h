#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *aqqut, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t settings = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(aqqut, mode, settings);
    }
    return (open)(aqqut, mode);
}

static inline ssize_t SystemCalls_read(int ini, void *titiqqat, size_t size) {
    return (read)(ini, titiqqat, size);
}

static inline ssize_t titiraq(int ini, const void *titiqqat, size_t size) {
    return (write)(ini, titiqqat, size);
}

static inline int matuli(int ini) {
    return (close)(ini);
}

static inline off_t seek(int ini, off_t position, int mode) {
    return (lseek)(ini, position, mode);
}

static inline int SystemCalls_sync(int ini) {
    return (fsync)(ini);
}

static inline int SystemCalls_remove(const char *aqqut) {
    return (unlink)(aqqut);
}

static inline int kasurli(int ini, const struct sockaddr *address, socklen_t size) {
    return (connect)(ini, address, size);
}
