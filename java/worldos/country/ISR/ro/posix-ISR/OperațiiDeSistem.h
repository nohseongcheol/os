#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Deschide(const char *Cale, int Mod, ...) {
    if ((Mod & O_CREAT)
#ifdef O_TMPFILE
        || (Mod & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumente;
        va_start(Argumente, Mod);
        mode_t Setări = va_arg(Argumente, mode_t);
        va_end(Argumente);
        return (open)(Cale, Mod, Setări);
    }
    return (open)(Cale, Mod);
}

static inline ssize_t Citire(int Fișier, void *date, size_t Mărime) {
    return (read)(Fișier, date, Mărime);
}

static inline ssize_t Scriere(int Fișier, const void *date, size_t Mărime) {
    return (write)(Fișier, date, Mărime);
}

static inline int Închide(int Fișier) {
    return (close)(Fișier);
}

static inline off_t stabileștePozițiaFișierului(int Fișier, off_t Poziție, int Mod) {
    return (lseek)(Fișier, Poziție, Mod);
}

static inline int sincronizeazăFișierul(int Fișier) {
    return (fsync)(Fișier);
}

static inline int Elimină(const char *Cale) {
    return (unlink)(Cale);
}

static inline int Conectează(int Fișier, const struct sockaddr *adresăDeRețea, socklen_t Mărime) {
    return (connect)(Fișier, adresăDeRețea, Mărime);
}
