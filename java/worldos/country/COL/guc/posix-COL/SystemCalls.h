#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *wopu_a_ttaaleemüin, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Apansajaa = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(wopu_a_ttaaleemüin, mode, Apansajaa);
    }
    return (open)(wopu_a_ttaaleemüin, mode);
}

static inline ssize_t SystemCalls_read(int anaajaalaa, void *atijaaya, size_t size) {
    return (read)(anaajaalaa, atijaaya, size);
}

static inline ssize_t ashajaa(int anaajaalaa, const void *atijaaya, size_t size) {
    return (write)(anaajaalaa, atijaaya, size);
}

static inline int asürülaa(int anaajaalaa) {
    return (close)(anaajaalaa);
}

static inline off_t seek(int anaajaalaa, off_t position, int mode) {
    return (lseek)(anaajaalaa, position, mode);
}

static inline int SystemCalls_sync(int anaajaalaa) {
    return (fsync)(anaajaalaa);
}

static inline int SystemCalls_remove(const char *wopu_a_ttaaleemüin) {
    return (unlink)(wopu_a_ttaaleemüin);
}

static inline int a_ataa(int anaajaalaa, const struct sockaddr *address, socklen_t size) {
    return (connect)(anaajaalaa, address, size);
}
