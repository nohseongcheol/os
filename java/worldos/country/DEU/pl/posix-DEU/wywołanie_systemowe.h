#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Otwórz(const char *ścieżka_2, int Tryb, ...) {
    if ((Tryb & O_CREAT)
#ifdef O_TMPFILE
        || (Tryb & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumenty;
        va_start(argumenty, Tryb);
        mode_t Ustawienia = va_arg(argumenty, mode_t);
        va_end(argumenty);
        return (open)(ścieżka_2, Tryb, Ustawienia);
    }
    return (open)(ścieżka_2, Tryb);
}

static inline ssize_t Odczyt(int nazwa_pliku, void *dane, size_t Rozmiar) {
    return (read)(nazwa_pliku, dane, Rozmiar);
}

static inline ssize_t Zapis(int nazwa_pliku, const void *dane, size_t Rozmiar) {
    return (write)(nazwa_pliku, dane, Rozmiar);
}

static inline int Zamknięte(int nazwa_pliku) {
    return (close)(nazwa_pliku);
}

static inline off_t ustawPozycjęPliku(int nazwa_pliku, off_t pozycja, int Tryb) {
    return (lseek)(nazwa_pliku, pozycja, Tryb);
}

static inline int synchronizujPlik(int nazwa_pliku) {
    return (fsync)(nazwa_pliku);
}

static inline int Usuń(const char *ścieżka_2) {
    return (unlink)(ścieżka_2);
}

static inline int Połącz(int nazwa_pliku, const struct sockaddr *Adres, socklen_t Rozmiar) {
    return (connect)(nazwa_pliku, Adres, Rozmiar);
}
