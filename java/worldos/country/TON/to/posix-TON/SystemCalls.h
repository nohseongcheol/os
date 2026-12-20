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

static inline ssize_t SystemCalls_read(int Faitā, void *data, size_t Hono_lahi_ʻū_valu) {
    return (read)(Faitā, data, Hono_lahi_ʻū_valu);
}

static inline ssize_t SystemCalls_write(int Faitā, const void *data, size_t Hono_lahi_ʻū_valu) {
    return (write)(Faitā, data, Hono_lahi_ʻū_valu);
}

static inline int SystemCalls_close(int Faitā) {
    return (close)(Faitā);
}

static inline off_t seek(int Faitā, off_t position, int mode) {
    return (lseek)(Faitā, position, mode);
}

static inline int SystemCalls_sync(int Faitā) {
    return (fsync)(Faitā);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Faitā, const struct sockaddr *address, socklen_t Hono_lahi_ʻū_valu) {
    return (connect)(Faitā, address, Hono_lahi_ʻū_valu);
}
