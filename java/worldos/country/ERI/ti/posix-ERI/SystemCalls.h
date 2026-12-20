#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *መገዲ, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t ምምዕርራያት = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(መገዲ, mode, ምምዕርራያት);
    }
    return (open)(መገዲ, mode);
}

static inline ssize_t SystemCalls_read(int ፋይል, void *ሓበሬታ, size_t መጠን) {
    return (read)(ፋይል, ሓበሬታ, መጠን);
}

static inline ssize_t ጸሓፍ(int ፋይል, const void *ሓበሬታ, size_t መጠን) {
    return (write)(ፋይል, ሓበሬታ, መጠን);
}

static inline int ዕጸው(int ፋይል) {
    return (close)(ፋይል);
}

static inline off_t seek(int ፋይል, off_t position, int mode) {
    return (lseek)(ፋይል, position, mode);
}

static inline int SystemCalls_sync(int ፋይል) {
    return (fsync)(ፋይል);
}

static inline int ፋይል_ሰርዝ(const char *መገዲ) {
    return (unlink)(መገዲ);
}

static inline int SystemCalls_connect(int ፋይል, const struct sockaddr *address, socklen_t መጠን) {
    return (connect)(ፋይል, address, መጠን);
}
