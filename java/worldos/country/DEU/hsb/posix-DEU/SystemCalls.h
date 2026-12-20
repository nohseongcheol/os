#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Wočinić(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Nastajenja = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Nastajenja);
    }
    return (open)(path, mode);
}

static inline ssize_t Čitać(int Dataja, void *data, size_t wulkosć_byte) {
    return (read)(Dataja, data, wulkosć_byte);
}

static inline ssize_t Pisać(int Dataja, const void *data, size_t wulkosć_byte) {
    return (write)(Dataja, data, wulkosć_byte);
}

static inline int SystemCalls_close(int Dataja) {
    return (close)(Dataja);
}

static inline off_t seek(int Dataja, off_t position, int mode) {
    return (lseek)(Dataja, position, mode);
}

static inline int SystemCalls_sync(int Dataja) {
    return (fsync)(Dataja);
}

static inline int Zničić(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Dataja, const struct sockaddr *address, socklen_t wulkosć_byte) {
    return (connect)(Dataja, address, wulkosć_byte);
}
