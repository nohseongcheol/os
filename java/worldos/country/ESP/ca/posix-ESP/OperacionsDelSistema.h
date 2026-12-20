#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Obre(const char *Camí, int modeObertura, ...) {
    if ((modeObertura & O_CREAT)
#ifdef O_TMPFILE
        || (modeObertura & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumentsDeLaComanda;
        va_start(argumentsDeLaComanda, modeObertura);
        mode_t Ajusts = va_arg(argumentsDeLaComanda, mode_t);
        va_end(argumentsDeLaComanda);
        return (open)(Camí, modeObertura, Ajusts);
    }
    return (open)(Camí, modeObertura);
}

static inline ssize_t Lectura(int Fitxer, void *dades, size_t Mida) {
    return (read)(Fitxer, dades, Mida);
}

static inline ssize_t Escriptura(int Fitxer, const void *dades, size_t Mida) {
    return (write)(Fitxer, dades, Mida);
}

static inline int Tanca(int Fitxer) {
    return (close)(Fitxer);
}

static inline off_t establirPosicióDelFitxer(int Fitxer, off_t Posició, int modeObertura) {
    return (lseek)(Fitxer, Posició, modeObertura);
}

static inline int sincronitzarFitxer(int Fitxer) {
    return (fsync)(Fitxer);
}

static inline int Suprimeix(const char *Camí) {
    return (unlink)(Camí);
}

static inline int Connecta(int Fitxer, const struct sockaddr *Adreça, socklen_t Mida) {
    return (connect)(Fitxer, Adreça, Mida);
}
