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
        mode_t सेटिङ्ग = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, सेटिङ्ग);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int फ़ाइल, void *data, size_t आकार) {
    return (read)(फ़ाइल, data, आकार);
}

static inline ssize_t SystemCalls_write(int फ़ाइल, const void *data, size_t आकार) {
    return (write)(फ़ाइल, data, आकार);
}

static inline int SystemCalls_close(int फ़ाइल) {
    return (close)(फ़ाइल);
}

static inline off_t seek(int फ़ाइल, off_t position, int mode) {
    return (lseek)(फ़ाइल, position, mode);
}

static inline int SystemCalls_sync(int फ़ाइल) {
    return (fsync)(फ़ाइल);
}

static inline int फ़ाइल_मिटावा_जाय(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int फ़ाइल, const struct sockaddr *address, socklen_t आकार) {
    return (connect)(फ़ाइल, address, आकार);
}
