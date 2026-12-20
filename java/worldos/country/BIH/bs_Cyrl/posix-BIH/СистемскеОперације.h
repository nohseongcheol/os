#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int СистемскеОперације_open(const char *пут, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Подешавања = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(пут, mode, Подешавања);
    }
    return (open)(пут, mode);
}

static inline ssize_t прочитајБајтове(int фајл, void *подаци, size_t size) {
    return (read)(фајл, подаци, size);
}

static inline ssize_t упишиБајтове(int фајл, const void *подаци, size_t size) {
    return (write)(фајл, подаци, size);
}

static inline int затворити(int фајл) {
    return (close)(фајл);
}

static inline off_t поставиПоложајУДатотеци(int фајл, off_t position, int mode) {
    return (lseek)(фајл, position, mode);
}

static inline int синхронизирајДатотеку(int фајл) {
    return (fsync)(фајл);
}

static inline int СистемскеОперације_remove(const char *пут) {
    return (unlink)(пут);
}

static inline int повезати(int фајл, const struct sockaddr *address, socklen_t size) {
    return (connect)(фајл, address, size);
}
