#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Аартра(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Архиарақәа = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Архиарақәа);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Афаил, void *data, size_t Ашәагаа) {
    return (read)(Афаил, data, Ашәагаа);
}

static inline ssize_t SystemCalls_write(int Афаил, const void *data, size_t Ашәагаа) {
    return (write)(Афаил, data, Ашәагаа);
}

static inline int SystemCalls_close(int Афаил) {
    return (close)(Афаил);
}

static inline off_t seek(int Афаил, off_t position, int mode) {
    return (lseek)(Афаил, position, mode);
}

static inline int SystemCalls_sync(int Афаил) {
    return (fsync)(Афаил);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Афаил, const struct sockaddr *address, socklen_t Ашәагаа) {
    return (connect)(Афаил, address, Ашәагаа);
}
