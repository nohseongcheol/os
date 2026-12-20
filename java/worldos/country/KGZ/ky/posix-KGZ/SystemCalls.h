#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Ачуу(const char *ЖОЛ, int Режим, ...) {
    if ((Режим & O_CREAT)
#ifdef O_TMPFILE
        || (Режим & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Режим);
        mode_t Орнотуулар = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(ЖОЛ, Режим, Орнотуулар);
    }
    return (open)(ЖОЛ, Режим);
}

static inline ssize_t Окуу(int Файл, void *берилмелер, size_t Өлчөмү) {
    return (read)(Файл, берилмелер, Өлчөмү);
}

static inline ssize_t Жазуу(int Файл, const void *берилмелер, size_t Өлчөмү) {
    return (write)(Файл, берилмелер, Өлчөмү);
}

static inline int Жабуу(int Файл) {
    return (close)(Файл);
}

static inline off_t seek(int Файл, off_t Турган_жери, int Режим) {
    return (lseek)(Файл, Турган_жери, Режим);
}

static inline int SystemCalls_sync(int Файл) {
    return (fsync)(Файл);
}

static inline int Өчүрүү(const char *ЖОЛ) {
    return (unlink)(ЖОЛ);
}

static inline int Туташуу(int Файл, const struct sockaddr *address, socklen_t Өлчөмү) {
    return (connect)(Файл, address, Өлчөмү);
}
