#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int खोलें(const char *पथ, int विधि, ...) {
    if ((विधि & O_CREAT)
#ifdef O_TMPFILE
        || (विधि & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list तर्क;
        va_start(तर्क, विधि);
        mode_t विन्यास = va_arg(तर्क, mode_t);
        va_end(तर्क);
        return (open)(पथ, विधि, विन्यास);
    }
    return (open)(पथ, विधि);
}

static inline ssize_t पढ़ें(int संचिका, void *आँकड़े, size_t आकार) {
    return (read)(संचिका, आँकड़े, आकार);
}

static inline ssize_t लिखें(int संचिका, const void *आँकड़े, size_t आकार) {
    return (write)(संचिका, आँकड़े, आकार);
}

static inline int बंदकरें(int संचिका) {
    return (close)(संचिका);
}

static inline off_t स्थानबदलें(int संचिका, off_t स्थान, int विधि) {
    return (lseek)(संचिका, स्थान, विधि);
}

static inline int समक्रमण(int संचिका) {
    return (fsync)(संचिका);
}

static inline int हटाएँ(const char *पथ) {
    return (unlink)(पथ);
}

static inline int जोड़ना(int संचिका, const struct sockaddr *पता, socklen_t आकार) {
    return (connect)(संचिका, पता, आकार);
}
