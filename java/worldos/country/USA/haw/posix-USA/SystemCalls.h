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

static inline ssize_t SystemCalls_read(int Waihona, void *data, size_t Nui) {
    return (read)(Waihona, data, Nui);
}

static inline ssize_t SystemCalls_write(int Waihona, const void *data, size_t Nui) {
    return (write)(Waihona, data, Nui);
}

static inline int SystemCalls_close(int Waihona) {
    return (close)(Waihona);
}

static inline off_t seek(int Waihona, off_t position, int mode) {
    return (lseek)(Waihona, position, mode);
}

static inline int SystemCalls_sync(int Waihona) {
    return (fsync)(Waihona);
}

static inline int Holoi_i_ka_waihona(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Waihona, const struct sockaddr *address, socklen_t Nui) {
    return (connect)(Waihona, address, Nui);
}
