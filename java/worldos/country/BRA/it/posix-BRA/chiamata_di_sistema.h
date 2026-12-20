#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Apri(const char *percorso, int Modo, ...) {
    if ((Modo & O_CREAT)
#ifdef O_TMPFILE
        || (Modo & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argomenti;
        va_start(argomenti, Modo);
        mode_t Impostazioni = va_arg(argomenti, mode_t);
        va_end(argomenti);
        return (open)(percorso, Modo, Impostazioni);
    }
    return (open)(percorso, Modo);
}

static inline ssize_t Lettura(int file, void *dati, size_t Dimensione) {
    return (read)(file, dati, Dimensione);
}

static inline ssize_t Scrittura(int file, const void *dati, size_t Dimensione) {
    return (write)(file, dati, Dimensione);
}

static inline int Chiudi(int file) {
    return (close)(file);
}

static inline off_t impostaPosizione(int file, off_t posizione, int Modo) {
    return (lseek)(file, posizione, Modo);
}

static inline int sincronizzaFile(int file) {
    return (fsync)(file);
}

static inline int Rimuovi(const char *percorso) {
    return (unlink)(percorso);
}

static inline int Connetti(int file, const struct sockaddr *indirizzoDiRete, socklen_t Dimensione) {
    return (connect)(file, indirizzoDiRete, Dimensione);
}
