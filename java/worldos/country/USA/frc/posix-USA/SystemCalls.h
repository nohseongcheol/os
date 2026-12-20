#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Configuration = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Configuration);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Dossier, void *data, size_t size) {
    return (read)(Dossier, data, size);
}

static inline ssize_t SystemCalls_write(int Dossier, const void *data, size_t size) {
    return (write)(Dossier, data, size);
}

static inline int SystemCalls_close(int Dossier) {
    return (close)(Dossier);
}

static inline off_t seek(int Dossier, off_t position, int mode) {
    return (lseek)(Dossier, position, mode);
}

static inline int SystemCalls_sync(int Dossier) {
    return (fsync)(Dossier);
}

static inline int Effacer_le_fichier(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Dossier, const struct sockaddr *address, socklen_t size) {
    return (connect)(Dossier, address, size);
}
