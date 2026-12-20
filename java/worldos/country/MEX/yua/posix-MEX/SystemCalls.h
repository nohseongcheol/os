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
        mode_t U_kúuchíil_útskinaj_ba_alo_ob = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, U_kúuchíil_útskinaj_ba_alo_ob);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Aarchiboj, void *data, size_t size) {
    return (read)(Aarchiboj, data, size);
}

static inline ssize_t SystemCalls_write(int Aarchiboj, const void *data, size_t size) {
    return (write)(Aarchiboj, data, size);
}

static inline int SystemCalls_close(int Aarchiboj) {
    return (close)(Aarchiboj);
}

static inline off_t seek(int Aarchiboj, off_t position, int mode) {
    return (lseek)(Aarchiboj, position, mode);
}

static inline int SystemCalls_sync(int Aarchiboj) {
    return (fsync)(Aarchiboj);
}

static inline int SystemCalls_remove(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Aarchiboj, const struct sockaddr *address, socklen_t size) {
    return (connect)(Aarchiboj, address, size);
}
