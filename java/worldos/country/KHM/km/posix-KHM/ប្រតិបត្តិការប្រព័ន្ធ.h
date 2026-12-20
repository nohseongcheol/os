#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int បើក(const char *ផ្លូវ, int របៀប, ...) {
    if ((របៀប & O_CREAT)
#ifdef O_TMPFILE
        || (របៀប & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list អាគុយម៉ង់;
        va_start(អាគុយម៉ង់, របៀប);
        mode_t ការកំណត់ = va_arg(អាគុយម៉ង់, mode_t);
        va_end(អាគុយម៉ង់);
        return (open)(ផ្លូវ, របៀប, ការកំណត់);
    }
    return (open)(ផ្លូវ, របៀប);
}

static inline ssize_t អាន(int ឯកសារ, void *ទិន្នន័យ, size_t ទំហំ) {
    return (read)(ឯកសារ, ទិន្នន័យ, ទំហំ);
}

static inline ssize_t សរសេរ(int ឯកសារ, const void *ទិន្នន័យ, size_t ទំហំ) {
    return (write)(ឯកសារ, ទិន្នន័យ, ទំហំ);
}

static inline int បិទ(int ឯកសារ) {
    return (close)(ឯកសារ);
}

static inline off_t ផ្លាស់ទីក្នុងឯកសារ(int ឯកសារ, off_t ទីតាំងក្នុងឯកសារ, int របៀប) {
    return (lseek)(ឯកសារ, ទីតាំងក្នុងឯកសារ, របៀប);
}

static inline int ធ្វើសមកាលកម្មឯកសារ(int ឯកសារ) {
    return (fsync)(ឯកសារ);
}

static inline int យកចេញ(const char *ផ្លូវ) {
    return (unlink)(ផ្លូវ);
}

static inline int ភ្ជាប់(int ឯកសារ, const struct sockaddr *អាសយដ្ឋានបណ្ដាញ, socklen_t ទំហំ) {
    return (connect)(ឯកសារ, អាសយដ្ឋានបណ្ដាញ, ទំហំ);
}
