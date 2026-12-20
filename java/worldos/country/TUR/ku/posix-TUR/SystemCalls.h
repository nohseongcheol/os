#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Veke(const char *RÊ, int Mod, ...) {
    if ((Mod & O_CREAT)
#ifdef O_TMPFILE
        || (Mod & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Mod);
        mode_t Vebijêrk = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(RÊ, Mod, Vebijêrk);
    }
    return (open)(RÊ, Mod);
}

static inline ssize_t Bixwîne(int Pel, void *data, size_t Mezinahî) {
    return (read)(Pel, data, Mezinahî);
}

static inline ssize_t Binivîse(int Pel, const void *data, size_t Mezinahî) {
    return (write)(Pel, data, Mezinahî);
}

static inline int Bigire(int Pel) {
    return (close)(Pel);
}

static inline off_t seek(int Pel, off_t Cih, int Mod) {
    return (lseek)(Pel, Cih, Mod);
}

static inline int SystemCalls_sync(int Pel) {
    return (fsync)(Pel);
}

static inline int Rake(const char *RÊ) {
    return (unlink)(RÊ);
}

static inline int Girêbide(int Pel, const struct sockaddr *address, socklen_t Mezinahî) {
    return (connect)(Pel, address, Mezinahî);
}
