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

static int result(int baha) {
    if (baha < 0) { 오류번호 = -baha; return -1; }
    return baha;
}
static int path_set(const char *Ýol) {
    if (!Ýol) return result(-14);
    size_t dowamlylyk_baha = 0;
    while (dowamlylyk_baha < 64 && Ýol[dowamlylyk_baha]) dowamlylyk_baha++;
    if (result(jfs_path_start((int32_t)dowamlylyk_baha)) < 0) return -1;
    for (size_t aşaky_indeks_baha = 0; aşaky_indeks_baha < dowamlylyk_baha; aşaky_indeks_baha++)
        if (result(jfs_path_byte(aşaky_indeks_baha, (unsigned char)Ýol[aşaky_indeks_baha])) < 0) return -1;
    return 0;
}
int aç_faýl(const char *Ýol, int aç_Sazlamalar, ...) {
    // 현재 파일에는 rugsatlar 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Ýol) < 0) return -1;
    return result(jfs_open(aç_Sazlamalar));
}
입출력결과형 파일자료읽기(int fd, void *maglumat, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!maglumat && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = maglumat;
    size_t done = 0;
    while (done < count) {
        int baha = jfs_read(fd);
        if (baha < 0) return done ? (입출력결과형)done : result(baha);
        if (baha == 256) break;
        p[done++] = baha;
    }
    return done;
}
입출력결과형 ýaz_faýl_maglumat(int fd, const void *maglumat, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!maglumat && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = maglumat;
    size_t done = 0;
    while (done < count) {
        int baha = jfs_write(fd, p[done]);
        if (baha < 0) return done ? (입출력결과형)done : result(baha);
        done++;
    }
    return done;
}
int ýap_faýl(int fd) { return result(jfs_close(fd)); }
faýl_Süýşüriş_ýaz gözle_faýl(int fd, faýl_Süýşüriş_ýaz Süýşüriş_baha, int origin) {
    if (Süýşüriş_baha < -16384 || Süýşüriş_baha > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Süýşüriş_baha, origin));
}
int aýyr_faýl_girizmeklik_at(const char *Ýol) { return path_set(Ýol) < 0 ? -1 : result(jfs_unlink()); }
int köplük_faýl_dowamlylyk(int fd, faýl_Süýşüriş_ýaz Ululyk) {
    if (Ululyk < 0 || Ululyk > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Ululyk));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int faýl_ölçegi_üýtget(int fd) { return result(jfs_size(fd)); }

/* Faýl 함수도 독립된 한국어 FUNCTION_baha 심볼로 제공한다. */
int pk_open(const char *Ýol,int usul_reje,...) { return aç_faýl(Ýol,usul_reje); }
입출력결과형 pk_read(int Faýl,void *maglumat,size_t 개수) { return 파일자료읽기(Faýl,maglumat,개수); }
입출력결과형 pk_write(int Faýl,const void *maglumat,size_t 개수) { return ýaz_faýl_maglumat(Faýl,maglumat,개수); }
int pk_close(int Faýl) { return ýap_faýl(Faýl); }
faýl_Süýşüriş_ýaz pk_lseek(int Faýl,faýl_Süýşüriş_ýaz aralyk,int 기준) { return gözle_faýl(Faýl,aralyk,기준); }
int pk_unlink(const char *Ýol) { return aýyr_faýl_girizmeklik_at(Ýol); }
int pk_ftruncate(int Faýl,faýl_Süýşüriş_ýaz Ululyk) { return köplük_faýl_dowamlylyk(Faýl,Ululyk); }
int pk_fsync(int Faýl) { return 파일저장확정(Faýl); }
int pk_size(int Faýl) { return faýl_ölçegi_üýtget(Faýl); }
