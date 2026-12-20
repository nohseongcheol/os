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
        mode_t 𑄥𑄬𑄑𑄨𑄁𑄥𑄴 = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, 𑄥𑄬𑄑𑄨𑄁𑄥𑄴);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int 𑄜𑄭𑄣𑄴, void *data, size_t size) {
    return (read)(𑄜𑄭𑄣𑄴, data, size);
}

static inline ssize_t SystemCalls_write(int 𑄜𑄭𑄣𑄴, const void *data, size_t size) {
    return (write)(𑄜𑄭𑄣𑄴, data, size);
}

static inline int SystemCalls_close(int 𑄜𑄭𑄣𑄴) {
    return (close)(𑄜𑄭𑄣𑄴);
}

static inline off_t seek(int 𑄜𑄭𑄣𑄴, off_t position, int mode) {
    return (lseek)(𑄜𑄭𑄣𑄴, position, mode);
}

static inline int SystemCalls_sync(int 𑄜𑄭𑄣𑄴) {
    return (fsync)(𑄜𑄭𑄣𑄴);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int 𑄜𑄭𑄣𑄴, const struct sockaddr *address, socklen_t size) {
    return (connect)(𑄜𑄭𑄣𑄴, address, size);
}
