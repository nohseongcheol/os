#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Sokafy(const char *LALANA, int Fomba, ...) {
    if ((Fomba & O_CREAT)
#ifdef O_TMPFILE
        || (Fomba & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Fomba);
        mode_t Fandrindrana = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(LALANA, Fomba, Fandrindrana);
    }
    return (open)(LALANA, Fomba);
}

static inline ssize_t Mamaky(int Rakitra, void *data, size_t Habe) {
    return (read)(Rakitra, data, Habe);
}

static inline ssize_t Manoratra(int Rakitra, const void *data, size_t Habe) {
    return (write)(Rakitra, data, Habe);
}

static inline int hidio(int Rakitra) {
    return (close)(Rakitra);
}

static inline off_t seek(int Rakitra, off_t position, int Fomba) {
    return (lseek)(Rakitra, position, Fomba);
}

static inline int SystemCalls_sync(int Rakitra) {
    return (fsync)(Rakitra);
}

static inline int Esory(const char *LALANA) {
    return (unlink)(LALANA);
}

static inline int Atomboy(int Rakitra, const struct sockaddr *address, socklen_t Habe) {
    return (connect)(Rakitra, address, Habe);
}
