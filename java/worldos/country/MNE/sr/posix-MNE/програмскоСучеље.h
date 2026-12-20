#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Отвори(const char *ПУТАЊА, int Начин_рада, ...) {
    if ((Начин_рада & O_CREAT)
#ifdef O_TMPFILE
        || (Начин_рада & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Аргументи;
        va_start(Аргументи, Начин_рада);
        mode_t Поставке = va_arg(Аргументи, mode_t);
        va_end(Аргументи);
        return (open)(ПУТАЊА, Начин_рада, Поставке);
    }
    return (open)(ПУТАЊА, Начин_рада);
}

static inline ssize_t Чита(int Датотека, void *бајтовиДатотеке, size_t Величина) {
    return (read)(Датотека, бајтовиДатотеке, Величина);
}

static inline ssize_t Пише(int Датотека, const void *бајтовиДатотеке, size_t Величина) {
    return (write)(Датотека, бајтовиДатотеке, Величина);
}

static inline int Затворен(int Датотека) {
    return (close)(Датотека);
}

static inline off_t помериПоложајУДатотеци(int Датотека, off_t Положај, int Начин_рада) {
    return (lseek)(Датотека, Положај, Начин_рада);
}

static inline int потврдиУписНаДиск(int Датотека) {
    return (fsync)(Датотека);
}

static inline int Уклони(const char *ПУТАЊА) {
    return (unlink)(ПУТАЊА);
}

static inline int Повежи_се(int Датотека, const struct sockaddr *мрежнаАдреса, socklen_t Величина) {
    return (connect)(Датотека, мрежнаАдреса, Величина);
}
