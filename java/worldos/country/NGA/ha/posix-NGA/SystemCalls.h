#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Buɗe(const char *Hanyar_shiga, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Saituttuka = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Hanyar_shiga, mode, Saituttuka);
    }
    return (open)(Hanyar_shiga, mode);
}

static inline ssize_t Yi_Karatu(int Fayil, void *Tarin_bayani, size_t Girma) {
    return (read)(Fayil, Tarin_bayani, Girma);
}

static inline ssize_t Yi_Rubutu(int Fayil, const void *Tarin_bayani, size_t Girma) {
    return (write)(Fayil, Tarin_bayani, Girma);
}

static inline int Rufe(int Fayil) {
    return (close)(Fayil);
}

static inline off_t seek(int Fayil, off_t position, int mode) {
    return (lseek)(Fayil, position, mode);
}

static inline int SystemCalls_sync(int Fayil) {
    return (fsync)(Fayil);
}

static inline int Cire(const char *Hanyar_shiga) {
    return (unlink)(Hanyar_shiga);
}

static inline int Haɗi(int Fayil, const struct sockaddr *address, socklen_t Girma) {
    return (connect)(Fayil, address, Girma);
}
