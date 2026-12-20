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
        mode_t Asâttâsah = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Asâttâsah);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Tiätuvuárkká, void *data, size_t Stuárudâh) {
    return (read)(Tiätuvuárkká, data, Stuárudâh);
}

static inline ssize_t SystemCalls_write(int Tiätuvuárkká, const void *data, size_t Stuárudâh) {
    return (write)(Tiätuvuárkká, data, Stuárudâh);
}

static inline int SystemCalls_close(int Tiätuvuárkká) {
    return (close)(Tiätuvuárkká);
}

static inline off_t seek(int Tiätuvuárkká, off_t position, int mode) {
    return (lseek)(Tiätuvuárkká, position, mode);
}

static inline int SystemCalls_sync(int Tiätuvuárkká) {
    return (fsync)(Tiätuvuárkká);
}

static inline int Siho_tiätuvuárhá(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Tiätuvuárkká, const struct sockaddr *address, socklen_t Stuárudâh) {
    return (connect)(Tiätuvuárkká, address, Stuárudâh);
}
