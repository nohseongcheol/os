#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ཁ_ཕྱེ(const char *འགྲུལ_ལམ, int ཐབས_ལམ, ...) {
    if ((ཐབས_ལམ & O_CREAT)
#ifdef O_TMPFILE
        || (ཐབས_ལམ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, ཐབས_ལམ);
        mode_t གཞི_སྒྲིག_ཚུ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(འགྲུལ_ལམ, ཐབས_ལམ, གཞི_སྒྲིག_ཚུ);
    }
    return (open)(འགྲུལ_ལམ, ཐབས_ལམ);
}

static inline ssize_t ལྷག(int ཡིག_སྣོད, void *data, size_t ཚད) {
    return (read)(ཡིག_སྣོད, data, ཚད);
}

static inline ssize_t བྲིས(int ཡིག_སྣོད, const void *data, size_t ཚད) {
    return (write)(ཡིག_སྣོད, data, ཚད);
}

static inline int ཁ_བསྡམས(int ཡིག_སྣོད) {
    return (close)(ཡིག_སྣོད);
}

static inline off_t seek(int ཡིག_སྣོད, off_t གནས_ས, int ཐབས_ལམ) {
    return (lseek)(ཡིག_སྣོད, གནས_ས, ཐབས_ལམ);
}

static inline int SystemCalls_sync(int ཡིག_སྣོད) {
    return (fsync)(ཡིག_སྣོད);
}

static inline int རྩ_བསྐྲད_གཏང(const char *འགྲུལ_ལམ) {
    return (unlink)(འགྲུལ_ལམ);
}

static inline int མཐུད(int ཡིག_སྣོད, const struct sockaddr *address, socklen_t ཚད) {
    return (connect)(ཡིག_སྣོད, address, ཚད);
}
