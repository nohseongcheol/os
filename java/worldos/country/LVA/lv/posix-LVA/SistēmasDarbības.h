#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Atvērt(const char *CEĻŠ, int Režīms, ...) {
    if ((Režīms & O_CREAT)
#ifdef O_TMPFILE
        || (Režīms & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Parametri;
        va_start(Parametri, Režīms);
        mode_t Uzstādījumi = va_arg(Parametri, mode_t);
        va_end(Parametri);
        return (open)(CEĻŠ, Režīms, Uzstādījumi);
    }
    return (open)(CEĻŠ, Režīms);
}

static inline ssize_t Lasīt(int Fails, void *dati, size_t Izmērs) {
    return (read)(Fails, dati, Izmērs);
}

static inline ssize_t Rakstīt(int Fails, const void *dati, size_t Izmērs) {
    return (write)(Fails, dati, Izmērs);
}

static inline int Aizvērt(int Fails) {
    return (close)(Fails);
}

static inline off_t iestatītPozīcijuDatnē(int Fails, off_t Novietojums, int Režīms) {
    return (lseek)(Fails, Novietojums, Režīms);
}

static inline int sinhronizētDatni(int Fails) {
    return (fsync)(Fails);
}

static inline int Aizvākt(const char *CEĻŠ) {
    return (unlink)(CEĻŠ);
}

static inline int Savienoties(int Fails, const struct sockaddr *tīklaAdrese, socklen_t Izmērs) {
    return (connect)(Fails, tīklaAdrese, Izmērs);
}
