#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int پرانيستل(const char *يونلور, int اکر, ...) {
    if ((اکر & O_CREAT)
#ifdef O_TMPFILE
        || (اکر & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list د_پروګرام_ارګومېنټونه;
        va_start(د_پروګرام_ارګومېنټونه, اکر);
        mode_t امستنې = va_arg(د_پروګرام_ارګومېنټونه, mode_t);
        va_end(د_پروګرام_ارګومېنټونه);
        return (open)(يونلور, اکر, امستنې);
    }
    return (open)(يونلور, اکر);
}

static inline ssize_t لوستل(int دوتنه, void *اومتوک, size_t کچ) {
    return (read)(دوتنه, اومتوک, کچ);
}

static inline ssize_t لوستل_2(int دوتنه, const void *اومتوک, size_t کچ) {
    return (write)(دوتنه, اومتوک, کچ);
}

static inline int بندول(int دوتنه) {
    return (close)(دوتنه);
}

static inline off_t په_دوتنه_کې_ځای_بدل_کړه(int دوتنه, off_t ځای, int اکر) {
    return (lseek)(دوتنه, ځای, اکر);
}

static inline int لیکنه_په_ډیسک_کې_خوندي_کړه(int دوتنه) {
    return (fsync)(دوتنه);
}

static inline int ړنګول(const char *يونلور) {
    return (unlink)(يونلور);
}

static inline int نښلېدل(int دوتنه, const struct sockaddr *د_شبکې_پته, socklen_t کچ) {
    return (connect)(دوتنه, د_شبکې_پته, کچ);
}
