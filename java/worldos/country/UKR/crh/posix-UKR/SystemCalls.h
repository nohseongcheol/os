#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Aç(const char *Yolçıq, int Tarz, ...) {
    if ((Tarz & O_CREAT)
#ifdef O_TMPFILE
        || (Tarz & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Tarz);
        mode_t Tesbitler = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Yolçıq, Tarz, Tesbitler);
    }
    return (open)(Yolçıq, Tarz);
}

static inline ssize_t Okuma(int Dosya, void *data, size_t Boyut) {
    return (read)(Dosya, data, Boyut);
}

static inline ssize_t Yazma(int Dosya, const void *data, size_t Boyut) {
    return (write)(Dosya, data, Boyut);
}

static inline int Qapat(int Dosya) {
    return (close)(Dosya);
}

static inline off_t seek(int Dosya, off_t position, int Tarz) {
    return (lseek)(Dosya, position, Tarz);
}

static inline int SystemCalls_sync(int Dosya) {
    return (fsync)(Dosya);
}

static inline int Çetlet(const char *Yolçıq) {
    return (unlink)(Yolçıq);
}

static inline int Bağlan(int Dosya, const struct sockaddr *address, socklen_t Boyut) {
    return (connect)(Dosya, address, Boyut);
}
