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
        mode_t ߟߊ߬ߓߍ߲߬ߢߐ߲߰ߡߦߊ߬ߘߊ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ߟߊ߬ߓߍ߲߬ߢߐ߲߰ߡߦߊ߬ߘߊ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ߞߐߕߐ߮, void *data, size_t ߢߊ߲ߞߊ߲) {
    return (read)(ߞߐߕߐ߮, data, ߢߊ߲ߞߊ߲);
}

static inline ssize_t SystemCalls_write(int ߞߐߕߐ߮, const void *data, size_t ߢߊ߲ߞߊ߲) {
    return (write)(ߞߐߕߐ߮, data, ߢߊ߲ߞߊ߲);
}

static inline int SystemCalls_close(int ߞߐߕߐ߮) {
    return (close)(ߞߐߕߐ߮);
}

static inline off_t seek(int ߞߐߕߐ߮, off_t position, int mode) {
    return (lseek)(ߞߐߕߐ߮, position, mode);
}

static inline int SystemCalls_sync(int ߞߐߕߐ߮) {
    return (fsync)(ߞߐߕߐ߮);
}

static inline int ߞߐߕߐ߮_ߖߏ߰ߛߌ߬(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ߞߐߕߐ߮, const struct sockaddr *address, socklen_t ߢߊ߲ߞߊ߲) {
    return (connect)(ߞߐߕߐ߮, address, ߢߊ߲ߞߊ߲);
}
