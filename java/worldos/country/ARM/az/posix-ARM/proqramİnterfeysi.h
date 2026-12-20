#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Aç(const char *Cığır, int Mod, ...) {
    if ((Mod & O_CREAT)
#ifdef O_TMPFILE
        || (Mod & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list proqramArqumentləri;
        va_start(proqramArqumentləri, Mod);
        mode_t Sazlama = va_arg(proqramArqumentləri, mode_t);
        va_end(proqramArqumentləri);
        return (open)(Cığır, Mod, Sazlama);
    }
    return (open)(Cığır, Mod);
}

static inline ssize_t Oxuma(int FAYL, void *verilənlər, size_t Böyüklük) {
    return (read)(FAYL, verilənlər, Böyüklük);
}

static inline ssize_t Yazma(int FAYL, const void *verilənlər, size_t Böyüklük) {
    return (write)(FAYL, verilənlər, Böyüklük);
}

static inline int Bağla(int FAYL) {
    return (close)(FAYL);
}

static inline off_t faylMövqeyiniDəyiş(int FAYL, off_t fayldakıMövqe, int Mod) {
    return (lseek)(FAYL, fayldakıMövqe, Mod);
}

static inline int yazınıDiskəKöçür(int FAYL) {
    return (fsync)(FAYL);
}

static inline int Çıxart(const char *Cığır) {
    return (unlink)(Cığır);
}

static inline int Bağlan(int FAYL, const struct sockaddr *şəbəkəÜnvanı, socklen_t Böyüklük) {
    return (connect)(FAYL, şəbəkəÜnvanı, Böyüklük);
}
