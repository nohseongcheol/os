#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int খোলো(const char *পথ, int মোড, ...) {
    if ((মোড & O_CREAT)
#ifdef O_TMPFILE
        || (মোড & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, মোড);
        mode_t বৈশিষ্ট্য = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(পথ, মোড, বৈশিষ্ট্য);
    }
    return (open)(পথ, মোড);
}

static inline ssize_t পড়া(int নথিপত্ৰ, void *ডাটা, size_t মাপ) {
    return (read)(নথিপত্ৰ, ডাটা, মাপ);
}

static inline ssize_t লিখা(int নথিপত্ৰ, const void *ডাটা, size_t মাপ) {
    return (write)(নথিপত্ৰ, ডাটা, মাপ);
}

static inline int বন্ধ_কৰক(int নথিপত্ৰ) {
    return (close)(নথিপত্ৰ);
}

static inline off_t seek(int নথিপত্ৰ, off_t অৱস্থান, int মোড) {
    return (lseek)(নথিপত্ৰ, অৱস্থান, মোড);
}

static inline int SystemCalls_sync(int নথিপত্ৰ) {
    return (fsync)(নথিপত্ৰ);
}

static inline int আঁতৰাওঁক(const char *পথ) {
    return (unlink)(পথ);
}

static inline int সংযোগ_স্থাপনা(int নথিপত্ৰ, const struct sockaddr *address, socklen_t মাপ) {
    return (connect)(নথিপত্ৰ, address, মাপ);
}
