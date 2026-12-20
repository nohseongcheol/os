#include "파일규약.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int result(int ຄ່າ) {
    if (ຄ່າ < 0) { 오류번호 = -ຄ່າ; return -1; }
    return ຄ່າ;
}
static int path_set(const char *ທາງໂຄຈອນ) {
    if (!ທາງໂຄຈອນ) return result(-14);
    size_t ຄວາມຍາວ_ຄ່າ = 0;
    while (ຄວາມຍາວ_ຄ່າ < 64 && ທາງໂຄຈອນ[ຄວາມຍາວ_ຄ່າ]) ຄວາມຍາວ_ຄ່າ++;
    if (result(jfs_path_start((int32_t)ຄວາມຍາວ_ຄ່າ)) < 0) return -1;
    for (size_t ຕົວ_ຫ້ອຍ_ຄ່າ = 0; ຕົວ_ຫ້ອຍ_ຄ່າ < ຄວາມຍາວ_ຄ່າ; ຕົວ_ຫ້ອຍ_ຄ່າ++)
        if (result(jfs_path_byte(ຕົວ_ຫ້ອຍ_ຄ່າ, (unsigned char)ທາງໂຄຈອນ[ຕົວ_ຫ້ອຍ_ຄ່າ])) < 0) return -1;
    return 0;
}
int ສ້າງ_ຟາຍ(const char *ທາງໂຄຈອນ, int ສ້າງ_ການຕັ້ງຄ່າ, ...) {
    // 현재 파일에는 ການອະນຸຍາດ 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ທາງໂຄຈອນ) < 0) return -1;
    return result(jfs_open(ສ້າງ_ການຕັ້ງຄ່າ));
}
입출력결과형 파일자료읽기(int fd, void *ຂໍ້ມູນ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ຂໍ້ມູນ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ຂໍ້ມູນ_ຈັດຕໍາແຫນ່ງ = ຂໍ້ມູນ;
    size_t done = 0;
    while (done < count) {
        int ຄ່າ = jfs_read(fd);
        if (ຄ່າ < 0) return done ? (입출력결과형)done : result(ຄ່າ);
        if (ຄ່າ == 256) break;
        ຂໍ້ມູນ_ຈັດຕໍາແຫນ່ງ[done++] = ຄ່າ;
    }
    return done;
}
입출력결과형 ຂຽນ_ຟາຍ_ຂໍ້ມູນ(int fd, const void *ຂໍ້ມູນ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ຂໍ້ມູນ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ຂໍ້ມູນ_ຈັດຕໍາແຫນ່ງ = ຂໍ້ມູນ;
    size_t done = 0;
    while (done < count) {
        int ຄ່າ = jfs_write(fd, ຂໍ້ມູນ_ຈັດຕໍາແຫນ່ງ[done]);
        if (ຄ່າ < 0) return done ? (입출력결과형)done : result(ຄ່າ);
        done++;
    }
    return done;
}
int ປິດ_ຟາຍ(int fd) { return result(jfs_close(fd)); }
ຟາຍ_ອອບເຊັດ_ພິມ ຊອກຫາ_ຟາຍ(int fd, ຟາຍ_ອອບເຊັດ_ພິມ ອອບເຊັດ_ຄ່າ, int origin) {
    if (ອອບເຊັດ_ຄ່າ < -16384 || ອອບເຊັດ_ຄ່າ > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ອອບເຊັດ_ຄ່າ, origin));
}
int 파일이름지우기(const char *ທາງໂຄຈອນ) { return path_set(ທາງໂຄຈອນ) < 0 ? -1 : result(jfs_unlink()); }
int ຊຸດ_ຟາຍ_ຄວາມຍາວ(int fd, ຟາຍ_ອອບເຊັດ_ພິມ ຂະ_ຫນາດ) {
    if (ຂະ_ຫນາດ < 0 || ຂະ_ຫນາດ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)ຂະ_ຫນາດ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 ຜິດ 응답하지 않는다.
}
int ຟາຍ_ຂະ_ຫນາດ(int fd) { return result(jfs_size(fd)); }

/* ຟາຍ 함수도 독립된 한국어 ຟັງ_ຄ໌_ຊັນ_ຄ່າ 심볼로 제공한다. */
int pk_open(const char *ທາງໂຄຈອນ,int ວິ_ທີ_ໂຫມດ,...) { return ສ້າງ_ຟາຍ(ທາງໂຄຈອນ,ວິ_ທີ_ໂຫມດ); }
입출력결과형 pk_read(int ຟາຍ,void *ຂໍ້ມູນ,size_t 개수) { return 파일자료읽기(ຟາຍ,ຂໍ້ມູນ,개수); }
입출력결과형 pk_write(int ຟາຍ,const void *ຂໍ້ມູນ,size_t 개수) { return ຂຽນ_ຟາຍ_ຂໍ້ມູນ(ຟາຍ,ຂໍ້ມູນ,개수); }
int pk_close(int ຟາຍ) { return ປິດ_ຟາຍ(ຟາຍ); }
ຟາຍ_ອອບເຊັດ_ພິມ pk_lseek(int ຟາຍ,ຟາຍ_ອອບເຊັດ_ພິມ ໄລຍະຫ່າງ,int ໂຄງ_ການ_ເລກຮາກ) { return ຊອກຫາ_ຟາຍ(ຟາຍ,ໄລຍະຫ່າງ,ໂຄງ_ການ_ເລກຮາກ); }
int pk_unlink(const char *ທາງໂຄຈອນ) { return 파일이름지우기(ທາງໂຄຈອນ); }
int pk_ftruncate(int ຟາຍ,ຟາຍ_ອອບເຊັດ_ພິມ ຂະ_ຫນາດ) { return ຊຸດ_ຟາຍ_ຄວາມຍາວ(ຟາຍ,ຂະ_ຫນາດ); }
int pk_fsync(int ຟາຍ) { return 파일저장확정(ຟາຍ); }
int pk_size(int ຟາຍ) { return ຟາຍ_ຂະ_ຫນາດ(ຟາຍ); }
