#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Atverti(const char *KELIAS, int Veiksena, ...) {
    if ((Veiksena & O_CREAT)
#ifdef O_TMPFILE
        || (Veiksena & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumentai;
        va_start(Argumentai, Veiksena);
        mode_t Nustatymai = va_arg(Argumentai, mode_t);
        va_end(Argumentai);
        return (open)(KELIAS, Veiksena, Nustatymai);
    }
    return (open)(KELIAS, Veiksena);
}

static inline ssize_t Skaitymas(int Failas, void *duomenys, size_t Dydis) {
    return (read)(Failas, duomenys, Dydis);
}

static inline ssize_t Rašymas(int Failas, const void *duomenys, size_t Dydis) {
    return (write)(Failas, duomenys, Dydis);
}

static inline int Užverti(int Failas) {
    return (close)(Failas);
}

static inline off_t nustatytiFailoPoziciją(int Failas, off_t Pozicija, int Veiksena) {
    return (lseek)(Failas, Pozicija, Veiksena);
}

static inline int sinchronizuotiFailą(int Failas) {
    return (fsync)(Failas);
}

static inline int Šalinti(const char *KELIAS) {
    return (unlink)(KELIAS);
}

static inline int Prisijungti(int Failas, const struct sockaddr *tinkloAdresas, socklen_t Dydis) {
    return (connect)(Failas, tinkloAdresas, Dydis);
}
