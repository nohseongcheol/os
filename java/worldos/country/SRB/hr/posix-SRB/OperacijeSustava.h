#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Otvori(const char *PUTANJA, int Način_rada, ...) {
    if ((Način_rada & O_CREAT)
#ifdef O_TMPFILE
        || (Način_rada & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumenti;
        va_start(Argumenti, Način_rada);
        mode_t Postavke = va_arg(Argumenti, mode_t);
        va_end(Argumenti);
        return (open)(PUTANJA, Način_rada, Postavke);
    }
    return (open)(PUTANJA, Način_rada);
}

static inline ssize_t Čitaj(int Datoteka, void *podaci, size_t Veličina) {
    return (read)(Datoteka, podaci, Veličina);
}

static inline ssize_t Zapisuj(int Datoteka, const void *podaci, size_t Veličina) {
    return (write)(Datoteka, podaci, Veličina);
}

static inline int Zatvori(int Datoteka) {
    return (close)(Datoteka);
}

static inline off_t postaviPoložajDatoteke(int Datoteka, off_t Položaj, int Način_rada) {
    return (lseek)(Datoteka, Položaj, Način_rada);
}

static inline int sinkronizirajDatoteku(int Datoteka) {
    return (fsync)(Datoteka);
}

static inline int Ukloni(const char *PUTANJA) {
    return (unlink)(PUTANJA);
}

static inline int Spoji_se(int Datoteka, const struct sockaddr *mrežnaAdresa, socklen_t Veličina) {
    return (connect)(Datoteka, mrežnaAdresa, Veličina);
}
