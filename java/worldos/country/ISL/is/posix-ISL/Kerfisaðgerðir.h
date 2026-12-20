#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Opna(const char *SLÓÐ, int Hamur, ...) {
    if ((Hamur & O_CREAT)
#ifdef O_TMPFILE
        || (Hamur & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Viðföng;
        va_start(Viðföng, Hamur);
        mode_t Stillingar = va_arg(Viðföng, mode_t);
        va_end(Viðföng);
        return (open)(SLÓÐ, Hamur, Stillingar);
    }
    return (open)(SLÓÐ, Hamur);
}

static inline ssize_t Lestur(int Skrá, void *gögn, size_t Stærð) {
    return (read)(Skrá, gögn, Stærð);
}

static inline ssize_t Skrift(int Skrá, const void *gögn, size_t Stærð) {
    return (write)(Skrá, gögn, Stærð);
}

static inline int Loka(int Skrá) {
    return (close)(Skrá);
}

static inline off_t stillaSkráarstöðu(int Skrá, off_t Staðsetning, int Hamur) {
    return (lseek)(Skrá, Staðsetning, Hamur);
}

static inline int samstillaSkrá(int Skrá) {
    return (fsync)(Skrá);
}

static inline int Fjarlægja(const char *SLÓÐ) {
    return (unlink)(SLÓÐ);
}

static inline int Tengjast(int Skrá, const struct sockaddr *netfangVélar, socklen_t Stærð) {
    return (connect)(Skrá, netfangVélar, Stærð);
}
