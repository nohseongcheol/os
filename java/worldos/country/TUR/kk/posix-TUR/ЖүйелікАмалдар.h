#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Ашу(const char *Жол_2, int Режимі, ...) {
    if ((Режимі & O_CREAT)
#ifdef O_TMPFILE
        || (Режимі & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Аргументтер;
        va_start(Аргументтер, Режимі);
        mode_t Баптаулар = va_arg(Аргументтер, mode_t);
        va_end(Аргументтер);
        return (open)(Жол_2, Режимі, Баптаулар);
    }
    return (open)(Жол_2, Режимі);
}

static inline ssize_t Оқу(int Файл, void *деректер, size_t Өлшемі) {
    return (read)(Файл, деректер, Өлшемі);
}

static inline ssize_t Жазу(int Файл, const void *деректер, size_t Өлшемі) {
    return (write)(Файл, деректер, Өлшемі);
}

static inline int Жабу(int Файл) {
    return (close)(Файл);
}

static inline off_t файлОрнынБелгілеу(int Файл, off_t Орны, int Режимі) {
    return (lseek)(Файл, Орны, Режимі);
}

static inline int файлдыСинхрондау(int Файл) {
    return (fsync)(Файл);
}

static inline int Өшіру(const char *Жол_2) {
    return (unlink)(Жол_2);
}

static inline int Байланысу(int Файл, const struct sockaddr *address, socklen_t Өлшемі) {
    return (connect)(Файл, address, Өлшемі);
}
