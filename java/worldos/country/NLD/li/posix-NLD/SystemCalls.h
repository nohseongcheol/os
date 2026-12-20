#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Äöpene(const char *Paad, int Modus, ...) {
    if ((Modus & O_CREAT)
#ifdef O_TMPFILE
        || (Modus & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Modus);
        mode_t Insjtèllinge = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Paad, Modus, Insjtèllinge);
    }
    return (open)(Paad, Modus);
}

static inline ssize_t Laeze(int Besjtandj, void *data, size_t Gruutde) {
    return (read)(Besjtandj, data, Gruutde);
}

static inline ssize_t Sjrieve(int Besjtandj, const void *data, size_t Gruutde) {
    return (write)(Besjtandj, data, Gruutde);
}

static inline int Sjloete(int Besjtandj) {
    return (close)(Besjtandj);
}

static inline off_t seek(int Besjtandj, off_t position, int Modus) {
    return (lseek)(Besjtandj, position, Modus);
}

static inline int SystemCalls_sync(int Besjtandj) {
    return (fsync)(Besjtandj);
}

static inline int Ewegdoon(const char *Paad) {
    return (unlink)(Paad);
}

static inline int Verbènje(int Besjtandj, const struct sockaddr *address, socklen_t Gruutde) {
    return (connect)(Besjtandj, address, Gruutde);
}
