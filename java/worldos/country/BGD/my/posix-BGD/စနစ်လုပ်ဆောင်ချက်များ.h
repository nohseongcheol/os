#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ဖိုင်ဖွင့်ရန်(const char *ဖိုင်လမ်းကြောင်း, int M_သုံမည့်ပုံစံ, ...) {
    if ((M_သုံမည့်ပုံစံ & O_CREAT)
#ifdef O_TMPFILE
        || (M_သုံမည့်ပုံစံ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list အမိန့်အတွက်တန်ဖိုးများ;
        va_start(အမိန့်အတွက်တန်ဖိုးများ, M_သုံမည့်ပုံစံ);
        mode_t သတ်မှတ်ချက်များ = va_arg(အမိန့်အတွက်တန်ဖိုးများ, mode_t);
        va_end(အမိန့်အတွက်တန်ဖိုးများ);
        return (open)(ဖိုင်လမ်းကြောင်း, M_သုံမည့်ပုံစံ, သတ်မှတ်ချက်များ);
    }
    return (open)(ဖိုင်လမ်းကြောင်း, M_သုံမည့်ပုံစံ);
}

static inline ssize_t ဘိုက်များဖတ်ရန်(int ဖိုင်, void *ဘိုက်ဒေတာ, size_t အရွယ်အစား) {
    return (read)(ဖိုင်, ဘိုက်ဒေတာ, အရွယ်အစား);
}

static inline ssize_t ဘိုက်များရေးရန်(int ဖိုင်, const void *ဘိုက်ဒေတာ, size_t အရွယ်အစား) {
    return (write)(ဖိုင်, ဘိုက်ဒေတာ, အရွယ်အစား);
}

static inline int ဖိုင်ပိတ်ရန်(int ဖိုင်) {
    return (close)(ဖိုင်);
}

static inline off_t ဖိုင်တွင်းနေရာရွှေ့ရန်(int ဖိုင်, off_t ဖိုင်တွင်းနေရာ, int M_သုံမည့်ပုံစံ) {
    return (lseek)(ဖိုင်, ဖိုင်တွင်းနေရာ, M_သုံမည့်ပုံစံ);
}

static inline int ဖိုင်ဒေတာကိုစက်တွင်သိမ်းရန်(int ဖိုင်) {
    return (fsync)(ဖိုင်);
}

static inline int ဖိုင်ကိုဖျက်ပါ(const char *ဖိုင်လမ်းကြောင်း) {
    return (unlink)(ဖိုင်လမ်းကြောင်း);
}

static inline int ကွန်ရက်ချိတ်ဆက်ရန်(int ဖိုင်, const struct sockaddr *ကွန်ရက်လိပ်စာ, socklen_t အရွယ်အစား) {
    return (connect)(ဖိုင်, ကွန်ရက်လိပ်စာ, အရွယ်အစား);
}
