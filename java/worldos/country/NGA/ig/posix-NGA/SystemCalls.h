#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Mepee(const char *ụzọ_ozi, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Nhaziga = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(ụzọ_ozi, mode, Nhaziga);
    }
    return (open)(ụzọ_ozi, mode);
}

static inline ssize_t Wepụta_ọzi(int Faịlụ, void *datà, size_t Ụhara) {
    return (read)(Faịlụ, datà, Ụhara);
}

static inline ssize_t Chekwaa_ozi(int Faịlụ, const void *datà, size_t Ụhara) {
    return (write)(Faịlụ, datà, Ụhara);
}

static inline int Mechie(int Faịlụ) {
    return (close)(Faịlụ);
}

static inline off_t seek(int Faịlụ, off_t position, int mode) {
    return (lseek)(Faịlụ, position, mode);
}

static inline int SystemCalls_sync(int Faịlụ) {
    return (fsync)(Faịlụ);
}

static inline int Wepụ(const char *ụzọ_ozi) {
    return (unlink)(ụzọ_ozi);
}

static inline int Banye(int Faịlụ, const struct sockaddr *address, socklen_t Ụhara) {
    return (connect)(Faịlụ, address, Ụhara);
}
