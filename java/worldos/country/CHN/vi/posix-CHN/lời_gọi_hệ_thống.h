#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Mở(const char *đườngDẫn, int Chế_độ, ...) {
    if ((Chế_độ & O_CREAT)
#ifdef O_TMPFILE
        || (Chế_độ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list đối_số;
        va_start(đối_số, Chế_độ);
        mode_t Thiết_lập = va_arg(đối_số, mode_t);
        va_end(đối_số);
        return (open)(đườngDẫn, Chế_độ, Thiết_lập);
    }
    return (open)(đườngDẫn, Chế_độ);
}

static inline ssize_t Đọc(int tậpTin, void *dữLiệu, size_t Kích_cỡ) {
    return (read)(tậpTin, dữLiệu, Kích_cỡ);
}

static inline ssize_t Ghi(int tậpTin, const void *dữLiệu, size_t Kích_cỡ) {
    return (write)(tậpTin, dữLiệu, Kích_cỡ);
}

static inline int Đóng_tập_tin(int tậpTin) {
    return (close)(tậpTin);
}

static inline off_t đặtVịTríTệp(int tậpTin, off_t vị_trí, int Chế_độ) {
    return (lseek)(tậpTin, vị_trí, Chế_độ);
}

static inline int đồngBộTệp(int tậpTin) {
    return (fsync)(tậpTin);
}

static inline int Gỡ_bỏ(const char *đườngDẫn) {
    return (unlink)(đườngDẫn);
}

static inline int Kết_nối(int tậpTin, const struct sockaddr *địaChỉMạng, socklen_t Kích_cỡ) {
    return (connect)(tậpTin, địaChỉMạng, Kích_cỡ);
}
