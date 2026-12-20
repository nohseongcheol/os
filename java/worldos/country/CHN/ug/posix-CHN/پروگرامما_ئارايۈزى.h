#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ئاچ(const char *يول, int ھالىتى, ...) {
    if ((ھالىتى & O_CREAT)
#ifdef O_TMPFILE
        || (ھالىتى & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list ئۆزگەرگۈچىلەر;
        va_start(ئۆزگەرگۈچىلەر, ھالىتى);
        mode_t تەڭشەكلەر = va_arg(ئۆزگەرگۈچىلەر, mode_t);
        va_end(ئۆزگەرگۈچىلەر);
        return (open)(يول, ھالىتى, تەڭشەكلەر);
    }
    return (open)(يول, ھالىتى);
}

static inline ssize_t ئوقۇ(int ھۆججەت, void *مەلۇمات, size_t چوڭلۇقى) {
    return (read)(ھۆججەت, مەلۇمات, چوڭلۇقى);
}

static inline ssize_t ياز(int ھۆججەت, const void *مەلۇمات, size_t چوڭلۇقى) {
    return (write)(ھۆججەت, مەلۇمات, چوڭلۇقى);
}

static inline int ياپ(int ھۆججەت) {
    return (close)(ھۆججەت);
}

static inline off_t ھۆججەتتىكى_ئورۇننى_يۆتكە(int ھۆججەت, off_t ئورۇن, int ھالىتى) {
    return (lseek)(ھۆججەت, ئورۇن, ھالىتى);
}

static inline int يېزىشنى_دىسكىغا_مۇقىملاشتۇر(int ھۆججەت) {
    return (fsync)(ھۆججەت);
}

static inline int چىقىرىۋەت(const char *يول) {
    return (unlink)(يول);
}

static inline int ئۇلا(int ھۆججەت, const struct sockaddr *تور_ئادرېسى, socklen_t چوڭلۇقى) {
    return (connect)(ھۆججەت, تور_ئادرېسى, چوڭلۇقى);
}
