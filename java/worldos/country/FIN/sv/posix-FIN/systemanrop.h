#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Öppna(const char *sökväg_2, int Läge, ...) {
    if ((Läge & O_CREAT)
#ifdef O_TMPFILE
        || (Läge & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argument;
        va_start(argument, Läge);
        mode_t Inställningar = va_arg(argument, mode_t);
        va_end(argument);
        return (open)(sökväg_2, Läge, Inställningar);
    }
    return (open)(sökväg_2, Läge);
}

static inline ssize_t Läs(int filnamn, void *bytedata, size_t Storlek) {
    return (read)(filnamn, bytedata, Storlek);
}

static inline ssize_t Skriv(int filnamn, const void *bytedata, size_t Storlek) {
    return (write)(filnamn, bytedata, Storlek);
}

static inline int Stäng(int filnamn) {
    return (close)(filnamn);
}

static inline off_t angeFilposition(int filnamn, off_t position, int Läge) {
    return (lseek)(filnamn, position, Läge);
}

static inline int synkroniseraFil(int filnamn) {
    return (fsync)(filnamn);
}

static inline int Ta_bort(const char *sökväg_2) {
    return (unlink)(sökväg_2);
}

static inline int Anslut(int filnamn, const struct sockaddr *Adress, socklen_t Storlek) {
    return (connect)(filnamn, Adress, Storlek);
}
