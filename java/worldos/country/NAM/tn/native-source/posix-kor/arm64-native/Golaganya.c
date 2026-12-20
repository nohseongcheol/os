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

static int result(int Boleng) {
    if (Boleng < 0) { 오류번호 = -Boleng; return -1; }
    return Boleng;
}
static int path_set(const char *tsela) {
    if (!tsela) return result(-14);
    size_t boleele_Boleng = 0;
    while (boleele_Boleng < 64 && tsela[boleele_Boleng]) boleele_Boleng++;
    if (result(jfs_path_start((int32_t)boleele_Boleng)) < 0) return -1;
    for (size_t sekerepitipotlana_Boleng = 0; sekerepitipotlana_Boleng < boleele_Boleng; sekerepitipotlana_Boleng++)
        if (result(jfs_path_byte(sekerepitipotlana_Boleng, (unsigned char)tsela[sekerepitipotlana_Boleng])) < 0) return -1;
    return 0;
}
int bula_faele(const char *tsela, int bula_Diseting, ...) {
    // ga_jaana_selwana 파일에는 ditetla 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(tsela) < 0) return -1;
    return result(jfs_open(bula_Diseting));
}
입출력결과형 파일자료읽기(int fd, void *tshedimosetso, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!tshedimosetso && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = tshedimosetso;
    size_t done = 0;
    while (done < count) {
        int Boleng = jfs_read(fd);
        if (Boleng < 0) return done ? (입출력결과형)done : result(Boleng);
        if (Boleng == 256) break;
        p[done++] = Boleng;
    }
    return done;
}
입출력결과형 kwala_faele_tshedimosetso(int fd, const void *tshedimosetso, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!tshedimosetso && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = tshedimosetso;
    size_t done = 0;
    while (done < count) {
        int Boleng = jfs_write(fd, p[done]);
        if (Boleng < 0) return done ? (입출력결과형)done : result(Boleng);
        done++;
    }
    return done;
}
int tswala_faele(int fd) { return result(jfs_close(fd)); }
faele_Baya_ka_Tekatekanyo_tlanya batla_faele(int fd, faele_Baya_ka_Tekatekanyo_tlanya Baya_ka_Tekatekanyo_Boleng, int origin) {
    if (Baya_ka_Tekatekanyo_Boleng < -16384 || Baya_ka_Tekatekanyo_Boleng > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Baya_ka_Tekatekanyo_Boleng, origin));
}
int tlosa_faele_tsenyo_leina(const char *tsela) { return path_set(tsela) < 0 ? -1 : result(jfs_unlink()); }
int sete_faele_boleele(int fd, faele_Baya_ka_Tekatekanyo_tlanya lekanya) {
    if (lekanya < 0 || lekanya > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)lekanya));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Maaka 응답하지 않는다.
}
int faele_lekanya(int fd) { return result(jfs_size(fd)); }

/* faele 함수도 독립된 한국어 TIRISO_Boleng 심볼로 제공한다. */
int pk_open(const char *tsela,int mokgwa_mokgwa,...) { return bula_faele(tsela,mokgwa_mokgwa); }
입출력결과형 pk_read(int faele,void *tshedimosetso,size_t 개수) { return 파일자료읽기(faele,tshedimosetso,개수); }
입출력결과형 pk_write(int faele,const void *tshedimosetso,size_t 개수) { return kwala_faele_tshedimosetso(faele,tshedimosetso,개수); }
int pk_close(int faele) { return tswala_faele(faele); }
faele_Baya_ka_Tekatekanyo_tlanya pk_lseek(int faele,faele_Baya_ka_Tekatekanyo_tlanya kgala,int 기준) { return batla_faele(faele,kgala,기준); }
int pk_unlink(const char *tsela) { return tlosa_faele_tsenyo_leina(tsela); }
int pk_ftruncate(int faele,faele_Baya_ka_Tekatekanyo_tlanya lekanya) { return sete_faele_boleele(faele,lekanya); }
int pk_fsync(int faele) { return 파일저장확정(faele); }
int pk_size(int faele) { return faele_lekanya(faele); }
