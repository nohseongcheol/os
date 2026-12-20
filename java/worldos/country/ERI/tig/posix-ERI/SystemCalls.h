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
        mode_t ቃነዮት = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ቃነዮት);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ፈይል, void *data, size_t size) {
    return (read)(ፈይል, data, size);
}

static inline ssize_t SystemCalls_write(int ፈይል, const void *data, size_t size) {
    return (write)(ፈይል, data, size);
}

static inline int SystemCalls_close(int ፈይል) {
    return (close)(ፈይል);
}

static inline off_t seek(int ፈይል, off_t position, int mode) {
    return (lseek)(ፈይል, position, mode);
}

static inline int SystemCalls_sync(int ፈይል) {
    return (fsync)(ፈይል);
}

static inline int ፋይል_ምሳሖ(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ፈይል, const struct sockaddr *address, socklen_t size) {
    return (connect)(ፈይል, address, size);
}
