#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Duverta(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Paràmeter = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Paràmeter);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Archivi, void *data, size_t Amzura_an_otet) {
    return (read)(Archivi, data, Amzura_an_otet);
}

static inline ssize_t SystemCalls_write(int Archivi, const void *data, size_t Amzura_an_otet) {
    return (write)(Archivi, data, Amzura_an_otet);
}

static inline int SystemCalls_close(int Archivi) {
    return (close)(Archivi);
}

static inline off_t seek(int Archivi, off_t position, int mode) {
    return (lseek)(Archivi, position, mode);
}

static inline int SystemCalls_sync(int Archivi) {
    return (fsync)(Archivi);
}

static inline int Dëscancelé_l_archivi(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Archivi, const struct sockaddr *address, socklen_t Amzura_an_otet) {
    return (connect)(Archivi, address, Amzura_an_otet);
}
