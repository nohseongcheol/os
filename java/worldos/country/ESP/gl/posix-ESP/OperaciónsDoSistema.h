#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Abrir(const char *CAMIÑO, int Modo, ...) {
    if ((Modo & O_CREAT)
#ifdef O_TMPFILE
        || (Modo & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumentos;
        va_start(Argumentos, Modo);
        mode_t Configuración = va_arg(Argumentos, mode_t);
        va_end(Argumentos);
        return (open)(CAMIÑO, Modo, Configuración);
    }
    return (open)(CAMIÑO, Modo);
}

static inline ssize_t Lectura(int Ficheiro, void *datos, size_t Tamaño) {
    return (read)(Ficheiro, datos, Tamaño);
}

static inline ssize_t Escritura(int Ficheiro, const void *datos, size_t Tamaño) {
    return (write)(Ficheiro, datos, Tamaño);
}

static inline int Pechar(int Ficheiro) {
    return (close)(Ficheiro);
}

static inline off_t fixarPosiciónDoFicheiro(int Ficheiro, off_t Posición, int Modo) {
    return (lseek)(Ficheiro, Posición, Modo);
}

static inline int sincronizarFicheiro(int Ficheiro) {
    return (fsync)(Ficheiro);
}

static inline int Retirar(const char *CAMIÑO) {
    return (unlink)(CAMIÑO);
}

static inline int Conectar(int Ficheiro, const struct sockaddr *enderezoDeRede, socklen_t Tamaño) {
    return (connect)(Ficheiro, enderezoDeRede, Tamaño);
}
