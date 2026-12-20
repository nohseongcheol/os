#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Megnyitás(const char *ÚTVONAL, int Mód, ...) {
    if ((Mód & O_CREAT)
#ifdef O_TMPFILE
        || (Mód & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumentumok;
        va_start(Argumentumok, Mód);
        mode_t Beállítások = va_arg(Argumentumok, mode_t);
        va_end(Argumentumok);
        return (open)(ÚTVONAL, Mód, Beállítások);
    }
    return (open)(ÚTVONAL, Mód);
}

static inline ssize_t Olvasás(int Fájl, void *adat, size_t Méret) {
    return (read)(Fájl, adat, Méret);
}

static inline ssize_t Írás(int Fájl, const void *adat, size_t Méret) {
    return (write)(Fájl, adat, Méret);
}

static inline int Bezárás(int Fájl) {
    return (close)(Fájl);
}

static inline off_t fájlpozícióBeállítása(int Fájl, off_t Pozíció, int Mód) {
    return (lseek)(Fájl, Pozíció, Mód);
}

static inline int fájlSzinkronizálása(int Fájl) {
    return (fsync)(Fájl);
}

static inline int Eltávolítás(const char *ÚTVONAL) {
    return (unlink)(ÚTVONAL);
}

static inline int Kapcsolódás(int Fájl, const struct sockaddr *hálózatiCím, socklen_t Méret) {
    return (connect)(Fájl, hálózatiCím, Méret);
}
