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
        mode_t settings = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, settings);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Εικόνα, void *data, size_t Μέγεθος) {
    return (read)(Εικόνα, data, Μέγεθος);
}

static inline ssize_t SystemCalls_write(int Εικόνα, const void *data, size_t Μέγεθος) {
    return (write)(Εικόνα, data, Μέγεθος);
}

static inline int SystemCalls_close(int Εικόνα) {
    return (close)(Εικόνα);
}

static inline off_t seek(int Εικόνα, off_t position, int mode) {
    return (lseek)(Εικόνα, position, mode);
}

static inline int SystemCalls_sync(int Εικόνα) {
    return (fsync)(Εικόνα);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Εικόνα, const struct sockaddr *address, socklen_t Μέγεθος) {
    return (connect)(Εικόνα, address, Μέγεθος);
}
