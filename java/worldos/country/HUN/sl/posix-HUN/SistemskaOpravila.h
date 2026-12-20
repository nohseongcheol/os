#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Odpri(const char *POT, int Način, ...) {
    if ((Način & O_CREAT)
#ifdef O_TMPFILE
        || (Način & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumenti;
        va_start(Argumenti, Način);
        mode_t Nastavitve = va_arg(Argumenti, mode_t);
        va_end(Argumenti);
        return (open)(POT, Način, Nastavitve);
    }
    return (open)(POT, Način);
}

static inline ssize_t Branje(int Datoteka, void *podatki, size_t Velikost) {
    return (read)(Datoteka, podatki, Velikost);
}

static inline ssize_t Pisanje(int Datoteka, const void *podatki, size_t Velikost) {
    return (write)(Datoteka, podatki, Velikost);
}

static inline int Zapri(int Datoteka) {
    return (close)(Datoteka);
}

static inline off_t nastaviPoložajDatoteke(int Datoteka, off_t Položaj, int Način) {
    return (lseek)(Datoteka, Položaj, Način);
}

static inline int uskladiDatoteko(int Datoteka) {
    return (fsync)(Datoteka);
}

static inline int Odstrani(const char *POT) {
    return (unlink)(POT);
}

static inline int Poveži(int Datoteka, const struct sockaddr *omrežniNaslov, socklen_t Velikost) {
    return (connect)(Datoteka, omrežniNaslov, Velikost);
}
