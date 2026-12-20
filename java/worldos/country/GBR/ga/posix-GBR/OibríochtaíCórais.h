#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Oscail(const char *CONAIR, int Mód, ...) {
    if ((Mód & O_CREAT)
#ifdef O_TMPFILE
        || (Mód & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argóintí;
        va_start(Argóintí, Mód);
        mode_t Socruithe = va_arg(Argóintí, mode_t);
        va_end(Argóintí);
        return (open)(CONAIR, Mód, Socruithe);
    }
    return (open)(CONAIR, Mód);
}

static inline ssize_t Léigh(int Comhad, void *sonraí, size_t Méid) {
    return (read)(Comhad, sonraí, Méid);
}

static inline ssize_t Scríobh(int Comhad, const void *sonraí, size_t Méid) {
    return (write)(Comhad, sonraí, Méid);
}

static inline int Dún(int Comhad) {
    return (close)(Comhad);
}

static inline off_t socraighSuíomhSaChomhad(int Comhad, off_t suíomhSaChomhad, int Mód) {
    return (lseek)(Comhad, suíomhSaChomhad, Mód);
}

static inline int sioncrónaighComhad(int Comhad) {
    return (fsync)(Comhad);
}

static inline int Bain(const char *CONAIR) {
    return (unlink)(CONAIR);
}

static inline int Nasc(int Comhad, const struct sockaddr *seoladhLíonra, socklen_t Méid) {
    return (connect)(Comhad, seoladhLíonra, Méid);
}
