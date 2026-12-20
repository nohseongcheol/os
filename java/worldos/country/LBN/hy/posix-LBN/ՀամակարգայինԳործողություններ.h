#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Բաց(const char *Ճանապարհ, int Ռեժիմ, ...) {
    if ((Ռեժիմ & O_CREAT)
#ifdef O_TMPFILE
        || (Ռեժիմ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list հրամանի_փաստարկներ;
        va_start(հրամանի_փաստարկներ, Ռեժիմ);
        mode_t Նախընտրանքներ = va_arg(հրամանի_փաստարկներ, mode_t);
        va_end(հրամանի_փաստարկներ);
        return (open)(Ճանապարհ, Ռեժիմ, Նախընտրանքներ);
    }
    return (open)(Ճանապարհ, Ռեժիմ);
}

static inline ssize_t Ընթերցում(int Ֆայլ, void *տվյալ, size_t Չափս) {
    return (read)(Ֆայլ, տվյալ, Չափս);
}

static inline ssize_t Գրել(int Ֆայլ, const void *տվյալ, size_t Չափս) {
    return (write)(Ֆայլ, տվյալ, Չափս);
}

static inline int Փակ(int Ֆայլ) {
    return (close)(Ֆայլ);
}

static inline off_t սահմանելՖայլիԴիրքը(int Ֆայլ, off_t Դիրք, int Ռեժիմ) {
    return (lseek)(Ֆայլ, Դիրք, Ռեժիմ);
}

static inline int համաժամացնելՖայլը(int Ֆայլ) {
    return (fsync)(Ֆայլ);
}

static inline int Հեռացնել(const char *Ճանապարհ) {
    return (unlink)(Ճանապարհ);
}

static inline int Միացնել(int Ֆայլ, const struct sockaddr *ցանցի_հասցե, socklen_t Չափս) {
    return (connect)(Ֆայլ, ցանցի_հասցե, Չափս);
}
