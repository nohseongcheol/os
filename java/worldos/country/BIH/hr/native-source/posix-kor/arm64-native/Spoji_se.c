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
    if (VALUE < 0) { broj_pogreške = -VALUE; return -1; }
    return VALUE;
}
static int pošaljiPutanjuJezgri(const char *PUTANJA) {
    if (!PUTANJA) return result(-14);
    size_t length = 0;
    while (length < 64 && PUTANJA[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t indeks_VALUE = 0; indeks_VALUE < length; indeks_VALUE++)
        if (result(jfs_path_byte(indeks_VALUE, (unsigned char)PUTANJA[indeks_VALUE])) < 0) return -1;
    return 0;
}
int otvoreno_Datoteka(const char *PUTANJA, int otvoreno_Postavke, ...) {
    // redovno_artikl 파일에는 dozvole 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (pošaljiPutanjuJezgri(PUTANJA) < 0) return -1;
    return result(jfs_open(otvoreno_Postavke));
}
입출력결과형 파일자료읽기(int fd, void *podaci, size_t bajt_COUNT) {
    if (bajt_COUNT > INTPTR_MAX) return result(-22);
    if (!podaci && bajt_COUNT) return result(-14);
    if (!bajt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *podaci_položaj = podaci;
    size_t Dovršeno_COUNT = 0;
    while (Dovršeno_COUNT < bajt_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return Dovršeno_COUNT ? (입출력결과형)Dovršeno_COUNT : result(VALUE);
        if (VALUE == 256) break;
        podaci_položaj[Dovršeno_COUNT++] = VALUE;
    }
    return Dovršeno_COUNT;
}
입출력결과형 zapisivanje_Datoteka_podaci(int fd, const void *podaci, size_t bajt_COUNT) {
    if (bajt_COUNT > INTPTR_MAX) return result(-22);
    if (!podaci && bajt_COUNT) return result(-14);
    if (!bajt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *podaci_položaj = podaci;
    size_t Dovršeno_COUNT = 0;
    while (Dovršeno_COUNT < bajt_COUNT) {
        int VALUE = jfs_write(fd, podaci_položaj[Dovršeno_COUNT]);
        if (VALUE < 0) return Dovršeno_COUNT ? (입출력결과형)Dovršeno_COUNT : result(VALUE);
        Dovršeno_COUNT++;
    }
    return Dovršeno_COUNT;
}
int Zatvori_Datoteka(int fd) { return result(jfs_close(fd)); }
Datoteka_pomak_TYPE tražiti_Datoteka(int fd, Datoteka_pomak_TYPE pomak_VALUE, int origin) {
    if (pomak_VALUE < -16384 || pomak_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)pomak_VALUE, origin));
}
int ukloniti_Datoteka_unos_naziv(const char *PUTANJA) { return pošaljiPutanjuJezgri(PUTANJA) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, Datoteka_pomak_TYPE Veličina) {
    if (Veličina < 0 || Veličina > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Veličina));
}
int izvršavanje_pohrana_datoteka(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int veličina_datoteke(int fd) { return result(jfs_size(fd)); }

/* Datoteka 함수도 독립된 hrvatski FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *PUTANJA,int postupak_MODE,...) { return otvoreno_Datoteka(PUTANJA,postupak_MODE); }
입출력결과형 pk_read(int Datoteka,void *podaci,size_t artikl_COUNT) { return 파일자료읽기(Datoteka,podaci,artikl_COUNT); }
입출력결과형 pk_write(int Datoteka,const void *podaci,size_t artikl_COUNT) { return zapisivanje_Datoteka_podaci(Datoteka,podaci,artikl_COUNT); }
int pk_close(int Datoteka) { return Zatvori_Datoteka(Datoteka); }
Datoteka_pomak_TYPE pk_lseek(int Datoteka,Datoteka_pomak_TYPE udaljenost,int akcija_korijen) { return tražiti_Datoteka(Datoteka,udaljenost,akcija_korijen); }
int pk_unlink(const char *PUTANJA) { return ukloniti_Datoteka_unos_naziv(PUTANJA); }
int pk_ftruncate(int Datoteka,Datoteka_pomak_TYPE Veličina) { return 파일길이정하기(Datoteka,Veličina); }
int pk_fsync(int Datoteka) { return izvršavanje_pohrana_datoteka(Datoteka); }
int pk_size(int Datoteka) { return veličina_datoteke(Datoteka); }
