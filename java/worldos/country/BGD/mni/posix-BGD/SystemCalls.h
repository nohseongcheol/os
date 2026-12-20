#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *path, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t ꯁꯦꯝꯐꯝ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, ꯁꯦꯝꯐꯝ);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ, void *data, size_t ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ) {
    return (read)(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ, data, ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ);
}

static inline ssize_t SystemCalls_write(int ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ, const void *data, size_t ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ) {
    return (write)(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ, data, ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ);
}

static inline int SystemCalls_close(int ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ) {
    return (close)(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ);
}

static inline off_t seek(int ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ, off_t position, int mode) {
    return (lseek)(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ, position, mode);
}

static inline int SystemCalls_sync(int ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ) {
    return (fsync)(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ);
}

static inline int ꯐꯥꯏꯜ_ꯀꯛꯊꯠꯂꯨ(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ, const struct sockaddr *address, socklen_t ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ) {
    return (connect)(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ, address, ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ);
}
