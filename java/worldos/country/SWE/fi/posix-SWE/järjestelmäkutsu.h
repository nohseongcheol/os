#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Avaa(const char *polku_2, int Tila, ...) {
    if ((Tila & O_CREAT)
#ifdef O_TMPFILE
        || (Tila & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumentit;
        va_start(argumentit, Tila);
        mode_t Asetukset = va_arg(argumentit, mode_t);
        va_end(argumentit);
        return (open)(polku_2, Tila, Asetukset);
    }
    return (open)(polku_2, Tila);
}

static inline ssize_t Luku(int tiedoston_nimi, void *tavuaineisto, size_t Koko) {
    return (read)(tiedoston_nimi, tavuaineisto, Koko);
}

static inline ssize_t Kirjoitus(int tiedoston_nimi, const void *tavuaineisto, size_t Koko) {
    return (write)(tiedoston_nimi, tavuaineisto, Koko);
}

static inline int Sulje(int tiedoston_nimi) {
    return (close)(tiedoston_nimi);
}

static inline off_t asetaTiedostosijainti(int tiedoston_nimi, off_t paikka, int Tila) {
    return (lseek)(tiedoston_nimi, paikka, Tila);
}

static inline int synkronoiTiedosto(int tiedoston_nimi) {
    return (fsync)(tiedoston_nimi);
}

static inline int Poista(const char *polku_2) {
    return (unlink)(polku_2);
}

static inline int Yhdistä(int tiedoston_nimi, const struct sockaddr *verkkoOsoite, socklen_t Koko) {
    return (connect)(tiedoston_nimi, verkkoOsoite, Koko);
}
