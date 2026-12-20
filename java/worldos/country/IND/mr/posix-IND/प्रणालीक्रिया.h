#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int उघडा(const char *मार्ग, int पद्धती, ...) {
    if ((पद्धती & O_CREAT)
#ifdef O_TMPFILE
        || (पद्धती & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list बाबी;
        va_start(बाबी, पद्धती);
        mode_t संयोजना = va_arg(बाबी, mode_t);
        va_end(बाबी);
        return (open)(मार्ग, पद्धती, संयोजना);
    }
    return (open)(मार्ग, पद्धती);
}

static inline ssize_t वाचन(int फाइल, void *डेटा, size_t आकार) {
    return (read)(फाइल, डेटा, आकार);
}

static inline ssize_t लेखन(int फाइल, const void *डेटा, size_t आकार) {
    return (write)(फाइल, डेटा, आकार);
}

static inline int बंद_करा(int फाइल) {
    return (close)(फाइल);
}

static inline off_t फाइलमधीलस्थानबदला(int फाइल, off_t जागा, int पद्धती) {
    return (lseek)(फाइल, जागा, पद्धती);
}

static inline int फाइलसमक्रमितकरा(int फाइल) {
    return (fsync)(फाइल);
}

static inline int काढून_टाका(const char *मार्ग) {
    return (unlink)(मार्ग);
}

static inline int जोडा(int फाइल, const struct sockaddr *जाळ्याचा_पत्ता, socklen_t आकार) {
    return (connect)(फाइल, जाळ्याचा_पत्ता, आकार);
}
