#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Ṣi(const char *ọ̀nà, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Àwọn_ààtò = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(ọ̀nà, mode, Àwọn_ààtò);
    }
    return (open)(ọ̀nà, mode);
}

static inline ssize_t Kàá(int Fáìlì, void *détà, size_t Ìwọ̀n) {
    return (read)(Fáìlì, détà, Ìwọ̀n);
}

static inline ssize_t Kọ(int Fáìlì, const void *détà, size_t Ìwọ̀n) {
    return (write)(Fáìlì, détà, Ìwọ̀n);
}

static inline int Ti(int Fáìlì) {
    return (close)(Fáìlì);
}

static inline off_t seek(int Fáìlì, off_t position, int mode) {
    return (lseek)(Fáìlì, position, mode);
}

static inline int SystemCalls_sync(int Fáìlì) {
    return (fsync)(Fáìlì);
}

static inline int Yọkúrò(const char *ọ̀nà) {
    return (unlink)(ọ̀nà);
}

static inline int Darapọ̀(int Fáìlì, const struct sockaddr *address, socklen_t Ìwọ̀n) {
    return (connect)(Fáìlì, address, Ìwọ̀n);
}
