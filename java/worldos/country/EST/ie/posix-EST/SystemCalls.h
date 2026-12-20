#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Aperter(const char *Rute, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Configurationes = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Rute, mode, Configurationes);
    }
    return (open)(Rute, mode);
}

static inline ssize_t SystemCalls_read(int Figura, void *data, size_t Grandore) {
    return (read)(Figura, data, Grandore);
}

static inline ssize_t SystemCalls_write(int Figura, const void *data, size_t Grandore) {
    return (write)(Figura, data, Grandore);
}

static inline int SystemCalls_close(int Figura) {
    return (close)(Figura);
}

static inline off_t seek(int Figura, off_t position, int mode) {
    return (lseek)(Figura, position, mode);
}

static inline int SystemCalls_sync(int Figura) {
    return (fsync)(Figura);
}

static inline int Deleter_li_file(const char *Rute) {
    return (unlink)(Rute);
}

static inline int SystemCalls_connect(int Figura, const struct sockaddr *address, socklen_t Grandore) {
    return (connect)(Figura, address, Grandore);
}
