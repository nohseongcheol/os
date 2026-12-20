#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Åbn(const char *Sti, int Tilstand, ...) {
    if ((Tilstand & O_CREAT)
#ifdef O_TMPFILE
        || (Tilstand & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumenter;
        va_start(Argumenter, Tilstand);
        mode_t Indstillinger = va_arg(Argumenter, mode_t);
        va_end(Argumenter);
        return (open)(Sti, Tilstand, Indstillinger);
    }
    return (open)(Sti, Tilstand);
}

static inline ssize_t Læse(int Fil, void *bytedata, size_t Størrelse) {
    return (read)(Fil, bytedata, Størrelse);
}

static inline ssize_t Skrive(int Fil, const void *bytedata, size_t Størrelse) {
    return (write)(Fil, bytedata, Størrelse);
}

static inline int Luk(int Fil) {
    return (close)(Fil);
}

static inline off_t sætFilposition(int Fil, off_t Placering, int Tilstand) {
    return (lseek)(Fil, Placering, Tilstand);
}

static inline int synkroniserFil(int Fil) {
    return (fsync)(Fil);
}

static inline int Fjern(const char *Sti) {
    return (unlink)(Sti);
}

static inline int Tilslut(int Fil, const struct sockaddr *netværksadresse, socklen_t Størrelse) {
    return (connect)(Fil, netværksadresse, Størrelse);
}
