#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Bula(const char *Tsejana, int Mokgwa, ...) {
    if ((Mokgwa & O_CREAT)
#ifdef O_TMPFILE
        || (Mokgwa & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Mokgwa);
        mode_t Dipeakanyo = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Tsejana, Mokgwa, Dipeakanyo);
    }
    return (open)(Tsejana, Mokgwa);
}

static inline ssize_t Bala(int Faele, void *data, size_t Bogolo) {
    return (read)(Faele, data, Bogolo);
}

static inline ssize_t Ngwala(int Faele, const void *data, size_t Bogolo) {
    return (write)(Faele, data, Bogolo);
}

static inline int Tswalela(int Faele) {
    return (close)(Faele);
}

static inline off_t seek(int Faele, off_t position, int Mokgwa) {
    return (lseek)(Faele, position, Mokgwa);
}

static inline int SystemCalls_sync(int Faele) {
    return (fsync)(Faele);
}

static inline int Tloša(const char *Tsejana) {
    return (unlink)(Tsejana);
}

static inline int Ikgokaganye(int Faele, const struct sockaddr *address, socklen_t Bogolo) {
    return (connect)(Faele, address, Bogolo);
}
