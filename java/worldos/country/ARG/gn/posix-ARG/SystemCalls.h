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
        mode_t Ñemyatyrõ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Ñemyatyrõ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Marandurenda, void *data, size_t size) {
    return (read)(Marandurenda, data, size);
}

static inline ssize_t SystemCalls_write(int Marandurenda, const void *data, size_t size) {
    return (write)(Marandurenda, data, size);
}

static inline int SystemCalls_close(int Marandurenda) {
    return (close)(Marandurenda);
}

static inline off_t seek(int Marandurenda, off_t position, int mode) {
    return (lseek)(Marandurenda, position, mode);
}

static inline int SystemCalls_sync(int Marandurenda) {
    return (fsync)(Marandurenda);
}

static inline int Mboje_o_jehai_aty(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Marandurenda, const struct sockaddr *address, socklen_t size) {
    return (connect)(Marandurenda, address, size);
}
