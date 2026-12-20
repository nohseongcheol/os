#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Aç(const char *Ýol, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Düzümler = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Ýol, mode, Düzümler);
    }
    return (open)(Ýol, mode);
}

static inline ssize_t Oka(int Faýl, void *maglumat, size_t Ululyk) {
    return (read)(Faýl, maglumat, Ululyk);
}

static inline ssize_t Ýaz(int Faýl, const void *maglumat, size_t Ululyk) {
    return (write)(Faýl, maglumat, Ululyk);
}

static inline int Ýap(int Faýl) {
    return (close)(Faýl);
}

static inline off_t seek(int Faýl, off_t position, int mode) {
    return (lseek)(Faýl, position, mode);
}

static inline int SystemCalls_sync(int Faýl) {
    return (fsync)(Faýl);
}

static inline int Çykar(const char *Ýol) {
    return (unlink)(Ýol);
}

static inline int SystemCalls_connect(int Faýl, const struct sockaddr *address, socklen_t Ululyk) {
    return (connect)(Faýl, address, Ululyk);
}
