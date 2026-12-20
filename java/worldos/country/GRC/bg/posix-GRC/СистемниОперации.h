#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Отваряне(const char *ПЪТ, int Режим, ...) {
    if ((Режим & O_CREAT)
#ifdef O_TMPFILE
        || (Режим & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Параметри;
        va_start(Параметри, Режим);
        mode_t Настройки = va_arg(Параметри, mode_t);
        va_end(Параметри);
        return (open)(ПЪТ, Режим, Настройки);
    }
    return (open)(ПЪТ, Режим);
}

static inline ssize_t Четене(int Файл, void *данни, size_t Размер) {
    return (read)(Файл, данни, Размер);
}

static inline ssize_t Писане(int Файл, const void *данни, size_t Размер) {
    return (write)(Файл, данни, Размер);
}

static inline int Затворен(int Файл) {
    return (close)(Файл);
}

static inline off_t задайПозицияВъвФайла(int Файл, off_t Позиция, int Режим) {
    return (lseek)(Файл, Позиция, Режим);
}

static inline int синхронизирайФайла(int Файл) {
    return (fsync)(Файл);
}

static inline int Премахване(const char *ПЪТ) {
    return (unlink)(ПЪТ);
}

static inline int Свързване(int Файл, const struct sockaddr *мрежовАдрес, socklen_t Размер) {
    return (connect)(Файл, мрежовАдрес, Размер);
}
