#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Fosgail(const char *Slighe, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t roghainnean = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Slighe, mode, roghainnean);
    }
    return (open)(Slighe, mode);
}

static inline ssize_t SystemCalls_read(int faidhle, void *dàta, size_t Meud) {
    return (read)(faidhle, dàta, Meud);
}

static inline ssize_t sgrìobh(int faidhle, const void *dàta, size_t Meud) {
    return (write)(faidhle, dàta, Meud);
}

static inline int SystemCalls_close(int faidhle) {
    return (close)(faidhle);
}

static inline off_t seek(int faidhle, off_t position, int mode) {
    return (lseek)(faidhle, position, mode);
}

static inline int SystemCalls_sync(int faidhle) {
    return (fsync)(faidhle);
}

static inline int Thoir_air_falbh(const char *Slighe) {
    return (unlink)(Slighe);
}

static inline int SystemCalls_connect(int faidhle, const struct sockaddr *address, socklen_t Meud) {
    return (connect)(faidhle, address, Meud);
}
