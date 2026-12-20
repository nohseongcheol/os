#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Malfermu(const char *Vojo, int Reĝimo, ...) {
    if ((Reĝimo & O_CREAT)
#ifdef O_TMPFILE
        || (Reĝimo & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumentoj;
        va_start(Argumentoj, Reĝimo);
        mode_t Agordoj = va_arg(Argumentoj, mode_t);
        va_end(Argumentoj);
        return (open)(Vojo, Reĝimo, Agordoj);
    }
    return (open)(Vojo, Reĝimo);
}

static inline ssize_t Lego(int Dosiero, void *bajtajDatumoj, size_t Amplekso) {
    return (read)(Dosiero, bajtajDatumoj, Amplekso);
}

static inline ssize_t Skribo(int Dosiero, const void *bajtajDatumoj, size_t Amplekso) {
    return (write)(Dosiero, bajtajDatumoj, Amplekso);
}

static inline int Fermu(int Dosiero) {
    return (close)(Dosiero);
}

static inline off_t agordiDosierpozicion(int Dosiero, off_t dosierpozicio, int Reĝimo) {
    return (lseek)(Dosiero, dosierpozicio, Reĝimo);
}

static inline int sinkronigiDosieron(int Dosiero) {
    return (fsync)(Dosiero);
}

static inline int Forigi(const char *Vojo) {
    return (unlink)(Vojo);
}

static inline int Konekti(int Dosiero, const struct sockaddr *retadreso, socklen_t Amplekso) {
    return (connect)(Dosiero, retadreso, Amplekso);
}
