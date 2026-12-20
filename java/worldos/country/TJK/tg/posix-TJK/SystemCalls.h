#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Кушодан(const char *масир, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Танзимот = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(масир, mode, Танзимот);
    }
    return (open)(масир, mode);
}

static inline ssize_t Хондан(int Файл, void *иттилоот, size_t Андоза) {
    return (read)(Файл, иттилоот, Андоза);
}

static inline ssize_t Навиштан(int Файл, const void *иттилоот, size_t Андоза) {
    return (write)(Файл, иттилоот, Андоза);
}

static inline int Пӯшидан(int Файл) {
    return (close)(Файл);
}

static inline off_t seek(int Файл, off_t position, int mode) {
    return (lseek)(Файл, position, mode);
}

static inline int SystemCalls_sync(int Файл) {
    return (fsync)(Файл);
}

static inline int Нобуд_кардан(const char *масир) {
    return (unlink)(масир);
}

static inline int SystemCalls_connect(int Файл, const struct sockaddr *address, socklen_t Андоза) {
    return (connect)(Файл, address, Андоза);
}
