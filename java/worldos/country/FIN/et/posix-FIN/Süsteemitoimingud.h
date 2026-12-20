#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Ava(const char *RADA, int Režiim, ...) {
    if ((Režiim & O_CREAT)
#ifdef O_TMPFILE
        || (Režiim & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Argumendid;
        va_start(Argumendid, Režiim);
        mode_t Seaded = va_arg(Argumendid, mode_t);
        va_end(Argumendid);
        return (open)(RADA, Režiim, Seaded);
    }
    return (open)(RADA, Režiim);
}

static inline ssize_t Lugemine(int Fail, void *andmed, size_t Suurus) {
    return (read)(Fail, andmed, Suurus);
}

static inline ssize_t Kirjutamine(int Fail, const void *andmed, size_t Suurus) {
    return (write)(Fail, andmed, Suurus);
}

static inline int Suletud(int Fail) {
    return (close)(Fail);
}

static inline off_t määraFailiasukoht(int Fail, off_t Asukoht, int Režiim) {
    return (lseek)(Fail, Asukoht, Režiim);
}

static inline int sünkrooniFail(int Fail) {
    return (fsync)(Fail);
}

static inline int Eemalda(const char *RADA) {
    return (unlink)(RADA);
}

static inline int Ühendu(int Fail, const struct sockaddr *võrguaadress, socklen_t Suurus) {
    return (connect)(Fail, võrguaadress, Suurus);
}
