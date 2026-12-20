#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Buka(const char *LALUAN, int Mod, ...) {
    if ((Mod & O_CREAT)
#ifdef O_TMPFILE
        || (Mod & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumenPerintah;
        va_start(argumenPerintah, Mod);
        mode_t Tetapan = va_arg(argumenPerintah, mode_t);
        va_end(argumenPerintah);
        return (open)(LALUAN, Mod, Tetapan);
    }
    return (open)(LALUAN, Mod);
}

static inline ssize_t Baca(int Fail, void *dataBait, size_t Saiz) {
    return (read)(Fail, dataBait, Saiz);
}

static inline ssize_t Tulis(int Fail, const void *dataBait, size_t Saiz) {
    return (write)(Fail, dataBait, Saiz);
}

static inline int Tutup(int Fail) {
    return (close)(Fail);
}

static inline off_t tetapkanKedudukanFail(int Fail, off_t Kedudukan, int Mod) {
    return (lseek)(Fail, Kedudukan, Mod);
}

static inline int segerakkanFail(int Fail) {
    return (fsync)(Fail);
}

static inline int Buang(const char *LALUAN) {
    return (unlink)(LALUAN);
}

static inline int Sambung(int Fail, const struct sockaddr *alamatRangkaian, socklen_t Saiz) {
    return (connect)(Fail, alamatRangkaian, Saiz);
}
