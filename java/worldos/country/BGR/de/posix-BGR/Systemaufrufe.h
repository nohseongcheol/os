#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int öffnen(const char *Pfad, int Modus, ...) {
    if ((Modus & O_CREAT)
#ifdef O_TMPFILE
        || (Modus & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumente;
        va_start(Argumente, Modus);
        mode_t Einstellungen = va_arg(Argumente, mode_t);
        va_end(Argumente);
        return (open)(Pfad, Modus, Einstellungen);
    }
    return (open)(Pfad, Modus);
}

static inline ssize_t lesen(int Datei, void *Daten, size_t Größe) {
    return (read)(Datei, Daten, Größe);
}

static inline ssize_t schreiben(int Datei, const void *Daten, size_t Größe) {
    return (write)(Datei, Daten, Größe);
}

static inline int schließen(int Datei) {
    return (close)(Datei);
}

static inline off_t positionieren(int Datei, off_t Position, int Modus) {
    return (lseek)(Datei, Position, Modus);
}

static inline int abgleichen(int Datei) {
    return (fsync)(Datei);
}

static inline int entfernen(const char *Pfad) {
    return (unlink)(Pfad);
}

static inline int verbinden(int Datei, const struct sockaddr *Adresse, socklen_t Größe) {
    return (connect)(Datei, Adresse, Größe);
}
