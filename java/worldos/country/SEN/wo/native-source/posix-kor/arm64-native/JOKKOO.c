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

static int result(int xëyma) {
    if (xëyma < 0) { 오류번호 = -xëyma; return -1; }
    return xëyma;
}
static int path_set(const char *Yoonu_jëmale) {
    if (!Yoonu_jëmale) return result(-14);
    size_t diir_xëyma = 0;
    while (diir_xëyma < 64 && Yoonu_jëmale[diir_xëyma]) diir_xëyma++;
    if (result(jfs_path_start((int32_t)diir_xëyma)) < 0) return -1;
    for (size_t dajale_xëyma = 0; dajale_xëyma < diir_xëyma; dajale_xëyma++)
        if (result(jfs_path_byte(dajale_xëyma, (unsigned char)Yoonu_jëmale[dajale_xëyma])) < 0) return -1;
    return 0;
}
int sos_bara_denc(const char *Yoonu_jëmale, int sos_Jekkal_yi, ...) {
    // 현재 파일에는 sañ_sañ_40947486 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Yoonu_jëmale) < 0) return -1;
    return result(jfs_open(sos_Jekkal_yi));
}
입출력결과형 파일자료읽기(int fd, void *mbir, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!mbir && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = mbir;
    size_t done = 0;
    while (done < count) {
        int xëyma = jfs_read(fd);
        if (xëyma < 0) return done ? (입출력결과형)done : result(xëyma);
        if (xëyma == 256) break;
        p[done++] = xëyma;
    }
    return done;
}
입출력결과형 biir_bara_denc_mbir(int fd, const void *mbir, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!mbir && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = mbir;
    size_t done = 0;
    while (done < count) {
        int xëyma = jfs_write(fd, p[done]);
        if (xëyma < 0) return done ? (입출력결과형)done : result(xëyma);
        done++;
    }
    return done;
}
int Tej_bara_denc(int fd) { return result(jfs_close(fd)); }
bara_denc_Randal_xeet seet_bara_denc(int fd, bara_denc_Randal_xeet Randal_xëyma, int origin) {
    if (Randal_xëyma < -16384 || Randal_xëyma > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Randal_xëyma, origin));
}
int dandal_bara_denc_dugal_xabaar_tur(const char *Yoonu_jëmale) { return path_set(Yoonu_jëmale) < 0 ? -1 : result(jfs_unlink()); }
int Boole_gi_bara_denc_diir(int fd, bara_denc_Randal_xeet tolluwaay) {
    if (tolluwaay < 0 || tolluwaay > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)tolluwaay));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int bara_denc_tolluwaay(int fd) { return result(jfs_size(fd)); }

/* bara_denc 함수도 독립된 한국어 liëey_xëyma 심볼로 제공한다. */
int pk_open(const char *Yoonu_jëmale,int doxalin_anam,...) { return sos_bara_denc(Yoonu_jëmale,doxalin_anam); }
입출력결과형 pk_read(int bara_denc,void *mbir,size_t 개수) { return 파일자료읽기(bara_denc,mbir,개수); }
입출력결과형 pk_write(int bara_denc,const void *mbir,size_t 개수) { return biir_bara_denc_mbir(bara_denc,mbir,개수); }
int pk_close(int bara_denc) { return Tej_bara_denc(bara_denc); }
bara_denc_Randal_xeet pk_lseek(int bara_denc,bara_denc_Randal_xeet 거리,int 기준) { return seet_bara_denc(bara_denc,거리,기준); }
int pk_unlink(const char *Yoonu_jëmale) { return dandal_bara_denc_dugal_xabaar_tur(Yoonu_jëmale); }
int pk_ftruncate(int bara_denc,bara_denc_Randal_xeet tolluwaay) { return Boole_gi_bara_denc_diir(bara_denc,tolluwaay); }
int pk_fsync(int bara_denc) { return 파일저장확정(bara_denc); }
int pk_size(int bara_denc) { return bara_denc_tolluwaay(bara_denc); }
