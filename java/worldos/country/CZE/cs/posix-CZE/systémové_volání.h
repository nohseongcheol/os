#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Otevřít(const char *cesta_2, int Režim, ...) {
    if ((Režim & O_CREAT)
#ifdef O_TMPFILE
        || (Režim & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumenty;
        va_start(argumenty, Režim);
        mode_t Nastavení = va_arg(argumenty, mode_t);
        va_end(argumenty);
        return (open)(cesta_2, Režim, Nastavení);
    }
    return (open)(cesta_2, Režim);
}

static inline ssize_t Čtení(int název_souboru, void *bajtySouboru, size_t Velikost) {
    return (read)(název_souboru, bajtySouboru, Velikost);
}

static inline ssize_t Zápis(int název_souboru, const void *bajtySouboru, size_t Velikost) {
    return (write)(název_souboru, bajtySouboru, Velikost);
}

static inline int Zavřené(int název_souboru) {
    return (close)(název_souboru);
}

static inline off_t nastavPoziciSouboru(int název_souboru, off_t pozice, int Režim) {
    return (lseek)(název_souboru, pozice, Režim);
}

static inline int synchronizujSoubor(int název_souboru) {
    return (fsync)(název_souboru);
}

static inline int Odstranit(const char *cesta_2) {
    return (unlink)(cesta_2);
}

static inline int Připojit(int název_souboru, const struct sockaddr *Adresa, socklen_t Velikost) {
    return (connect)(název_souboru, Adresa, Velikost);
}
