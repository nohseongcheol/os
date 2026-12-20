#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Aperir(const char *Percurso, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumentos;
        va_start(Argumentos, mode);
        mode_t Configuration = va_arg(Argumentos, mode_t);
        va_end(Argumentos);
        return (open)(Percurso, mode, Configuration);
    }
    return (open)(Percurso, mode);
}

static inline ssize_t Lege(int file, void *data, size_t Grandor) {
    return (read)(file, data, Grandor);
}

static inline ssize_t Scribe(int file, const void *data, size_t Grandor) {
    return (write)(file, data, Grandor);
}

static inline int Clauder(int file) {
    return (close)(file);
}

static inline off_t seek(int file, off_t position, int mode) {
    return (lseek)(file, position, mode);
}

static inline int SystemCalls_sync(int file) {
    return (fsync)(file);
}

static inline int Remover(const char *Percurso) {
    return (unlink)(Percurso);
}

static inline int SystemCalls_connect(int file, const struct sockaddr *address, socklen_t Grandor) {
    return (connect)(file, address, Grandor);
}
