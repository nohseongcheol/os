#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int SystemCalls_open(const char *ᎠᏍᏓᏩᏛᏍᏗ, int mode, ...) {
    if ((mode & O_CREAT)
#ifdef O_TMPFILE
        || (mode & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list arguments;
        va_start(arguments, mode);
        mode_t ᏕᎦᎧᎲᎢ = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(ᎠᏍᏓᏩᏛᏍᏗ, mode, ᏕᎦᎧᎲᎢ);
    }
    return (open)(ᎠᏍᏓᏩᏛᏍᏗ, mode);
}

static inline ssize_t SystemCalls_read(int ᎠᏍᏆᏂᎪᏙᏗ, void *ᎦᏟᏌᏅᎯ, size_t ᎢᎩᏓ) {
    return (read)(ᎠᏍᏆᏂᎪᏙᏗ, ᎦᏟᏌᏅᎯ, ᎢᎩᏓ);
}

static inline ssize_t ᎪᏪᎶᏗ(int ᎠᏍᏆᏂᎪᏙᏗ, const void *ᎦᏟᏌᏅᎯ, size_t ᎢᎩᏓ) {
    return (write)(ᎠᏍᏆᏂᎪᏙᏗ, ᎦᏟᏌᏅᎯ, ᎢᎩᏓ);
}

static inline int ᎯᏍᏚᎲᎦ(int ᎠᏍᏆᏂᎪᏙᏗ) {
    return (close)(ᎠᏍᏆᏂᎪᏙᏗ);
}

static inline off_t seek(int ᎠᏍᏆᏂᎪᏙᏗ, off_t position, int mode) {
    return (lseek)(ᎠᏍᏆᏂᎪᏙᏗ, position, mode);
}

static inline int SystemCalls_sync(int ᎠᏍᏆᏂᎪᏙᏗ) {
    return (fsync)(ᎠᏍᏆᏂᎪᏙᏗ);
}

static inline int SystemCalls_remove(const char *ᎠᏍᏓᏩᏛᏍᏗ) {
    return (unlink)(ᎠᏍᏓᏩᏛᏍᏗ);
}

static inline int SystemCalls_connect(int ᎠᏍᏆᏂᎪᏙᏗ, const struct sockaddr *address, socklen_t ᎢᎩᏓ) {
    return (connect)(ᎠᏍᏆᏂᎪᏙᏗ, address, ᎢᎩᏓ);
}
