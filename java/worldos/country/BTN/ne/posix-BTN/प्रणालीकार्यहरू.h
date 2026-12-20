#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int खोल्नुहोस्(const char *मार्ग, int मोड, ...) {
    if ((मोड & O_CREAT)
#ifdef O_TMPFILE
        || (मोड & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list तर्क;
        va_start(तर्क, मोड);
        mode_t सेटिङ = va_arg(तर्क, mode_t);
        va_end(तर्क);
        return (open)(मार्ग, मोड, सेटिङ);
    }
    return (open)(मार्ग, मोड);
}

static inline ssize_t पढनुहोस्(int फाइल, void *लगत, size_t आकार) {
    return (read)(फाइल, लगत, आकार);
}

static inline ssize_t लेख्नुहोस्(int फाइल, const void *लगत, size_t आकार) {
    return (write)(फाइल, लगत, आकार);
}

static inline int बन्दगर्नुहोस्(int फाइल) {
    return (close)(फाइल);
}

static inline off_t फाइलकोस्थानबदल्नुहोस्(int फाइल, off_t स्थिति, int मोड) {
    return (lseek)(फाइल, स्थिति, मोड);
}

static inline int फाइलसमक्रमणगर्नुहोस्(int फाइल) {
    return (fsync)(फाइल);
}

static inline int हटाउने(const char *मार्ग) {
    return (unlink)(मार्ग);
}

static inline int जडान(int फाइल, const struct sockaddr *सञ्जाल_ठेगाना, socklen_t आकार) {
    return (connect)(फाइल, सञ्जाल_ठेगाना, आकार);
}
