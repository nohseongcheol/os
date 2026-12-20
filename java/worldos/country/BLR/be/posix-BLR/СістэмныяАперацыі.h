#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Адкрыць(const char *ШЛЯХ, int Рэжым, ...) {
    if ((Рэжым & O_CREAT)
#ifdef O_TMPFILE
        || (Рэжым & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list аргументыКаманды;
        va_start(аргументыКаманды, Рэжым);
        mode_t Усталёўкі = va_arg(аргументыКаманды, mode_t);
        va_end(аргументыКаманды);
        return (open)(ШЛЯХ, Рэжым, Усталёўкі);
    }
    return (open)(ШЛЯХ, Рэжым);
}

static inline ssize_t Чытанне(int Файл, void *дадзеныя, size_t Памер) {
    return (read)(Файл, дадзеныя, Памер);
}

static inline ssize_t Запіс(int Файл, const void *дадзеныя, size_t Памер) {
    return (write)(Файл, дадзеныя, Памер);
}

static inline int Закрыць(int Файл) {
    return (close)(Файл);
}

static inline off_t задацьПазіцыюЎФайле(int Файл, off_t Пазіцыя, int Рэжым) {
    return (lseek)(Файл, Пазіцыя, Рэжым);
}

static inline int сінхранізавацьФайл(int Файл) {
    return (fsync)(Файл);
}

static inline int Выдаліць(const char *ШЛЯХ) {
    return (unlink)(ШЛЯХ);
}

static inline int Злучыцца(int Файл, const struct sockaddr *сеткавыАдрас, socklen_t Памер) {
    return (connect)(Файл, сеткавыАдрас, Памер);
}
