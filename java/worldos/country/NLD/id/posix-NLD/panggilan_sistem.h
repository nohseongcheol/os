#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Buka(const char *jalur, int modusBuka, ...) {
    if ((modusBuka & O_CREAT)
#ifdef O_TMPFILE
        || (modusBuka & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumen;
        va_start(argumen, modusBuka);
        mode_t Konfigurasi = va_arg(argumen, mode_t);
        va_end(argumen);
        return (open)(jalur, modusBuka, Konfigurasi);
    }
    return (open)(jalur, modusBuka);
}

static inline ssize_t Baca(int berkas, void *data, size_t Ukuran) {
    return (read)(berkas, data, Ukuran);
}

static inline ssize_t Tulis(int berkas, const void *data, size_t Ukuran) {
    return (write)(berkas, data, Ukuran);
}

static inline int Tutup(int berkas) {
    return (close)(berkas);
}

static inline off_t aturPosisiBerkas(int berkas, off_t posisi, int modusBuka) {
    return (lseek)(berkas, posisi, modusBuka);
}

static inline int sinkronkanBerkas(int berkas) {
    return (fsync)(berkas);
}

static inline int Hapus(const char *jalur) {
    return (unlink)(jalur);
}

static inline int Sambung(int berkas, const struct sockaddr *alamatJaringan, socklen_t Ukuran) {
    return (connect)(berkas, alamatJaringan, Ukuran);
}
