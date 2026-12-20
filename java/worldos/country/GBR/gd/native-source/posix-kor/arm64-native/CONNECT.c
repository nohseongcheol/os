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

static int result(int VALUE) {
    if (VALUE < 0) { 오류번호 = -VALUE; return -1; }
    return VALUE;
}
static int path_set(const char *Slighe) {
    if (!Slighe) return result(-14);
    size_t faid_VALUE = 0;
    while (faid_VALUE < 64 && Slighe[faid_VALUE]) faid_VALUE++;
    if (result(jfs_path_start((int32_t)faid_VALUE)) < 0) return -1;
    for (size_t fo_sgrìobhte_VALUE = 0; fo_sgrìobhte_VALUE < faid_VALUE; fo_sgrìobhte_VALUE++)
        if (result(jfs_path_byte(fo_sgrìobhte_VALUE, (unsigned char)Slighe[fo_sgrìobhte_VALUE])) < 0) return -1;
    return 0;
}
int fosgail_faidhle(const char *Slighe, int fosgail_roghainnean, ...) {
    // 현재 파일에는 ceadan 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Slighe) < 0) return -1;
    return result(jfs_open(fosgail_roghainnean));
}
입출력결과형 파일자료읽기(int fd, void *dàta, size_t baidht_COUNT) {
    if (baidht_COUNT > INTPTR_MAX) return result(-22);
    if (!dàta && baidht_COUNT) return result(-14);
    if (!baidht_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *dàta_suidhich = dàta;
    size_t done = 0;
    while (done < baidht_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        dàta_suidhich[done++] = VALUE;
    }
    return done;
}
입출력결과형 sgrìobh_faidhle_dàta(int fd, const void *dàta, size_t baidht_COUNT) {
    if (baidht_COUNT > INTPTR_MAX) return result(-22);
    if (!dàta && baidht_COUNT) return result(-14);
    if (!baidht_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *dàta_suidhich = dàta;
    size_t done = 0;
    while (done < baidht_COUNT) {
        int VALUE = jfs_write(fd, dàta_suidhich[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int dùin_faidhle(int fd) { return result(jfs_close(fd)); }
faidhle_OFFSET_TYPE sir_faidhle(int fd, faidhle_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int thoir_air_falbh_faidhle_cur_a_steach_ainm(const char *Slighe) { return path_set(Slighe) < 0 ? -1 : result(jfs_unlink()); }
int seata_faidhle_faid(int fd, faidhle_OFFSET_TYPE atharraich_am_meud) {
    if (atharraich_am_meud < 0 || atharraich_am_meud > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)atharraich_am_meud));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int faidhle_atharraich_am_meud(int fd) { return result(jfs_size(fd)); }

/* faidhle 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *Slighe,int dòigh_MODE,...) { return fosgail_faidhle(Slighe,dòigh_MODE); }
입출력결과형 pk_read(int faidhle,void *dàta,size_t nì_COUNT) { return 파일자료읽기(faidhle,dàta,nì_COUNT); }
입출력결과형 pk_write(int faidhle,const void *dàta,size_t nì_COUNT) { return sgrìobh_faidhle_dàta(faidhle,dàta,nì_COUNT); }
int pk_close(int faidhle) { return dùin_faidhle(faidhle); }
faidhle_OFFSET_TYPE pk_lseek(int faidhle,faidhle_OFFSET_TYPE eadar_dhealachadh,int tilg_freumh) { return sir_faidhle(faidhle,eadar_dhealachadh,tilg_freumh); }
int pk_unlink(const char *Slighe) { return thoir_air_falbh_faidhle_cur_a_steach_ainm(Slighe); }
int pk_ftruncate(int faidhle,faidhle_OFFSET_TYPE atharraich_am_meud) { return seata_faidhle_faid(faidhle,atharraich_am_meud); }
int pk_fsync(int faidhle) { return 파일저장확정(faidhle); }
int pk_size(int faidhle) { return faidhle_atharraich_am_meud(faidhle); }
