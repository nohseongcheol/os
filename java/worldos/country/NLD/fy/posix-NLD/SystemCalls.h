#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Iepenje(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Arguminten;
        va_start(Arguminten, mode);
        mode_t Ynstellings = va_arg(Arguminten, mode_t);
        va_end(Arguminten);
        return (open)(path, mode, Ynstellings);
    }
    return (open)(path, mode);
}

static inline ssize_t Lêze(int Bestân, void *data, size_t Grutte) {
    return (read)(Bestân, data, Grutte);
}

static inline ssize_t Skriuwe(int Bestân, const void *data, size_t Grutte) {
    return (write)(Bestân, data, Grutte);
}

static inline int Slute(int Bestân) {
    return (close)(Bestân);
}

static inline off_t seek(int Bestân, off_t position, int mode) {
    return (lseek)(Bestân, position, mode);
}

static inline int SystemCalls_sync(int Bestân) {
    return (fsync)(Bestân);
}

static inline int Fuortsmite(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Bestân, const struct sockaddr *address, socklen_t Grutte) {
    return (connect)(Bestân, address, Grutte);
}
