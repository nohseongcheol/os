#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Открыть(const char *путь, int Режим, ...) {
    if ((Режим & O_CREAT)
#ifdef O_TMPFILE
        || (Режим & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list аргументы;
        va_start(аргументы, Режим);
        mode_t Настройки = va_arg(аргументы, mode_t);
        va_end(аргументы);
        return (open)(путь, Режим, Настройки);
    }
    return (open)(путь, Режим);
}

static inline ssize_t Чтение(int файл, void *данные, size_t Размер) {
    return (read)(файл, данные, Размер);
}

static inline ssize_t Запись(int файл, const void *данные, size_t Размер) {
    return (write)(файл, данные, Размер);
}

static inline int Закрыть(int файл) {
    return (close)(файл);
}

static inline off_t установитьПозициюФайла(int файл, off_t позиция, int Режим) {
    return (lseek)(файл, позиция, Режим);
}

static inline int синхронизироватьФайл(int файл) {
    return (fsync)(файл);
}

static inline int Удалить(const char *путь) {
    return (unlink)(путь);
}

static inline int Подключить(int файл, const struct sockaddr *сетевойАдрес, socklen_t Размер) {
    return (connect)(файл, сетевойАдрес, Размер);
}
