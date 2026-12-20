#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Systemoperatiounen_open(const char *Wee, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Astellungen = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Wee, mode, Astellungen);
    }
    return (open)(Wee, mode);
}

static inline ssize_t BytesLiesen(int Fichier, void *Daten, size_t Gréisst) {
    return (read)(Fichier, Daten, Gréisst);
}

static inline ssize_t BytesSchreiwen(int Fichier, const void *Daten, size_t Gréisst) {
    return (write)(Fichier, Daten, Gréisst);
}

static inline int Systemoperatiounen_close(int Fichier) {
    return (close)(Fichier);
}

static inline off_t DateipositiounSetzen(int Fichier, off_t position, int mode) {
    return (lseek)(Fichier, position, mode);
}

static inline int DateiSynchroniséieren(int Fichier) {
    return (fsync)(Fichier);
}

static inline int Ewechmaachen(const char *Wee) {
    return (unlink)(Wee);
}

static inline int Systemoperatiounen_connect(int Fichier, const struct sockaddr *address, socklen_t Gréisst) {
    return (connect)(Fichier, address, Gréisst);
}
