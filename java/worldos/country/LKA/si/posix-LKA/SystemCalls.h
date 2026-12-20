#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int විවෘත_කරන්න(const char *මාර්_ගය, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list විස්තාරක;
        va_start(විස්තාරක, mode);
        mode_t සැකසුම් = va_arg(විස්තාරක, mode_t);
        va_end(විස්තාරක);
        return (open)(මාර්_ගය, mode, සැකසුම්);
    }
    return (open)(මාර්_ගය, mode);
}

static inline ssize_t කියවීම(int ගොනු, void *දත්ත, size_t ප්_රමාණය) {
    return (read)(ගොනු, දත්ත, ප්_රමාණය);
}

static inline ssize_t ලිවීම(int ගොනු, const void *දත්ත, size_t ප්_රමාණය) {
    return (write)(ගොනු, දත්ත, ප්_රමාණය);
}

static inline int වසන්න(int ගොනු) {
    return (close)(ගොනු);
}

static inline off_t seek(int ගොනු, off_t පිහිටීම, int mode) {
    return (lseek)(ගොනු, පිහිටීම, mode);
}

static inline int SystemCalls_sync(int ගොනු) {
    return (fsync)(ගොනු);
}

static inline int ඉවත්_කරන්න(const char *මාර්_ගය) {
    return (unlink)(මාර්_ගය);
}

static inline int සම්බන්ද_වන්න(int ගොනු, const struct sockaddr *address, socklen_t ප්_රමාණය) {
    return (connect)(ගොනු, address, ප්_රමාණය);
}
