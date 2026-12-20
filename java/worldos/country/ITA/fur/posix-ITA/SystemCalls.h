#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Vierç(const char *Percors, int Mût, ...) {
    if ((Mût & O_CREAT)
#ifdef O_TMPFILE
        || (Mût & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Mût);
        mode_t Impostazions = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Percors, Mût, Impostazions);
    }
    return (open)(Percors, Mût);
}

static inline ssize_t Lei(int Figure, void *data, size_t Dimension) {
    return (read)(Figure, data, Dimension);
}

static inline ssize_t Scrivi(int Figure, const void *data, size_t Dimension) {
    return (write)(Figure, data, Dimension);
}

static inline int Siere(int Figure) {
    return (close)(Figure);
}

static inline off_t seek(int Figure, off_t Posizion, int Mût) {
    return (lseek)(Figure, Posizion, Mût);
}

static inline int SystemCalls_sync(int Figure) {
    return (fsync)(Figure);
}

static inline int Gjave(const char *Percors) {
    return (unlink)(Percors);
}

static inline int Conetiti(int Figure, const struct sockaddr *address, socklen_t Dimension) {
    return (connect)(Figure, address, Dimension);
}
