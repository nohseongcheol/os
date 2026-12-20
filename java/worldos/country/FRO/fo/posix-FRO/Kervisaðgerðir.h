#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Kervisaðgerðir_open(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t settings = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, settings);
    }
    return (open)(path, mode);
}

static inline ssize_t lesBýti(int Fíla, void *data, size_t Stødd) {
    return (read)(Fíla, data, Stødd);
}

static inline ssize_t skrivaBýti(int Fíla, const void *data, size_t Stødd) {
    return (write)(Fíla, data, Stødd);
}

static inline int Kervisaðgerðir_close(int Fíla) {
    return (close)(Fíla);
}

static inline off_t setStøðuÍFílu(int Fíla, off_t position, int mode) {
    return (lseek)(Fíla, position, mode);
}

static inline int samstillaFílu(int Fíla) {
    return (fsync)(Fíla);
}

static inline int Tak_burtur(const char *path) {
    return (unlink)(path);
}

static inline int Kervisaðgerðir_connect(int Fíla, const struct sockaddr *address, socklen_t Stødd) {
    return (connect)(Fíla, address, Stødd);
}
