#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Hap(const char *POZICIONI, int Modaliteti, ...) {
    if ((Modaliteti & O_CREAT)
#ifdef O_TMPFILE
        || (Modaliteti & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumente;
        va_start(Argumente, Modaliteti);
        mode_t Rregullime = va_arg(Argumente, mode_t);
        va_end(Argumente);
        return (open)(POZICIONI, Modaliteti, Rregullime);
    }
    return (open)(POZICIONI, Modaliteti);
}

static inline ssize_t Leximi(int Kartelë, void *të_dhëna, size_t Madhësi) {
    return (read)(Kartelë, të_dhëna, Madhësi);
}

static inline ssize_t Shkrimi(int Kartelë, const void *të_dhëna, size_t Madhësi) {
    return (write)(Kartelë, të_dhëna, Madhësi);
}

static inline int Mbyll(int Kartelë) {
    return (close)(Kartelë);
}

static inline off_t caktoPozicioninNëSkedar(int Kartelë, off_t Pozicioni, int Modaliteti) {
    return (lseek)(Kartelë, Pozicioni, Modaliteti);
}

static inline int sinkronizoSkedarin(int Kartelë) {
    return (fsync)(Kartelë);
}

static inline int Hiq(const char *POZICIONI) {
    return (unlink)(POZICIONI);
}

static inline int Lidhu(int Kartelë, const struct sockaddr *adresëRrjeti, socklen_t Madhësi) {
    return (connect)(Kartelë, adresëRrjeti, Madhësi);
}
