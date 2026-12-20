#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int funguaFaili(const char *njia, int haliYaKufungua, ...) {
    if ((haliYaKufungua & O_CREAT)
#ifdef O_TMPFILE
        || (haliYaKufungua & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list hojaZaAmri;
        va_start(hojaZaAmri, haliYaKufungua);
        mode_t Mipangilio = va_arg(hojaZaAmri, mode_t);
        va_end(hojaZaAmri);
        return (open)(njia, haliYaKufungua, Mipangilio);
    }
    return (open)(njia, haliYaKufungua);
}

static inline ssize_t somaBaiti(int faili, void *dataZaBaiti, size_t Ukubwa) {
    return (read)(faili, dataZaBaiti, Ukubwa);
}

static inline ssize_t andikaBaiti(int faili, const void *dataZaBaiti, size_t Ukubwa) {
    return (write)(faili, dataZaBaiti, Ukubwa);
}

static inline int funga(int faili) {
    return (close)(faili);
}

static inline off_t wekaNafasiYaFaili(int faili, off_t nafasiKatikaFaili, int haliYaKufungua) {
    return (lseek)(faili, nafasiKatikaFaili, haliYaKufungua);
}

static inline int landanishaFaili(int faili) {
    return (fsync)(faili);
}

static inline int Futa_faili(const char *njia) {
    return (unlink)(njia);
}

static inline int unganisha(int faili, const struct sockaddr *anwani, socklen_t Ukubwa) {
    return (connect)(faili, anwani, Ukubwa);
}
