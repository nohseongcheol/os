#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ouvrir(const char *chemin, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t réglages = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(chemin, mode, réglages);
    }
    return (open)(chemin, mode);
}

static inline ssize_t lireOctets(int fichier, void *données, size_t taille) {
    return (read)(fichier, données, taille);
}

static inline ssize_t écrireOctets(int fichier, const void *données, size_t taille) {
    return (write)(fichier, données, taille);
}

static inline int fermer(int fichier) {
    return (close)(fichier);
}

static inline off_t positionner(int fichier, off_t position, int mode) {
    return (lseek)(fichier, position, mode);
}

static inline int synchroniser(int fichier) {
    return (fsync)(fichier);
}

static inline int supprimer(const char *chemin) {
    return (unlink)(chemin);
}

static inline int connecter(int fichier, const struct sockaddr *adresse, socklen_t taille) {
    return (connect)(fichier, adresse, taille);
}
