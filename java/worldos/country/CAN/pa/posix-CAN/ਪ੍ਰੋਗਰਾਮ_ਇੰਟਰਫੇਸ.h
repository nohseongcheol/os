#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ਖੋਲ੍ਹੋ(const char *ਮਾਰਗ, int ਮੋਡ, ...) {
    if ((ਮੋਡ & O_CREAT)
#ifdef O_TMPFILE
        || (ਮੋਡ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list ਆਰਗੂਮੈਂਟ;
        va_start(ਆਰਗੂਮੈਂਟ, ਮੋਡ);
        mode_t ਸੈਟਿੰਗ = va_arg(ਆਰਗੂਮੈਂਟ, mode_t);
        va_end(ਆਰਗੂਮੈਂਟ);
        return (open)(ਮਾਰਗ, ਮੋਡ, ਸੈਟਿੰਗ);
    }
    return (open)(ਮਾਰਗ, ਮੋਡ);
}

static inline ssize_t ਪੜ੍ਹਨ(int ਫਾਇਲ, void *ਸਮੱਗਰੀ, size_t ਆਕਾਰ) {
    return (read)(ਫਾਇਲ, ਸਮੱਗਰੀ, ਆਕਾਰ);
}

static inline ssize_t ਲਿਖਣ(int ਫਾਇਲ, const void *ਸਮੱਗਰੀ, size_t ਆਕਾਰ) {
    return (write)(ਫਾਇਲ, ਸਮੱਗਰੀ, ਆਕਾਰ);
}

static inline int ਬੰਦ_ਕਰੋ(int ਫਾਇਲ) {
    return (close)(ਫਾਇਲ);
}

static inline off_t ਫਾਈਲ_ਦੀ_ਸਥਿਤੀ_ਬਦਲੋ(int ਫਾਇਲ, off_t ਸਥਿਤੀ, int ਮੋਡ) {
    return (lseek)(ਫਾਇਲ, ਸਥਿਤੀ, ਮੋਡ);
}

static inline int ਲਿਖਤ_ਡਿਸਕ_ਉੱਤੇ_ਸੰਭਾਲੋ(int ਫਾਇਲ) {
    return (fsync)(ਫਾਇਲ);
}

static inline int ਹਟਾਓ(const char *ਮਾਰਗ) {
    return (unlink)(ਮਾਰਗ);
}

static inline int ਕੁਨੈਕਸ਼ਨ_ਕਰੋ(int ਫਾਇਲ, const struct sockaddr *ਨੈੱਟਵਰਕ_ਪਤਾ, socklen_t ਆਕਾਰ) {
    return (connect)(ਫਾਇਲ, ਨੈੱਟਵਰਕ_ਪਤਾ, ਆਕਾਰ);
}
