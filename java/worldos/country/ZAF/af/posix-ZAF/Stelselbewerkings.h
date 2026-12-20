#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int maakLêerOop(const char *Pad, int Modus, ...) {
    if ((Modus & O_CREAT)
#ifdef O_TMPFILE
        || (Modus & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list opdragargumente;
        va_start(opdragargumente, Modus);
        mode_t Instellings = va_arg(opdragargumente, mode_t);
        va_end(opdragargumente);
        return (open)(Pad, Modus, Instellings);
    }
    return (open)(Pad, Modus);
}

static inline ssize_t Lees(int Lêer, void *greepdata, size_t Grootte) {
    return (read)(Lêer, greepdata, Grootte);
}

static inline ssize_t Skryf(int Lêer, const void *greepdata, size_t Grootte) {
    return (write)(Lêer, greepdata, Grootte);
}

static inline int Sluit(int Lêer) {
    return (close)(Lêer);
}

static inline off_t stelLêerposisie(int Lêer, off_t Posisie, int Modus) {
    return (lseek)(Lêer, Posisie, Modus);
}

static inline int sinchroniseerLêer(int Lêer) {
    return (fsync)(Lêer);
}

static inline int Verwyder(const char *Pad) {
    return (unlink)(Pad);
}

static inline int Koppel(int Lêer, const struct sockaddr *netwerkadres, socklen_t Grootte) {
    return (connect)(Lêer, netwerkadres, Grootte);
}
