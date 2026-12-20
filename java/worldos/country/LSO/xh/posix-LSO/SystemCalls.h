#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Vula(const char *INDLELA, int Imowudi, ...) {
    if ((Imowudi & O_CREAT)
#ifdef O_TMPFILE
        || (Imowudi & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, Imowudi);
        mode_t Imimiselo = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(INDLELA, Imowudi, Imimiselo);
    }
    return (open)(INDLELA, Imowudi);
}

static inline ssize_t Funda(int iFayili, void *iingcombolo, size_t Ubukhulu) {
    return (read)(iFayili, iingcombolo, Ubukhulu);
}

static inline ssize_t Bhala(int iFayili, const void *iingcombolo, size_t Ubukhulu) {
    return (write)(iFayili, iingcombolo, Ubukhulu);
}

static inline int Vala(int iFayili) {
    return (close)(iFayili);
}

static inline off_t seek(int iFayili, off_t position, int Imowudi) {
    return (lseek)(iFayili, position, Imowudi);
}

static inline int SystemCalls_sync(int iFayili) {
    return (fsync)(iFayili);
}

static inline int Susa(const char *INDLELA) {
    return (unlink)(INDLELA);
}

static inline int Nxulumanisa(int iFayili, const struct sockaddr *address, socklen_t Ubukhulu) {
    return (connect)(iFayili, address, Ubukhulu);
}
