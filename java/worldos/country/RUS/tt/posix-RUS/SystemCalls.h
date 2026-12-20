#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *Yul, int Isul, ...) {
    if ((Isul & O_CREAT)
#ifdef O_TMPFILE
        || (Isul & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Isul);
        mode_t Caylaw = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Yul, Isul, Caylaw);
    }
    return (open)(Yul, Isul);
}

static inline ssize_t SystemCalls_read(int Birem, void *мәгълүмат, size_t Olılıq) {
    return (read)(Birem, мәгълүмат, Olılıq);
}

static inline ssize_t язу(int Birem, const void *мәгълүмат, size_t Olılıq) {
    return (write)(Birem, мәгълүмат, Olılıq);
}

static inline int Yap(int Birem) {
    return (close)(Birem);
}

static inline off_t seek(int Birem, off_t position, int Isul) {
    return (lseek)(Birem, position, Isul);
}

static inline int SystemCalls_sync(int Birem) {
    return (fsync)(Birem);
}

static inline int Бетерү(const char *Yul) {
    return (unlink)(Yul);
}

static inline int SystemCalls_connect(int Birem, const struct sockaddr *челтәр_адресы, socklen_t Olılıq) {
    return (connect)(Birem, челтәр_адресы, Olılıq);
}
