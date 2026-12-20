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
        mode_t პარამეტრეფი = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, პარამეტრეფი);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ფაილი, void *data, size_t ზჷმა) {
    return (read)(ფაილი, data, ზჷმა);
}

static inline ssize_t SystemCalls_write(int ფაილი, const void *data, size_t ზჷმა) {
    return (write)(ფაილი, data, ზჷმა);
}

static inline int SystemCalls_close(int ფაილი) {
    return (close)(ფაილი);
}

static inline off_t seek(int ფაილი, off_t position, int mode) {
    return (lseek)(ფაილი, position, mode);
}

static inline int SystemCalls_sync(int ფაილი) {
    return (fsync)(ფაილი);
}

static inline int ფაილიშ_ლასუა(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ფაილი, const struct sockaddr *address, socklen_t ზჷმა) {
    return (connect)(ფაილი, address, ზჷმა);
}
