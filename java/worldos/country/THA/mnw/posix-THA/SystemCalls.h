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
        mode_t ဖျေဟ်ဒၞာဲ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ဖျေဟ်ဒၞာဲ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ဝှာင်, void *data, size_t ဇမၞော်ဇြာက်) {
    return (read)(ဝှာင်, data, ဇမၞော်ဇြာက်);
}

static inline ssize_t SystemCalls_write(int ဝှာင်, const void *data, size_t ဇမၞော်ဇြာက်) {
    return (write)(ဝှာင်, data, ဇမၞော်ဇြာက်);
}

static inline int SystemCalls_close(int ဝှာင်) {
    return (close)(ဝှာင်);
}

static inline off_t seek(int ဝှာင်, off_t position, int mode) {
    return (lseek)(ဝှာင်, position, mode);
}

static inline int SystemCalls_sync(int ဝှာင်) {
    return (fsync)(ဝှာင်);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ဝှာင်, const struct sockaddr *address, socklen_t ဇမၞော်ဇြာက်) {
    return (connect)(ဝှာင်, address, ဇမၞော်ဇြာက်);
}
