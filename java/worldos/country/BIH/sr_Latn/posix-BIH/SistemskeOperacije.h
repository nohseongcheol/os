#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Otvori(const char *putanja, int režimPristupa, ...) {
    if ((režimPristupa & O_CREAT)
#ifdef O_TMPFILE
        || (režimPristupa & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumentiPrograma;
        va_start(argumentiPrograma, režimPristupa);
        mode_t postavkePrograma = va_arg(argumentiPrograma, mode_t);
        va_end(argumentiPrograma);
        return (open)(putanja, režimPristupa, postavkePrograma);
    }
    return (open)(putanja, režimPristupa);
}

static inline ssize_t pročitajBajtove(int Datoteka, void *podaci, size_t Veličina) {
    return (read)(Datoteka, podaci, Veličina);
}

static inline ssize_t upišiBajtove(int Datoteka, const void *podaci, size_t Veličina) {
    return (write)(Datoteka, podaci, Veličina);
}

static inline int zatvoriDatoteku(int Datoteka) {
    return (close)(Datoteka);
}

static inline off_t postaviPoložajUDatoteci(int Datoteka, off_t položajUDatoteci, int režimPristupa) {
    return (lseek)(Datoteka, položajUDatoteci, režimPristupa);
}

static inline int sinhronizujDatoteku(int Datoteka) {
    return (fsync)(Datoteka);
}

static inline int obrišiDatoteku(const char *putanja) {
    return (unlink)(putanja);
}

static inline int uspostaviVezu(int Datoteka, const struct sockaddr *mrežnaAdresa, socklen_t Veličina) {
    return (connect)(Datoteka, mrežnaAdresa, Veličina);
}
