#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Otvori(const char *Putanja, int Režim, ...) {
    if ((Režim & O_CREAT)
#ifdef O_TMPFILE
        || (Režim & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumenti;
        va_start(Argumenti, Režim);
        mode_t Postavke = va_arg(Argumenti, mode_t);
        va_end(Argumenti);
        return (open)(Putanja, Režim, Postavke);
    }
    return (open)(Putanja, Režim);
}

static inline ssize_t Čitaj(int Fajl, void *podaci, size_t Veličina) {
    return (read)(Fajl, podaci, Veličina);
}

static inline ssize_t Piši(int Fajl, const void *podaci, size_t Veličina) {
    return (write)(Fajl, podaci, Veličina);
}

static inline int Zatvori(int Fajl) {
    return (close)(Fajl);
}

static inline off_t postaviPoložajUDatoteci(int Fajl, off_t Pozicija, int Režim) {
    return (lseek)(Fajl, Pozicija, Režim);
}

static inline int sinhronizirajDatoteku(int Fajl) {
    return (fsync)(Fajl);
}

static inline int Ukloni(const char *Putanja) {
    return (unlink)(Putanja);
}

static inline int Spoji_se(int Fajl, const struct sockaddr *mrežnaAdresa, socklen_t Veličina) {
    return (connect)(Fajl, mrežnaAdresa, Veličina);
}
