#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Відкрити(const char *шлях, int Режим, ...) {
    if ((Режим & O_CREAT)
#ifdef O_TMPFILE
        || (Режим & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list аргументи;
        va_start(аргументи, Режим);
        mode_t Налаштування = va_arg(аргументи, mode_t);
        va_end(аргументи);
        return (open)(шлях, Режим, Налаштування);
    }
    return (open)(шлях, Режим);
}

static inline ssize_t Читання(int файл, void *дані, size_t Розмір) {
    return (read)(файл, дані, Розмір);
}

static inline ssize_t Запис(int файл, const void *дані, size_t Розмір) {
    return (write)(файл, дані, Розмір);
}

static inline int Закрити(int файл) {
    return (close)(файл);
}

static inline off_t встановитиПозиціюФайлу(int файл, off_t позиція, int Режим) {
    return (lseek)(файл, позиція, Режим);
}

static inline int синхронізуватиФайл(int файл) {
    return (fsync)(файл);
}

static inline int Вилучити(const char *шлях) {
    return (unlink)(шлях);
}

static inline int З_єднання(int файл, const struct sockaddr *Адреса, socklen_t Розмір) {
    return (connect)(файл, Адреса, Розмір);
}
