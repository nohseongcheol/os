#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Huaki(const char *ara, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Ngā_Tautuhinga = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(ara, mode, Ngā_Tautuhinga);
    }
    return (open)(ara, mode);
}

static inline ssize_t Pānuitia(int Kōnae, void *raraunga, size_t Rahi) {
    return (read)(Kōnae, raraunga, Rahi);
}

static inline ssize_t Tuhia(int Kōnae, const void *raraunga, size_t Rahi) {
    return (write)(Kōnae, raraunga, Rahi);
}

static inline int Kati(int Kōnae) {
    return (close)(Kōnae);
}

static inline off_t seek(int Kōnae, off_t position, int mode) {
    return (lseek)(Kōnae, position, mode);
}

static inline int SystemCalls_sync(int Kōnae) {
    return (fsync)(Kōnae);
}

static inline int Tangohia(const char *ara) {
    return (unlink)(ara);
}

static inline int SystemCalls_connect(int Kōnae, const struct sockaddr *address, socklen_t Rahi) {
    return (connect)(Kōnae, address, Rahi);
}
