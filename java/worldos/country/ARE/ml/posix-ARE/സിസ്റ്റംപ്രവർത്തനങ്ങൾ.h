#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int തുറക്കുക(const char *വഴി, int രീതി, ...) {
    if ((രീതി & O_CREAT)
#ifdef O_TMPFILE
        || (രീതി & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list നിർദേശത്തിന്റെ_ആർഗ്യുമെന്റുകൾ;
        va_start(നിർദേശത്തിന്റെ_ആർഗ്യുമെന്റുകൾ, രീതി);
        mode_t സജ്ജീകരണം = va_arg(നിർദേശത്തിന്റെ_ആർഗ്യുമെന്റുകൾ, mode_t);
        va_end(നിർദേശത്തിന്റെ_ആർഗ്യുമെന്റുകൾ);
        return (open)(വഴി, രീതി, സജ്ജീകരണം);
    }
    return (open)(വഴി, രീതി);
}

static inline ssize_t വായന(int ഫയല്, void *ഡാറ്റാ, size_t വലിപ്പം) {
    return (read)(ഫയല്, ഡാറ്റാ, വലിപ്പം);
}

static inline ssize_t എഴുത്തു്(int ഫയല്, const void *ഡാറ്റാ, size_t വലിപ്പം) {
    return (write)(ഫയല്, ഡാറ്റാ, വലിപ്പം);
}

static inline int അടയ്ക്കു(int ഫയല്) {
    return (close)(ഫയല്);
}

static inline off_t ഫയൽസ്ഥാനംമാറ്റുക(int ഫയല്, off_t സ്ഥാനം, int രീതി) {
    return (lseek)(ഫയല്, സ്ഥാനം, രീതി);
}

static inline int ഫയൽസമന്വയിപ്പിക്കുക(int ഫയല്) {
    return (fsync)(ഫയല്);
}

static inline int നീക്കം_ചെയ്യുക(const char *വഴി) {
    return (unlink)(വഴി);
}

static inline int കണക്ടു്_ചെയ്യുക(int ഫയല്, const struct sockaddr *ശൃംഖലാവിലാസം, socklen_t വലിപ്പം) {
    return (connect)(ഫയല്, ശൃംഖലാവിലാസം, വലിപ്പം);
}
