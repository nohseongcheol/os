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
        mode_t Lebse_zĩiga = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Lebse_zĩiga);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Fisiye, void *data, size_t Tʋʋmdã_sõor) {
    return (read)(Fisiye, data, Tʋʋmdã_sõor);
}

static inline ssize_t SystemCalls_write(int Fisiye, const void *data, size_t Tʋʋmdã_sõor) {
    return (write)(Fisiye, data, Tʋʋmdã_sõor);
}

static inline int SystemCalls_close(int Fisiye) {
    return (close)(Fisiye);
}

static inline off_t seek(int Fisiye, off_t position, int mode) {
    return (lseek)(Fisiye, position, mode);
}

static inline int SystemCalls_sync(int Fisiye) {
    return (fsync)(Fisiye);
}

static inline int Yãk_y_n_yiis_y(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Fisiye, const struct sockaddr *address, socklen_t Tʋʋmdã_sõor) {
    return (connect)(Fisiye, address, Tʋʋmdã_sõor);
}
