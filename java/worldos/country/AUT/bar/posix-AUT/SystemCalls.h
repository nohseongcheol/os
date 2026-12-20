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
        mode_t Eihstellungan = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Eihstellungan);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Datei, void *data, size_t Greess) {
    return (read)(Datei, data, Greess);
}

static inline ssize_t SystemCalls_write(int Datei, const void *data, size_t Greess) {
    return (write)(Datei, data, Greess);
}

static inline int SystemCalls_close(int Datei) {
    return (close)(Datei);
}

static inline off_t seek(int Datei, off_t position, int mode) {
    return (lseek)(Datei, position, mode);
}

static inline int SystemCalls_sync(int Datei) {
    return (fsync)(Datei);
}

static inline int Lésch_dé_Daatei(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Datei, const struct sockaddr *address, socklen_t Greess) {
    return (connect)(Datei, address, Greess);
}
