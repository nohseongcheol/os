#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Openen(const char *pad, int Modus, ...) {
    if ((Modus & O_CREAT)
#ifdef O_TMPFILE
        || (Modus & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumenten;
        va_start(argumenten, Modus);
        mode_t Instellingen = va_arg(argumenten, mode_t);
        va_end(argumenten);
        return (open)(pad, Modus, Instellingen);
    }
    return (open)(pad, Modus);
}

static inline ssize_t Lezen(int bestand, void *gegevens, size_t Grootte) {
    return (read)(bestand, gegevens, Grootte);
}

static inline ssize_t Schrijven(int bestand, const void *gegevens, size_t Grootte) {
    return (write)(bestand, gegevens, Grootte);
}

static inline int Sluiten(int bestand) {
    return (close)(bestand);
}

static inline off_t bestandspositieInstellen(int bestand, off_t positie, int Modus) {
    return (lseek)(bestand, positie, Modus);
}

static inline int bestandSynchroniseren(int bestand) {
    return (fsync)(bestand);
}

static inline int Verwijderen(const char *pad) {
    return (unlink)(pad);
}

static inline int Verbinden(int bestand, const struct sockaddr *netwerkadres, socklen_t Grootte) {
    return (connect)(bestand, netwerkadres, Grootte);
}
