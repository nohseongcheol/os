#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Aç(const char *yol, int Kip, ...) {
    if ((Kip & O_CREAT)
#ifdef O_TMPFILE
        || (Kip & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list bağımsız_değişkenler;
        va_start(bağımsız_değişkenler, Kip);
        mode_t Ayarlar = va_arg(bağımsız_değişkenler, mode_t);
        va_end(bağımsız_değişkenler);
        return (open)(yol, Kip, Ayarlar);
    }
    return (open)(yol, Kip);
}

static inline ssize_t Okuma(int dosya, void *veri, size_t Boyut) {
    return (read)(dosya, veri, Boyut);
}

static inline ssize_t Yazma(int dosya, const void *veri, size_t Boyut) {
    return (write)(dosya, veri, Boyut);
}

static inline int Kapat(int dosya) {
    return (close)(dosya);
}

static inline off_t dosyaKonumunuAyarla(int dosya, off_t konum, int Kip) {
    return (lseek)(dosya, konum, Kip);
}

static inline int dosyayıEşitle(int dosya) {
    return (fsync)(dosya);
}

static inline int Kaldır(const char *yol) {
    return (unlink)(yol);
}

static inline int Bağlan(int dosya, const struct sockaddr *ağAdresi, socklen_t Boyut) {
    return (connect)(dosya, ağAdresi, Boyut);
}
