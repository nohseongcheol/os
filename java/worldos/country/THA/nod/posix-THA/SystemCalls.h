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
        mode_t ᨠᩣ᩠ᩁᨲᩢ᩠᩶ᨦᨣ᩵ᩤ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ᨠᩣ᩠ᩁᨲᩢ᩠᩶ᨦᨣ᩵ᩤ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ᨼᩱᩃ᩼, void *data, size_t size) {
    return (read)(ᨼᩱᩃ᩼, data, size);
}

static inline ssize_t SystemCalls_write(int ᨼᩱᩃ᩼, const void *data, size_t size) {
    return (write)(ᨼᩱᩃ᩼, data, size);
}

static inline int SystemCalls_close(int ᨼᩱᩃ᩼) {
    return (close)(ᨼᩱᩃ᩼);
}

static inline off_t seek(int ᨼᩱᩃ᩼, off_t position, int mode) {
    return (lseek)(ᨼᩱᩃ᩼, position, mode);
}

static inline int SystemCalls_sync(int ᨼᩱᩃ᩼) {
    return (fsync)(ᨼᩱᩃ᩼);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ᨼᩱᩃ᩼, const struct sockaddr *address, socklen_t size) {
    return (connect)(ᨼᩱᩃ᩼, address, size);
}
