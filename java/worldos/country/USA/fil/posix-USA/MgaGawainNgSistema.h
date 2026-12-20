#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int buksanAngTalaksan(const char *landas, int paraanNgPagbukas, ...) {
    if ((paraanNgPagbukas & O_CREAT)
#ifdef O_TMPFILE
        || (paraanNgPagbukas & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list mgaArgumento;
        va_start(mgaArgumento, paraanNgPagbukas);
        mode_t Mga_Setting = va_arg(mgaArgumento, mode_t);
        va_end(mgaArgumento);
        return (open)(landas, paraanNgPagbukas, Mga_Setting);
    }
    return (open)(landas, paraanNgPagbukas);
}

static inline ssize_t bumasaNgMgaByte(int talaksan, void *datos, size_t lakiNgTalaksan) {
    return (read)(talaksan, datos, lakiNgTalaksan);
}

static inline ssize_t sumulatNgMgaByte(int talaksan, const void *datos, size_t lakiNgTalaksan) {
    return (write)(talaksan, datos, lakiNgTalaksan);
}

static inline int isaraAngFile(int talaksan) {
    return (close)(talaksan);
}

static inline off_t itakdaAngPosisyonSaFile(int talaksan, off_t puwestoSaTalaksan, int paraanNgPagbukas) {
    return (lseek)(talaksan, puwestoSaTalaksan, paraanNgPagbukas);
}

static inline int isabayAngFileSaImbakan(int talaksan) {
    return (fsync)(talaksan);
}

static inline int burahinAngTalaksan(const char *landas) {
    return (unlink)(landas);
}

static inline int kumonekta(int talaksan, const struct sockaddr *adresNgNetwork, socklen_t lakiNgTalaksan) {
    return (connect)(talaksan, adresNgNetwork, lakiNgTalaksan);
}
