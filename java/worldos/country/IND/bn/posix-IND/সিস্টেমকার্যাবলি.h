#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int খুলুন(const char *পথ_2, int মোড, ...) {
    if ((মোড & O_CREAT)
#ifdef O_TMPFILE
        || (মোড & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list আর্গুমেন্ট_তালিকা;
        va_start(আর্গুমেন্ট_তালিকা, মোড);
        mode_t সেটিংস = va_arg(আর্গুমেন্ট_তালিকা, mode_t);
        va_end(আর্গুমেন্ট_তালিকা);
        return (open)(পথ_2, মোড, সেটিংস);
    }
    return (open)(পথ_2, মোড);
}

static inline ssize_t পড়া(int নথির_নাম, void *বাইটতথ্য, size_t আকার) {
    return (read)(নথির_নাম, বাইটতথ্য, আকার);
}

static inline ssize_t লেখা(int নথির_নাম, const void *বাইটতথ্য, size_t আকার) {
    return (write)(নথির_নাম, বাইটতথ্য, আকার);
}

static inline int বন্ধ_করুন(int নথির_নাম) {
    return (close)(নথির_নাম);
}

static inline off_t ফাইলেরঅবস্থানবদলান(int নথির_নাম, off_t অবস্থান, int মোড) {
    return (lseek)(নথির_নাম, অবস্থান, মোড);
}

static inline int ফাইলসমলয়করুন(int নথির_নাম) {
    return (fsync)(নথির_নাম);
}

static inline int মুছে_ফেলুন(const char *পথ_2) {
    return (unlink)(পথ_2);
}

static inline int সংযোগ_স্থাপনা(int নথির_নাম, const struct sockaddr *নেটওয়ার্কঠিকানা, socklen_t আকার) {
    return (connect)(নথির_নাম, নেটওয়ার্কঠিকানা, আকার);
}
