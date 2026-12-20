#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int खोलू(const char *पथ, int मोड, ...) {
    if ((मोड & O_CREAT)
#ifdef O_TMPFILE
        || (मोड & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list आर्गुमेंट्स;
        va_start(आर्गुमेंट्स, मोड);
        mode_t जमावट = va_arg(आर्गुमेंट्स, mode_t);
        va_end(आर्गुमेंट्स);
        return (open)(पथ, मोड, जमावट);
    }
    return (open)(पथ, मोड);
}

static inline ssize_t पढ़ू(int फाइल, void *data, size_t आकार) {
    return (read)(फाइल, data, आकार);
}

static inline ssize_t लिखू(int फाइल, const void *data, size_t आकार) {
    return (write)(फाइल, data, आकार);
}

static inline int बन्न_करू(int फाइल) {
    return (close)(फाइल);
}

static inline off_t seek(int फाइल, off_t स्थिति, int मोड) {
    return (lseek)(फाइल, स्थिति, मोड);
}

static inline int SystemCalls_sync(int फाइल) {
    return (fsync)(फाइल);
}

static inline int हटाबू(const char *पथ) {
    return (unlink)(पथ);
}

static inline int जुड़ू(int फाइल, const struct sockaddr *address, socklen_t आकार) {
    return (connect)(फाइल, address, आकार);
}
