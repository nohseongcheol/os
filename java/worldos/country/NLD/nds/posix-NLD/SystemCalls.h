#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Opmaken(const char *PADD, int Modus, ...) {
    if ((Modus & O_CREAT)
#ifdef O_TMPFILE
        || (Modus & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumenten;
        va_start(Argumenten, Modus);
        mode_t Instellens = va_arg(Argumenten, mode_t);
        va_end(Argumenten);
        return (open)(PADD, Modus, Instellens);
    }
    return (open)(PADD, Modus);
}

static inline ssize_t Lesen(int Datei, void *data, size_t Gröte) {
    return (read)(Datei, data, Gröte);
}

static inline ssize_t Schrieven(int Datei, const void *data, size_t Gröte) {
    return (write)(Datei, data, Gröte);
}

static inline int Sluten(int Datei) {
    return (close)(Datei);
}

static inline off_t seek(int Datei, off_t Positschoon, int Modus) {
    return (lseek)(Datei, Positschoon, Modus);
}

static inline int SystemCalls_sync(int Datei) {
    return (fsync)(Datei);
}

static inline int Entfernen(const char *PADD) {
    return (unlink)(PADD);
}

static inline int Verbinnen(int Datei, const struct sockaddr *address, socklen_t Gröte) {
    return (connect)(Datei, address, Gröte);
}
