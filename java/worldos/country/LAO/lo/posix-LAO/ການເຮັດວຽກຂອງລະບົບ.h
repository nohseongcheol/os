#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ເປີດໄຟລ໌(const char *ເສັ້ນທາງໄຟລ໌, int ຮູບແບບເປີດໄຟລ໌, ...) {
    if ((ຮູບແບບເປີດໄຟລ໌ & O_CREAT)
#ifdef O_TMPFILE
        || (ຮູບແບບເປີດໄຟລ໌ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list ຄ່າປະກອບຄຳສັ່ງ;
        va_start(ຄ່າປະກອບຄຳສັ່ງ, ຮູບແບບເປີດໄຟລ໌);
        mode_t ການຕັ້ງຄ່າ = va_arg(ຄ່າປະກອບຄຳສັ່ງ, mode_t);
        va_end(ຄ່າປະກອບຄຳສັ່ງ);
        return (open)(ເສັ້ນທາງໄຟລ໌, ຮູບແບບເປີດໄຟລ໌, ການຕັ້ງຄ່າ);
    }
    return (open)(ເສັ້ນທາງໄຟລ໌, ຮູບແບບເປີດໄຟລ໌);
}

static inline ssize_t ອ່ານໄບຕ໌(int ໄຟລ໌, void *ຂໍ້ມູນ, size_t ຂະໜາດໄຟລ໌) {
    return (read)(ໄຟລ໌, ຂໍ້ມູນ, ຂະໜາດໄຟລ໌);
}

static inline ssize_t ຂຽນ(int ໄຟລ໌, const void *ຂໍ້ມູນ, size_t ຂະໜາດໄຟລ໌) {
    return (write)(ໄຟລ໌, ຂໍ້ມູນ, ຂະໜາດໄຟລ໌);
}

static inline int ປິດ(int ໄຟລ໌) {
    return (close)(ໄຟລ໌);
}

static inline off_t ຍ້າຍຕຳແໜ່ງໃນໄຟລ໌(int ໄຟລ໌, off_t ຕຳແໜ່ງໃນໄຟລ໌, int ຮູບແບບເປີດໄຟລ໌) {
    return (lseek)(ໄຟລ໌, ຕຳແໜ່ງໃນໄຟລ໌, ຮູບແບບເປີດໄຟລ໌);
}

static inline int ບັນທຶກຂໍ້ມູນລົງດິສກ໌(int ໄຟລ໌) {
    return (fsync)(ໄຟລ໌);
}

static inline int ລຶບໄຟລ໌(const char *ເສັ້ນທາງໄຟລ໌) {
    return (unlink)(ເສັ້ນທາງໄຟລ໌);
}

static inline int ເຊື່ອມຕໍ່(int ໄຟລ໌, const struct sockaddr *ທີ່ຢູ່ເຄືອຂ່າຍ, socklen_t ຂະໜາດໄຟລ໌) {
    return (connect)(ໄຟລ໌, ທີ່ຢູ່ເຄືອຂ່າຍ, ຂະໜາດໄຟລ໌);
}
