#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ଖୋଲନ୍ତୁ(const char *ପଥ, int ଧାରା, ...) {
    if ((ଧାରା & O_CREAT)
#ifdef O_TMPFILE
        || (ଧାରା & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, ଧାରା);
        mode_t ବିନ୍ଯାସ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(ପଥ, ଧାରା, ବିନ୍ଯାସ);
    }
    return (open)(ପଥ, ଧାରା);
}

static inline ssize_t ପଢନ୍ତୁ(int ଫାଇଲ, void *ଡାଟା, size_t ଆକାର) {
    return (read)(ଫାଇଲ, ଡାଟା, ଆକାର);
}

static inline ssize_t ଲେଖନ୍ତୁ(int ଫାଇଲ, const void *ଡାଟା, size_t ଆକାର) {
    return (write)(ଫାଇଲ, ଡାଟା, ଆକାର);
}

static inline int ବନ୍ଦ_କରନ୍ତୁ(int ଫାଇଲ) {
    return (close)(ଫାଇଲ);
}

static inline off_t seek(int ଫାଇଲ, off_t ଅବସ୍ଥାନ, int ଧାରା) {
    return (lseek)(ଫାଇଲ, ଅବସ୍ଥାନ, ଧାରା);
}

static inline int SystemCalls_sync(int ଫାଇଲ) {
    return (fsync)(ଫାଇଲ);
}

static inline int ଅପସାରଣ_କରନ୍ତୁ(const char *ପଥ) {
    return (unlink)(ପଥ);
}

static inline int ସଂଯୋଗ_କରନ୍ତୁ(int ଫାଇଲ, const struct sockaddr *address, socklen_t ଆକାର) {
    return (connect)(ଫାଇଲ, address, ଆକାର);
}
