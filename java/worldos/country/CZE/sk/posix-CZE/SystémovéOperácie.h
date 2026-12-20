#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Otvoriť(const char *Cesta, int Mód, ...) {
    if ((Mód & O_CREAT)
#ifdef O_TMPFILE
        || (Mód & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumenty;
        va_start(Argumenty, Mód);
        mode_t Nastavenia = va_arg(Argumenty, mode_t);
        va_end(Argumenty);
        return (open)(Cesta, Mód, Nastavenia);
    }
    return (open)(Cesta, Mód);
}

static inline ssize_t Čítanie(int Súbor, void *údaje, size_t Veľkosť) {
    return (read)(Súbor, údaje, Veľkosť);
}

static inline ssize_t Zápis(int Súbor, const void *údaje, size_t Veľkosť) {
    return (write)(Súbor, údaje, Veľkosť);
}

static inline int Zatvoriť(int Súbor) {
    return (close)(Súbor);
}

static inline off_t nastavPozíciuSúboru(int Súbor, off_t Pozícia, int Mód) {
    return (lseek)(Súbor, Pozícia, Mód);
}

static inline int synchronizujSúbor(int Súbor) {
    return (fsync)(Súbor);
}

static inline int Odstrániť(const char *Cesta) {
    return (unlink)(Cesta);
}

static inline int Pripojiť(int Súbor, const struct sockaddr *sieťováAdresa, socklen_t Veľkosť) {
    return (connect)(Súbor, sieťováAdresa, Veľkosť);
}
