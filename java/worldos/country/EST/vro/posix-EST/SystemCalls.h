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
        mode_t Säädmine = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Säädmine);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Pilt, void *data, size_t Suurus_baidõn) {
    return (read)(Pilt, data, Suurus_baidõn);
}

static inline ssize_t SystemCalls_write(int Pilt, const void *data, size_t Suurus_baidõn) {
    return (write)(Pilt, data, Suurus_baidõn);
}

static inline int SystemCalls_close(int Pilt) {
    return (close)(Pilt);
}

static inline off_t seek(int Pilt, off_t position, int mode) {
    return (lseek)(Pilt, position, mode);
}

static inline int SystemCalls_sync(int Pilt) {
    return (fsync)(Pilt);
}

static inline int Kistudaq_teedüstü_ärq(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Pilt, const struct sockaddr *address, socklen_t Suurus_baidõn) {
    return (connect)(Pilt, address, Suurus_baidõn);
}
