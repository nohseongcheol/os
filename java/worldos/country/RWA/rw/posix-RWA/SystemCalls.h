#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Gufungura(const char *Inzira, int Ubwoko, ...) {
    if ((Ubwoko & O_CREAT)
#ifdef O_TMPFILE
        || (Ubwoko & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Ubwoko);
        mode_t Amagenamiterere = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Inzira, Ubwoko, Amagenamiterere);
    }
    return (open)(Inzira, Ubwoko);
}

static inline ssize_t SystemCalls_read(int Idosiye, void *amakurushingiro, size_t Ingano) {
    return (read)(Idosiye, amakurushingiro, Ingano);
}

static inline ssize_t kwandika(int Idosiye, const void *amakurushingiro, size_t Ingano) {
    return (write)(Idosiye, amakurushingiro, Ingano);
}

static inline int Gufunga(int Idosiye) {
    return (close)(Idosiye);
}

static inline off_t seek(int Idosiye, off_t position, int Ubwoko) {
    return (lseek)(Idosiye, position, Ubwoko);
}

static inline int SystemCalls_sync(int Idosiye) {
    return (fsync)(Idosiye);
}

static inline int Gukuraho(const char *Inzira) {
    return (unlink)(Inzira);
}

static inline int SystemCalls_connect(int Idosiye, const struct sockaddr *address, socklen_t Ingano) {
    return (connect)(Idosiye, address, Ingano);
}
