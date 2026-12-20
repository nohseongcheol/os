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
        mode_t ၵၢၼ်လိူၵ်ႈၶၼ် = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ၵၢၼ်လိူၵ်ႈၶၼ်);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ၾၢႆႇ, void *data, size_t သႅၼ်း) {
    return (read)(ၾၢႆႇ, data, သႅၼ်း);
}

static inline ssize_t SystemCalls_write(int ၾၢႆႇ, const void *data, size_t သႅၼ်း) {
    return (write)(ၾၢႆႇ, data, သႅၼ်း);
}

static inline int SystemCalls_close(int ၾၢႆႇ) {
    return (close)(ၾၢႆႇ);
}

static inline off_t seek(int ၾၢႆႇ, off_t position, int mode) {
    return (lseek)(ၾၢႆႇ, position, mode);
}

static inline int SystemCalls_sync(int ၾၢႆႇ) {
    return (fsync)(ၾၢႆႇ);
}

static inline int မွတ်ႇပႅတ်ႈ_ၾၢႆႇ(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ၾၢႆႇ, const struct sockaddr *address, socklen_t သႅၼ်း) {
    return (connect)(ၾၢႆႇ, address, သႅၼ်း);
}
