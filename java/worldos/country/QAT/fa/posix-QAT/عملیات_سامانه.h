#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int باز_کردن(const char *مسیر, int حالت, ...) {
    if ((حالت & O_CREAT)
#ifdef O_TMPFILE
        || (حالت & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list نشانوندها;
        va_start(نشانوندها, حالت);
        mode_t تنظیمات = va_arg(نشانوندها, mode_t);
        va_end(نشانوندها);
        return (open)(مسیر, حالت, تنظیمات);
    }
    return (open)(مسیر, حالت);
}

static inline ssize_t خواندن(int پرونده, void *داده_ها, size_t اندازه) {
    return (read)(پرونده, داده_ها, اندازه);
}

static inline ssize_t نوشتن(int پرونده, const void *داده_ها, size_t اندازه) {
    return (write)(پرونده, داده_ها, اندازه);
}

static inline int بستن(int پرونده) {
    return (close)(پرونده);
}

static inline off_t تنظیم_موقعیت_پرونده(int پرونده, off_t موقعیت_در_پرونده, int حالت) {
    return (lseek)(پرونده, موقعیت_در_پرونده, حالت);
}

static inline int همگام_سازی_پرونده(int پرونده) {
    return (fsync)(پرونده);
}

static inline int حذف(const char *مسیر) {
    return (unlink)(مسیر);
}

static inline int اتصال(int پرونده, const struct sockaddr *نشانی_شبکه, socklen_t اندازه) {
    return (connect)(پرونده, نشانی_شبکه, اندازه);
}
