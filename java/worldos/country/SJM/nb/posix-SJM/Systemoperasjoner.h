#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Åpne(const char *Sti, int Modus, ...) {
    if ((Modus & O_CREAT)
#ifdef O_TMPFILE
        || (Modus & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumenter;
        va_start(Argumenter, Modus);
        mode_t Innstillinger = va_arg(Argumenter, mode_t);
        va_end(Argumenter);
        return (open)(Sti, Modus, Innstillinger);
    }
    return (open)(Sti, Modus);
}

static inline ssize_t Les(int Fil, void *data, size_t Størrelse) {
    return (read)(Fil, data, Størrelse);
}

static inline ssize_t Skriv(int Fil, const void *data, size_t Størrelse) {
    return (write)(Fil, data, Størrelse);
}

static inline int Lukk(int Fil) {
    return (close)(Fil);
}

static inline off_t settFilposisjon(int Fil, off_t Posisjon, int Modus) {
    return (lseek)(Fil, Posisjon, Modus);
}

static inline int synkroniserFil(int Fil) {
    return (fsync)(Fil);
}

static inline int Fjern(const char *Sti) {
    return (unlink)(Sti);
}

static inline int Koble_til(int Fil, const struct sockaddr *address, socklen_t Størrelse) {
    return (connect)(Fil, address, Størrelse);
}
