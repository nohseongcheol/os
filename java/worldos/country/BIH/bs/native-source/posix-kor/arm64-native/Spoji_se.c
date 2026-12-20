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
    if (VALUE < 0) { broj_greške = -VALUE; return -1; }
    return VALUE;
}
static int path_set(const char *Putanja) {
    if (!Putanja) return result(-14);
    size_t dužina_VALUE = 0;
    while (dužina_VALUE < 64 && Putanja[dužina_VALUE]) dužina_VALUE++;
    if (result(jfs_path_start((int32_t)dužina_VALUE)) < 0) return -1;
    for (size_t indeks_VALUE = 0; indeks_VALUE < dužina_VALUE; indeks_VALUE++)
        if (result(jfs_path_byte(indeks_VALUE, (unsigned char)Putanja[indeks_VALUE])) < 0) return -1;
    return 0;
}
int kreirati_fajl(const char *Putanja, int kreirati_Postavke, ...) {
    // trenutno_stavka 파일에는 dozvole 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Putanja) < 0) return -1;
    return result(jfs_open(kreirati_Postavke));
}
입출력결과형 파일자료읽기(int fd, void *podaci, size_t bajt_COUNT) {
    if (bajt_COUNT > INTPTR_MAX) return result(-22);
    if (!podaci && bajt_COUNT) return result(-14);
    if (!bajt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *podaci_položaj = podaci;
    size_t done = 0;
    while (done < bajt_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        podaci_položaj[done++] = VALUE;
    }
    return done;
}
입출력결과형 pisati_fajl_podaci(int fd, const void *podaci, size_t bajt_COUNT) {
    if (bajt_COUNT > INTPTR_MAX) return result(-22);
    if (!podaci && bajt_COUNT) return result(-14);
    if (!bajt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *podaci_položaj = podaci;
    size_t done = 0;
    while (done < bajt_COUNT) {
        int VALUE = jfs_write(fd, podaci_položaj[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int zatvoriti_fajl(int fd) { return result(jfs_close(fd)); }
fajl_Pomak_TYPE tražiti_fajl(int fd, fajl_Pomak_TYPE Pomak_VALUE, int origin) {
    if (Pomak_VALUE < -16384 || Pomak_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Pomak_VALUE, origin));
}
int ukloniti_fajl_unos_naziv(const char *Putanja) { return path_set(Putanja) < 0 ? -1 : result(jfs_unlink()); }
int skup_fajl_dužina(int fd, fajl_Pomak_TYPE Veličina) {
    if (Veličina < 0 || Veličina > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Veličina));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int fajl_podesiti_veličinu(int fd) { return result(jfs_size(fd)); }

/* Fajl 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *Putanja,int metoda_mod,...) { return kreirati_fajl(Putanja,metoda_mod); }
입출력결과형 pk_read(int Fajl,void *podaci,size_t stavka_COUNT) { return 파일자료읽기(Fajl,podaci,stavka_COUNT); }
입출력결과형 pk_write(int Fajl,const void *podaci,size_t stavka_COUNT) { return pisati_fajl_podaci(Fajl,podaci,stavka_COUNT); }
int pk_close(int Fajl) { return zatvoriti_fajl(Fajl); }
fajl_Pomak_TYPE pk_lseek(int Fajl,fajl_Pomak_TYPE 거리,int projicirati_koijen) { return tražiti_fajl(Fajl,거리,projicirati_koijen); }
int pk_unlink(const char *Putanja) { return ukloniti_fajl_unos_naziv(Putanja); }
int pk_ftruncate(int Fajl,fajl_Pomak_TYPE Veličina) { return skup_fajl_dužina(Fajl,Veličina); }
int pk_fsync(int Fajl) { return 파일저장확정(Fajl); }
int pk_size(int Fajl) { return fajl_podesiti_veličinu(Fajl); }
