#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Abrir(const char *caminho, int Modo, ...) {
    if ((Modo & O_CREAT)
#ifdef O_TMPFILE
        || (Modo & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list argumentos;
        va_start(argumentos, Modo);
        mode_t Definições = va_arg(argumentos, mode_t);
        va_end(argumentos);
        return (open)(caminho, Modo, Definições);
    }
    return (open)(caminho, Modo);
}

static inline ssize_t Leitura(int ficheiro, void *dados, size_t Tamanho) {
    return (read)(ficheiro, dados, Tamanho);
}

static inline ssize_t Escrita(int ficheiro, const void *dados, size_t Tamanho) {
    return (write)(ficheiro, dados, Tamanho);
}

static inline int Fechar(int ficheiro) {
    return (close)(ficheiro);
}

static inline off_t definirPosição(int ficheiro, off_t posição, int Modo) {
    return (lseek)(ficheiro, posição, Modo);
}

static inline int sincronizarArquivo(int ficheiro) {
    return (fsync)(ficheiro);
}

static inline int Remover(const char *caminho) {
    return (unlink)(caminho);
}

static inline int Ligar(int ficheiro, const struct sockaddr *Endereço, socklen_t Tamanho) {
    return (connect)(ficheiro, Endereço, Tamanho);
}
