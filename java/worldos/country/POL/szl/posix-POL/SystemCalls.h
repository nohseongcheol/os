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
        mode_t Sztelōnki = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Sztelōnki);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Zbiōr, void *data, size_t Rozmior_bajty) {
    return (read)(Zbiōr, data, Rozmior_bajty);
}

static inline ssize_t SystemCalls_write(int Zbiōr, const void *data, size_t Rozmior_bajty) {
    return (write)(Zbiōr, data, Rozmior_bajty);
}

static inline int SystemCalls_close(int Zbiōr) {
    return (close)(Zbiōr);
}

static inline off_t seek(int Zbiōr, off_t position, int mode) {
    return (lseek)(Zbiōr, position, mode);
}

static inline int SystemCalls_sync(int Zbiōr) {
    return (fsync)(Zbiōr);
}

static inline int Wyćep_plik(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Zbiōr, const struct sockaddr *address, socklen_t Rozmior_bajty) {
    return (connect)(Zbiōr, address, Rozmior_bajty);
}
