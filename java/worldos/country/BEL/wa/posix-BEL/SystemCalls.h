#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Drovi(const char *Tchimin, int Môde, ...) {
    if ((Môde & O_CREAT)
#ifdef O_TMPFILE
        || (Môde & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Årgumints;
        va_start(Årgumints, Môde);
        mode_t Apontiaedjes = va_arg(Årgumints, mode_t);
        va_end(Årgumints);
        return (open)(Tchimin, Môde, Apontiaedjes);
    }
    return (open)(Tchimin, Môde);
}

static inline ssize_t Lére(int Fitchî, void *data, size_t Grandeu) {
    return (read)(Fitchî, data, Grandeu);
}

static inline ssize_t Sicrire(int Fitchî, const void *data, size_t Grandeu) {
    return (write)(Fitchî, data, Grandeu);
}

static inline int Clôre(int Fitchî) {
    return (close)(Fitchî);
}

static inline off_t seek(int Fitchî, off_t position, int Môde) {
    return (lseek)(Fitchî, position, Môde);
}

static inline int SystemCalls_sync(int Fitchî) {
    return (fsync)(Fitchî);
}

static inline int Oister(const char *Tchimin) {
    return (unlink)(Tchimin);
}

static inline int Raloyî(int Fitchî, const struct sockaddr *address, socklen_t Grandeu) {
    return (connect)(Fitchî, address, Grandeu);
}
