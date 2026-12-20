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
        mode_t Ebi_kukwataho = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Ebi_kukwataho);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fayiro, void *data, size_t size) {
    return (read)(Fayiro, data, size);
}

static inline ssize_t SystemCalls_write(int Fayiro, const void *data, size_t size) {
    return (write)(Fayiro, data, size);
}

static inline int SystemCalls_close(int Fayiro) {
    return (close)(Fayiro);
}

static inline off_t seek(int Fayiro, off_t position, int mode) {
    return (lseek)(Fayiro, position, mode);
}

static inline int SystemCalls_sync(int Fayiro) {
    return (fsync)(Fayiro);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fayiro, const struct sockaddr *address, socklen_t size) {
    return (connect)(Fayiro, address, size);
}
