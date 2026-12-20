#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Dobrir(const char *CAMIN, int Mòde, ...) {
    if ((Mòde & O_CREAT)
#ifdef O_TMPFILE
        || (Mòde & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Mòde);
        mode_t Paramètres = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(CAMIN, Mòde, Paramètres);
    }
    return (open)(CAMIN, Mòde);
}

static inline ssize_t Lectura(int Fichièr, void *data, size_t Talha) {
    return (read)(Fichièr, data, Talha);
}

static inline ssize_t Escritura(int Fichièr, const void *data, size_t Talha) {
    return (write)(Fichièr, data, Talha);
}

static inline int Tampar(int Fichièr) {
    return (close)(Fichièr);
}

static inline off_t seek(int Fichièr, off_t Posicion, int Mòde) {
    return (lseek)(Fichièr, Posicion, Mòde);
}

static inline int SystemCalls_sync(int Fichièr) {
    return (fsync)(Fichièr);
}

static inline int Suprimir(const char *CAMIN) {
    return (unlink)(CAMIN);
}

static inline int Se_connectar(int Fichièr, const struct sockaddr *address, socklen_t Talha) {
    return (connect)(Fichièr, address, Talha);
}
