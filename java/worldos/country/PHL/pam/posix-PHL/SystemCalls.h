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
        mode_t settings = va_arg(arguments, mode_t);
        va_end(arguments);
        return (open)(path, mode, settings);
    }
    return (open)(path, mode);
}

static inline ssize_t SystemCalls_read(int Simpan_File, void *data, size_t Dagul) {
    return (read)(Simpan_File, data, Dagul);
}

static inline ssize_t SystemCalls_write(int Simpan_File, const void *data, size_t Dagul) {
    return (write)(Simpan_File, data, Dagul);
}

static inline int SystemCalls_close(int Simpan_File) {
    return (close)(Simpan_File);
}

static inline off_t seek(int Simpan_File, off_t position, int mode) {
    return (lseek)(Simpan_File, position, mode);
}

static inline int SystemCalls_sync(int Simpan_File) {
    return (fsync)(Simpan_File);
}

static inline int Buran_ya_ing_simpan_file(const char *path) {
    return (unlink)(path);
}

static inline int SystemCalls_connect(int Simpan_File, const struct sockaddr *address, socklen_t Dagul) {
    return (connect)(Simpan_File, address, Dagul);
}
