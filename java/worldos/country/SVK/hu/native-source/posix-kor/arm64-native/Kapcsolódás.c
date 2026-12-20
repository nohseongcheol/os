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

static int result(int ÉRTÉK) {
    if (ÉRTÉK < 0) { hibaszám = -ÉRTÉK; return -1; }
    return ÉRTÉK;
}
static int útvonalÁtadásaAKernelnek(const char *ÚTVONAL) {
    if (!ÚTVONAL) return result(-14);
    size_t hossz_ÉRTÉK = 0;
    while (hossz_ÉRTÉK < 64 && ÚTVONAL[hossz_ÉRTÉK]) hossz_ÉRTÉK++;
    if (result(jfs_path_start((int32_t)hossz_ÉRTÉK)) < 0) return -1;
    for (size_t alsó_index_ÉRTÉK = 0; alsó_index_ÉRTÉK < hossz_ÉRTÉK; alsó_index_ÉRTÉK++)
        if (result(jfs_path_byte(alsó_index_ÉRTÉK, (unsigned char)ÚTVONAL[alsó_index_ÉRTÉK])) < 0) return -1;
    return 0;
}
int készít_Fájl(const char *ÚTVONAL, int készít_Gépház, ...) {
    // aktuális_cikk 파일에는 engedélyek 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (útvonalÁtadásaAKernelnek(ÚTVONAL) < 0) return -1;
    return result(jfs_open(készít_Gépház));
}
입출력결과형 파일자료읽기(int fd, void *adat, size_t bájt_DARAB) {
    if (bájt_DARAB > INTPTR_MAX) return result(-22);
    if (!adat && bájt_DARAB) return result(-14);
    if (!bájt_DARAB) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *adat_pozíció = adat;
    size_t Kész_DARAB = 0;
    while (Kész_DARAB < bájt_DARAB) {
        int ÉRTÉK = jfs_read(fd);
        if (ÉRTÉK < 0) return Kész_DARAB ? (입출력결과형)Kész_DARAB : result(ÉRTÉK);
        if (ÉRTÉK == 256) break;
        adat_pozíció[Kész_DARAB++] = ÉRTÉK;
    }
    return Kész_DARAB;
}
입출력결과형 ír_Fájl_adat(int fd, const void *adat, size_t bájt_DARAB) {
    if (bájt_DARAB > INTPTR_MAX) return result(-22);
    if (!adat && bájt_DARAB) return result(-14);
    if (!bájt_DARAB) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *adat_pozíció = adat;
    size_t Kész_DARAB = 0;
    while (Kész_DARAB < bájt_DARAB) {
        int ÉRTÉK = jfs_write(fd, adat_pozíció[Kész_DARAB]);
        if (ÉRTÉK < 0) return Kész_DARAB ? (입출력결과형)Kész_DARAB : result(ÉRTÉK);
        Kész_DARAB++;
    }
    return Kész_DARAB;
}
int bezár_Fájl(int fd) { return result(jfs_close(fd)); }
Fájl_Ofszet_beír keres_Fájl(int fd, Fájl_Ofszet_beír Ofszet_ÉRTÉK, int keres_eredet) {
    if (Ofszet_ÉRTÉK < -16384 || Ofszet_ÉRTÉK > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Ofszet_ÉRTÉK, keres_eredet));
}
int eltávolít_Fájl_bejegyzés_név(const char *ÚTVONAL) { return útvonalÁtadásaAKernelnek(ÚTVONAL) < 0 ? -1 : result(jfs_unlink()); }
int halmaz_Fájl_hossz(int fd, Fájl_Ofszet_beír Méret) {
    if (Méret < 0 || Méret > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Méret));
}
int véglegesít_Files(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 HAMIS_ÉRTÉK 응답하지 않는다.
}
int fájlméret(int fd) { return result(jfs_size(fd)); }

/* Fájl 함수도 독립된 magyar FÜGGVÉNY_ÉRTÉK 심볼로 제공한다. */
int pk_open(const char *ÚTVONAL,int metódus_mód,...) { return készít_Fájl(ÚTVONAL,metódus_mód); }
입출력결과형 pk_read(int Fájl,void *adat,size_t cikk_DARAB) { return 파일자료읽기(Fájl,adat,cikk_DARAB); }
입출력결과형 pk_write(int Fájl,const void *adat,size_t cikk_DARAB) { return ír_Fájl_adat(Fájl,adat,cikk_DARAB); }
int pk_close(int Fájl) { return bezár_Fájl(Fájl); }
Fájl_Ofszet_beír pk_lseek(int Fájl,Fájl_Ofszet_beír táv,int teendő_gyök) { return keres_Fájl(Fájl,táv,teendő_gyök); }
int pk_unlink(const char *ÚTVONAL) { return eltávolít_Fájl_bejegyzés_név(ÚTVONAL); }
int pk_ftruncate(int Fájl,Fájl_Ofszet_beír Méret) { return halmaz_Fájl_hossz(Fájl,Méret); }
int pk_fsync(int Fájl) { return véglegesít_Files(Fájl); }
int pk_size(int Fájl) { return fájlméret(Fájl); }
