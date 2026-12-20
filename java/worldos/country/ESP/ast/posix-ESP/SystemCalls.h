#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Abrir(const char *Camín, int Mou, ...) {
    if ((Mou & O_CREAT)
#ifdef O_TMPFILE
        || (Mou & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumentu;
        va_start(Argumentu, Mou);
        mode_t Axustes = va_arg(Argumentu, mode_t);
        va_end(Argumentu);
        return (open)(Camín, Mou, Axustes);
    }
    return (open)(Camín, Mou);
}

static inline ssize_t Llectura(int Ficheru, void *data, size_t Tamañu) {
    return (read)(Ficheru, data, Tamañu);
}

static inline ssize_t Escritura(int Ficheru, const void *data, size_t Tamañu) {
    return (write)(Ficheru, data, Tamañu);
}

static inline int Zarrar(int Ficheru) {
    return (close)(Ficheru);
}

static inline off_t seek(int Ficheru, off_t Posición, int Mou) {
    return (lseek)(Ficheru, Posición, Mou);
}

static inline int SystemCalls_sync(int Ficheru) {
    return (fsync)(Ficheru);
}

static inline int Desaniciar(const char *Camín) {
    return (unlink)(Camín);
}

static inline int Coneutar(int Ficheru, const struct sockaddr *address, socklen_t Tamañu) {
    return (connect)(Ficheru, address, Tamañu);
}
