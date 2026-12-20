#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Ireki(const char *Bide_izena, int Modua, ...) {
    if ((Modua & O_CREAT)
#ifdef O_TMPFILE
        || (Modua & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumentuak;
        va_start(Argumentuak, Modua);
        mode_t Ezarpenak = va_arg(Argumentuak, mode_t);
        va_end(Argumentuak);
        return (open)(Bide_izena, Modua, Ezarpenak);
    }
    return (open)(Bide_izena, Modua);
}

static inline ssize_t Irakurri(int Fitxategia, void *datuak, size_t Tamaina) {
    return (read)(Fitxategia, datuak, Tamaina);
}

static inline ssize_t Idatzi(int Fitxategia, const void *datuak, size_t Tamaina) {
    return (write)(Fitxategia, datuak, Tamaina);
}

static inline int Itxi(int Fitxategia) {
    return (close)(Fitxategia);
}

static inline off_t fitxategiarenKokapenaEzarri(int Fitxategia, off_t Posizioa, int Modua) {
    return (lseek)(Fitxategia, Posizioa, Modua);
}

static inline int fitxategiaSinkronizatu(int Fitxategia) {
    return (fsync)(Fitxategia);
}

static inline int Kendu(const char *Bide_izena) {
    return (unlink)(Bide_izena);
}

static inline int Konektatu(int Fitxategia, const struct sockaddr *sareHelbidea, socklen_t Tamaina) {
    return (connect)(Fitxategia, sareHelbidea, Tamaina);
}
