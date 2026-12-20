#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Нээх(const char *ЗАМ, int Горим, ...) {
    if ((Горим & O_CREAT)
#ifdef O_TMPFILE
        || (Горим & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Горим);
        mode_t Тохиргоо = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(ЗАМ, Горим, Тохиргоо);
    }
    return (open)(ЗАМ, Горим);
}

static inline ssize_t Унших(int Файл, void *өгөгдөл, size_t Хэмжээ) {
    return (read)(Файл, өгөгдөл, Хэмжээ);
}

static inline ssize_t Бичих(int Файл, const void *өгөгдөл, size_t Хэмжээ) {
    return (write)(Файл, өгөгдөл, Хэмжээ);
}

static inline int Хаах(int Файл) {
    return (close)(Файл);
}

static inline off_t seek(int Файл, off_t position, int Горим) {
    return (lseek)(Файл, position, Горим);
}

static inline int SystemCalls_sync(int Файл) {
    return (fsync)(Файл);
}

static inline int Устгах(const char *ЗАМ) {
    return (unlink)(ЗАМ);
}

static inline int Холбох(int Файл, const struct sockaddr *address, socklen_t Хэмжээ) {
    return (connect)(Файл, address, Хэмжээ);
}
