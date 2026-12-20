#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int OperazzjonijietTasSistema_open(const char *mogħdija, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Konfigurazzjoni = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(mogħdija, mode, Konfigurazzjoni);
    }
    return (open)(mogħdija, mode);
}

static inline ssize_t aqraBytes(int fajl, void *data, size_t Daqs) {
    return (read)(fajl, data, Daqs);
}

static inline ssize_t iktebBytes(int fajl, const void *data, size_t Daqs) {
    return (write)(fajl, data, Daqs);
}

static inline int OperazzjonijietTasSistema_close(int fajl) {
    return (close)(fajl);
}

static inline off_t issettjaPożizzjoniFilFajl(int fajl, off_t position, int mode) {
    return (lseek)(fajl, position, mode);
}

static inline int issinkronizzaFajl(int fajl) {
    return (fsync)(fajl);
}

static inline int Ħassar_il_fajl(const char *mogħdija) {
    return (unlink)(mogħdija);
}

static inline int OperazzjonijietTasSistema_connect(int fajl, const struct sockaddr *address, socklen_t Daqs) {
    return (connect)(fajl, address, Daqs);
}
