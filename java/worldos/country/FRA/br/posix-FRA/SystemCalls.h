#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Digeriñ(const char *TREUG, int Mod, ...) {
    if ((Mod & O_CREAT)
#ifdef O_TMPFILE
        || (Mod & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Arventennoù;
        va_start(Arventennoù, Mod);
        mode_t Arventennoù_2 = va_arg(Arventennoù, mode_t);
        va_end(Arventennoù);
        return (open)(TREUG, Mod, Arventennoù_2);
    }
    return (open)(TREUG, Mod);
}

static inline ssize_t Lenn(int Restr, void *data, size_t Ment) {
    return (read)(Restr, data, Ment);
}

static inline ssize_t Skrivañ(int Restr, const void *data, size_t Ment) {
    return (write)(Restr, data, Ment);
}

static inline int Serriñ(int Restr) {
    return (close)(Restr);
}

static inline off_t seek(int Restr, off_t Lec_hiadur, int Mod) {
    return (lseek)(Restr, Lec_hiadur, Mod);
}

static inline int SystemCalls_sync(int Restr) {
    return (fsync)(Restr);
}

static inline int Dilemel(const char *TREUG) {
    return (unlink)(TREUG);
}

static inline int Kennaskañ(int Restr, const struct sockaddr *address, socklen_t Ment) {
    return (connect)(Restr, address, Ment);
}
