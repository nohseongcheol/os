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
        mode_t yumukaturuçawa_etá = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, yumukaturuçawa_etá);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Mukatiurusawa, void *data, size_t size) {
    return (read)(Mukatiurusawa, data, size);
}

static inline ssize_t SystemCalls_write(int Mukatiurusawa, const void *data, size_t size) {
    return (write)(Mukatiurusawa, data, size);
}

static inline int SystemCalls_close(int Mukatiurusawa) {
    return (close)(Mukatiurusawa);
}

static inline off_t seek(int Mukatiurusawa, off_t position, int mode) {
    return (lseek)(Mukatiurusawa, position, mode);
}

static inline int SystemCalls_sync(int Mukatiurusawa) {
    return (fsync)(Mukatiurusawa);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Mukatiurusawa, const struct sockaddr *address, socklen_t size) {
    return (connect)(Mukatiurusawa, address, size);
}
