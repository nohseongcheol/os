#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Отвори(const char *ПАТЕКА, int Режим, ...) {
    if ((Режим & O_CREAT)
#ifdef O_TMPFILE
        || (Режим & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Аргументи;
        va_start(Аргументи, Режим);
        mode_t Подесувања = va_arg(Аргументи, mode_t);
        va_end(Аргументи);
        return (open)(ПАТЕКА, Режим, Подесувања);
    }
    return (open)(ПАТЕКА, Режим);
}

static inline ssize_t Читај(int Датотека, void *податоци, size_t Големина) {
    return (read)(Датотека, податоци, Големина);
}

static inline ssize_t Запиши(int Датотека, const void *податоци, size_t Големина) {
    return (write)(Датотека, податоци, Големина);
}

static inline int Затвори(int Датотека) {
    return (close)(Датотека);
}

static inline off_t поставиПозицијаВоДатотеката(int Датотека, off_t Позиција, int Режим) {
    return (lseek)(Датотека, Позиција, Режим);
}

static inline int синхронизирајДатотека(int Датотека) {
    return (fsync)(Датотека);
}

static inline int Отстрани(const char *ПАТЕКА) {
    return (unlink)(ПАТЕКА);
}

static inline int Врзи_се(int Датотека, const struct sockaddr *мрежна_адреса, socklen_t Големина) {
    return (connect)(Датотека, мрежна_адреса, Големина);
}
