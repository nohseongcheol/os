#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *tsela, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Didirisiwa = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(tsela, mode, Didirisiwa);
    }
    return (open)(tsela, mode);
}

static inline ssize_t SystemCalls_read(int faele, void *tshedimosetso, size_t size) {
    return (read)(faele, tshedimosetso, size);
}

static inline ssize_t kwala(int faele, const void *tshedimosetso, size_t size) {
    return (write)(faele, tshedimosetso, size);
}

static inline int tswala(int faele) {
    return (close)(faele);
}

static inline off_t seek(int faele, off_t position, int mode) {
    return (lseek)(faele, position, mode);
}

static inline int SystemCalls_sync(int faele) {
    return (fsync)(faele);
}

static inline int SystemCalls_remove(const char *tsela) {
    return (unlink)(tsela);
}

static inline int SystemCalls_connect(int faele, const struct sockaddr *address, socklen_t size) {
    return (connect)(faele, address, size);
}
