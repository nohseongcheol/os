#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Agor(const char *LLWYBR, int Modd, ...) {
    if ((Modd & O_CREAT)
#ifdef O_TMPFILE
        || (Modd & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list dadleuonGorchymyn;
        va_start(dadleuonGorchymyn, Modd);
        mode_t Gosodiadau = va_arg(dadleuonGorchymyn, mode_t);
        va_end(dadleuonGorchymyn);
        return (open)(LLWYBR, Modd, Gosodiadau);
    }
    return (open)(LLWYBR, Modd);
}

static inline ssize_t Darllen(int Ffeil, void *dataBeit, size_t Maint) {
    return (read)(Ffeil, dataBeit, Maint);
}

static inline ssize_t Ysgrifennu(int Ffeil, const void *dataBeit, size_t Maint) {
    return (write)(Ffeil, dataBeit, Maint);
}

static inline int Cau(int Ffeil) {
    return (close)(Ffeil);
}

static inline off_t gosodSafleFfeil(int Ffeil, off_t safleFfeil, int Modd) {
    return (lseek)(Ffeil, safleFfeil, Modd);
}

static inline int cydamseruFfeil(int Ffeil) {
    return (fsync)(Ffeil);
}

static inline int Tynnu(const char *LLWYBR) {
    return (unlink)(LLWYBR);
}

static inline int cysylltu(int Ffeil, const struct sockaddr *cyfeiriadRhwydwaith, socklen_t Maint) {
    return (connect)(Ffeil, cyfeiriadRhwydwaith, Maint);
}
