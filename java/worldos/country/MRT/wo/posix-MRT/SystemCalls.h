#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *Yoonu_jëmale, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t Jekkal_yi = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(Yoonu_jëmale, mode, Jekkal_yi);
    }
    return (open)(Yoonu_jëmale, mode);
}

static inline ssize_t SystemCalls_read(int bara_denc, void *mbir, size_t Dayoo) {
    return (read)(bara_denc, mbir, Dayoo);
}

static inline ssize_t biir(int bara_denc, const void *mbir, size_t Dayoo) {
    return (write)(bara_denc, mbir, Dayoo);
}

static inline int SystemCalls_close(int bara_denc) {
    return (close)(bara_denc);
}

static inline off_t seek(int bara_denc, off_t position, int mode) {
    return (lseek)(bara_denc, position, mode);
}

static inline int SystemCalls_sync(int bara_denc) {
    return (fsync)(bara_denc);
}

static inline int Far_bii_dencukaay(const char *Yoonu_jëmale) {
    return (unlink)(Yoonu_jëmale);
}

static inline int SystemCalls_connect(int bara_denc, const struct sockaddr *address, socklen_t Dayoo) {
    return (connect)(bara_denc, address, Dayoo);
}
