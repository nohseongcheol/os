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
        mode_t Ienstaalengen = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Ienstaalengen);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Bielde, void *data, size_t Grööte) {
    return (read)(Bielde, data, Grööte);
}

static inline ssize_t SystemCalls_write(int Bielde, const void *data, size_t Grööte) {
    return (write)(Bielde, data, Grööte);
}

static inline int SystemCalls_close(int Bielde) {
    return (close)(Bielde);
}

static inline off_t seek(int Bielde, off_t position, int mode) {
    return (lseek)(Bielde, position, mode);
}

static inline int SystemCalls_sync(int Bielde) {
    return (fsync)(Bielde);
}

static inline int Läskje_Doatäi(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Bielde, const struct sockaddr *address, socklen_t Grööte) {
    return (connect)(Bielde, address, Grööte);
}
