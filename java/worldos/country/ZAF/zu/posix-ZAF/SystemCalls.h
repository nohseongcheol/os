#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Vula(const char *Indlela_2, int Indlela, ...) {
    if ((Indlela & O_CREAT)
#ifdef O_TMPFILE
        || (Indlela & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Indlela);
        mode_t Izinhlelo = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Indlela_2, Indlela, Izinhlelo);
    }
    return (open)(Indlela_2, Indlela);
}

static inline ssize_t Funda(int Ihele, void *imininingwane, size_t Ubungako) {
    return (read)(Ihele, imininingwane, Ubungako);
}

static inline ssize_t Bhala(int Ihele, const void *imininingwane, size_t Ubungako) {
    return (write)(Ihele, imininingwane, Ubungako);
}

static inline int Vala(int Ihele) {
    return (close)(Ihele);
}

static inline off_t seek(int Ihele, off_t position, int Indlela) {
    return (lseek)(Ihele, position, Indlela);
}

static inline int SystemCalls_sync(int Ihele) {
    return (fsync)(Ihele);
}

static inline int Susa(const char *Indlela_2) {
    return (unlink)(Indlela_2);
}

static inline int Xhumanisa(int Ihele, const struct sockaddr *address, socklen_t Ubungako) {
    return (connect)(Ihele, address, Ubungako);
}
