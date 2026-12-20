#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int abrir(const char *ruta, int modo, ...) {
    if ((modo & O_CREAT)
#ifdef O_TMPFILE
        || (modo & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumentos;
        va_start(argumentos, modo);
        mode_t ajustes = va_arg(argumentos, mode_t);
        va_end(argumentos);
        return (open)(ruta, modo, ajustes);
    }
    return (open)(ruta, modo);
}

static inline ssize_t leerBytes(int archivo, void *datos, size_t tamaño) {
    return (read)(archivo, datos, tamaño);
}

static inline ssize_t escribirOctetos(int archivo, const void *datos, size_t tamaño) {
    return (write)(archivo, datos, tamaño);
}

static inline int cerrar(int archivo) {
    return (close)(archivo);
}

static inline off_t posicionar(int archivo, off_t posición, int modo) {
    return (lseek)(archivo, posición, modo);
}

static inline int sincronizar(int archivo) {
    return (fsync)(archivo);
}

static inline int eliminar(const char *ruta) {
    return (unlink)(ruta);
}

static inline int conectar(int archivo, const struct sockaddr *dirección, socklen_t tamaño) {
    return (connect)(archivo, dirección, tamaño);
}
