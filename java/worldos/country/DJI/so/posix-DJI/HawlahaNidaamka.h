#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int furFaylka(const char *jidkaFaylka, int habkaFurista, ...) {
    if ((habkaFurista & O_CREAT)
#ifdef O_TMPFILE
        || (habkaFurista & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list doodahaAmarka;
        va_start(doodahaAmarka, habkaFurista);
        mode_t dejimaha = va_arg(doodahaAmarka, mode_t);
        va_end(doodahaAmarka);
        return (open)(jidkaFaylka, habkaFurista, dejimaha);
    }
    return (open)(jidkaFaylka, habkaFurista);
}

static inline ssize_t akhriBaytyada(int Fayl, void *xogBaytyoAh, size_t cabbirkaFaylka) {
    return (read)(Fayl, xogBaytyoAh, cabbirkaFaylka);
}

static inline ssize_t qorBaytyada(int Fayl, const void *xogBaytyoAh, size_t cabbirkaFaylka) {
    return (write)(Fayl, xogBaytyoAh, cabbirkaFaylka);
}

static inline int xirFaylka(int Fayl) {
    return (close)(Fayl);
}

static inline off_t rarBooskaFaylka(int Fayl, off_t booskaFaylka, int habkaFurista) {
    return (lseek)(Fayl, booskaFaylka, habkaFurista);
}

static inline int kuQorKaydkaJoogtadaAh(int Fayl) {
    return (fsync)(Fayl);
}

static inline int Tirtir_fayl(const char *jidkaFaylka) {
    return (unlink)(jidkaFaylka);
}

static inline int kuXidhMartigeliyaha(int Fayl, const struct sockaddr *cinwaankaShabakadda, socklen_t cabbirkaFaylka) {
    return (connect)(Fayl, cinwaankaShabakadda, cabbirkaFaylka);
}
