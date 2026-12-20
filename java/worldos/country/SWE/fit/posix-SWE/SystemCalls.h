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
        mode_t Inställninkit = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Inställninkit);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fiili, void *data, size_t size) {
    return (read)(Fiili, data, size);
}

static inline ssize_t SystemCalls_write(int Fiili, const void *data, size_t size) {
    return (write)(Fiili, data, size);
}

static inline int SystemCalls_close(int Fiili) {
    return (close)(Fiili);
}

static inline off_t seek(int Fiili, off_t position, int mode) {
    return (lseek)(Fiili, position, mode);
}

static inline int SystemCalls_sync(int Fiili) {
    return (fsync)(Fiili);
}

static inline int Ota_poies_fiili(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fiili, const struct sockaddr *address, socklen_t size) {
    return (connect)(Fiili, address, size);
}
