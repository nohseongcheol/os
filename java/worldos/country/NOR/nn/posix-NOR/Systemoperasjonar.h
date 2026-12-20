#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Opna(const char *STIGE, int Modus, ...) {
    if ((Modus & O_CREAT)
#ifdef O_TMPFILE
        || (Modus & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argument;
        va_start(Argument, Modus);
        mode_t Innstillingar = va_arg(Argument, mode_t);
        va_end(Argument);
        return (open)(STIGE, Modus, Innstillingar);
    }
    return (open)(STIGE, Modus);
}

static inline ssize_t Les(int Fil, void *data, size_t Storleik) {
    return (read)(Fil, data, Storleik);
}

static inline ssize_t Skriv(int Fil, const void *data, size_t Storleik) {
    return (write)(Fil, data, Storleik);
}

static inline int Lukk(int Fil) {
    return (close)(Fil);
}

static inline off_t setFilposisjon(int Fil, off_t Posisjon, int Modus) {
    return (lseek)(Fil, Posisjon, Modus);
}

static inline int synkroniserFil(int Fil) {
    return (fsync)(Fil);
}

static inline int Fjern(const char *STIGE) {
    return (unlink)(STIGE);
}

static inline int Kopla_til(int Fil, const struct sockaddr *address, socklen_t Storleik) {
    return (connect)(Fil, address, Storleik);
}
