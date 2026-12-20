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
        mode_t ಸಂಯೋಜನೆಲು = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ಸಂಯೋಜನೆಲು);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ಫೈಲ್, void *data, size_t ಗಾತ್ರೊ) {
    return (read)(ಫೈಲ್, data, ಗಾತ್ರೊ);
}

static inline ssize_t SystemCalls_write(int ಫೈಲ್, const void *data, size_t ಗಾತ್ರೊ) {
    return (write)(ಫೈಲ್, data, ಗಾತ್ರೊ);
}

static inline int SystemCalls_close(int ಫೈಲ್) {
    return (close)(ಫೈಲ್);
}

static inline off_t seek(int ಫೈಲ್, off_t position, int mode) {
    return (lseek)(ಫೈಲ್, position, mode);
}

static inline int SystemCalls_sync(int ಫೈಲ್) {
    return (fsync)(ಫೈಲ್);
}

static inline int ಕಡತನ್_ಮಾಜಾಲೆ(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ಫೈಲ್, const struct sockaddr *address, socklen_t ಗಾತ್ರೊ) {
    return (connect)(ಫೈಲ್, address, ಗಾತ್ರೊ);
}
