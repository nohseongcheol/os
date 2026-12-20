#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ـبیکەرەوە(const char *گوزەر, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t ڕێکخستنەکان = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(گوزەر, mode, ڕێکخستنەکان);
    }
    return (open)(گوزەر, mode);
}

static inline ssize_t SystemCalls_read(int فایل, void *دەیتا, size_t قەبارە) {
    return (read)(فایل, دەیتا, قەبارە);
}

static inline ssize_t ڕایت_کردن(int فایل, const void *دەیتا, size_t قەبارە) {
    return (write)(فایل, دەیتا, قەبارە);
}

static inline int داخستن(int فایل) {
    return (close)(فایل);
}

static inline off_t seek(int فایل, off_t position, int mode) {
    return (lseek)(فایل, position, mode);
}

static inline int SystemCalls_sync(int فایل) {
    return (fsync)(فایل);
}

static inline int سڕینەوەی_پەڕگە(const char *گوزەر) {
    return (unlink)(گوزەر);
}

static inline int SystemCalls_connect(int فایل, const struct sockaddr *address, socklen_t قەبارە) {
    return (connect)(فایل, address, قەبارە);
}
