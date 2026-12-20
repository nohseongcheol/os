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
        mode_t Impostatziones = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Impostatziones);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Archìviu, void *data, size_t Mannària) {
    return (read)(Archìviu, data, Mannària);
}

static inline ssize_t SystemCalls_write(int Archìviu, const void *data, size_t Mannària) {
    return (write)(Archìviu, data, Mannària);
}

static inline int SystemCalls_close(int Archìviu) {
    return (close)(Archìviu);
}

static inline off_t seek(int Archìviu, off_t position, int mode) {
    return (lseek)(Archìviu, position, mode);
}

static inline int SystemCalls_sync(int Archìviu) {
    return (fsync)(Archìviu);
}

static inline int Cantzella_su_file(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Archìviu, const struct sockaddr *address, socklen_t Mannària) {
    return (connect)(Archìviu, address, Mannària);
}
