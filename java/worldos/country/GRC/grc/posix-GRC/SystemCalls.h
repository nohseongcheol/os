#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Τὰ_περιόντα = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, Τὰ_περιόντα);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Ἀρχεῖον, void *data, size_t Μέγεθος) {
    return (read)(Ἀρχεῖον, data, Μέγεθος);
}

static inline ssize_t SystemCalls_write(int Ἀρχεῖον, const void *data, size_t Μέγεθος) {
    return (write)(Ἀρχεῖον, data, Μέγεθος);
}

static inline int SystemCalls_close(int Ἀρχεῖον) {
    return (close)(Ἀρχεῖον);
}

static inline off_t seek(int Ἀρχεῖον, off_t position, int mode) {
    return (lseek)(Ἀρχεῖον, position, mode);
}

static inline int SystemCalls_sync(int Ἀρχεῖον) {
    return (fsync)(Ἀρχεῖον);
}

static inline int Διαγράφειν_ἀρχεῖον(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Ἀρχεῖον, const struct sockaddr *address, socklen_t Μέγεθος) {
    return (connect)(Ἀρχεῖον, address, Μέγεθος);
}
