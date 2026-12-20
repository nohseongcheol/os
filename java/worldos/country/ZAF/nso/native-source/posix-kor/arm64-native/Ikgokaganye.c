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

static int result(int boleng) {
    if (boleng < 0) { 오류번호 = -boleng; return -1; }
    return boleng;
}
static int path_set(const char *Tsejana) {
    if (!Tsejana) return result(-14);
    size_t botelele_boleng = 0;
    while (botelele_boleng < 64 && Tsejana[botelele_boleng]) botelele_boleng++;
    if (result(jfs_path_start((int32_t)botelele_boleng)) < 0) return -1;
    for (size_t sapskripte_boleng = 0; sapskripte_boleng < botelele_boleng; sapskripte_boleng++)
        if (result(jfs_path_byte(sapskripte_boleng, (unsigned char)Tsejana[sapskripte_boleng])) < 0) return -1;
    return 0;
}
int bula_faele(const char *Tsejana, int bula_Dipeakanyo, ...) {
    // 현재 파일에는 ditumelelo 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Tsejana) < 0) return -1;
    return result(jfs_open(bula_Dipeakanyo));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!data && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = data;
    size_t done = 0;
    while (done < count) {
        int boleng = jfs_read(fd);
        if (boleng < 0) return done ? (입출력결과형)done : result(boleng);
        if (boleng == 256) break;
        p[done++] = boleng;
    }
    return done;
}
입출력결과형 ngwala_faele_data(int fd, const void *data, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!data && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = data;
    size_t done = 0;
    while (done < count) {
        int boleng = jfs_write(fd, p[done]);
        if (boleng < 0) return done ? (입출력결과형)done : result(boleng);
        done++;
    }
    return done;
}
int tswalela_faele(int fd) { return result(jfs_close(fd)); }
faele_E_Šetšego_thaepa nyaka_faele(int fd, faele_E_Šetšego_thaepa E_Šetšego_boleng, int origin) {
    if (E_Šetšego_boleng < -16384 || E_Šetšego_boleng > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)E_Šetšego_boleng, origin));
}
int tloša_faele_go_tsenya_tshedimošo_leina(const char *Tsejana) { return path_set(Tsejana) < 0 ? -1 : result(jfs_unlink()); }
int sehlopha_faele_botelele(int fd, faele_E_Šetšego_thaepa Bogolo) {
    if (Bogolo < 0 || Bogolo > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Bogolo));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Maaka 응답하지 않는다.
}
int faele_bogolo(int fd) { return result(jfs_size(fd)); }

/* Faele 함수도 독립된 한국어 TIRO_boleng 심볼로 제공한다. */
int pk_open(const char *Tsejana,int mokgwa_mokgwa,...) { return bula_faele(Tsejana,mokgwa_mokgwa); }
입출력결과형 pk_read(int Faele,void *data,size_t 개수) { return 파일자료읽기(Faele,data,개수); }
입출력결과형 pk_write(int Faele,const void *data,size_t 개수) { return ngwala_faele_data(Faele,data,개수); }
int pk_close(int Faele) { return tswalela_faele(Faele); }
faele_E_Šetšego_thaepa pk_lseek(int Faele,faele_E_Šetšego_thaepa 거리,int 기준) { return nyaka_faele(Faele,거리,기준); }
int pk_unlink(const char *Tsejana) { return tloša_faele_go_tsenya_tshedimošo_leina(Tsejana); }
int pk_ftruncate(int Faele,faele_E_Šetšego_thaepa Bogolo) { return sehlopha_faele_botelele(Faele,Bogolo); }
int pk_fsync(int Faele) { return 파일저장확정(Faele); }
int pk_size(int Faele) { return faele_bogolo(Faele); }
