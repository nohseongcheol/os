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
static int path_set(const char *Wee) {
    if (!Wee) return result(-14);
    size_t Längt_VALUE = 0;
    while (Längt_VALUE < 64 && Wee[Längt_VALUE]) Längt_VALUE++;
    if (result(jfs_path_start((int32_t)Längt_VALUE)) < 0) return -1;
    for (size_t déifstellen_VALUE = 0; déifstellen_VALUE < Längt_VALUE; déifstellen_VALUE++)
        if (result(jfs_path_byte(déifstellen_VALUE, (unsigned char)Wee[déifstellen_VALUE])) < 0) return -1;
    return 0;
}
int ariichten_Fichier(const char *Wee, int ariichten_Astellungen, ...) {
    // 현재 파일에는 Autorisatiounen 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Wee) < 0) return -1;
    return result(jfs_open(ariichten_Astellungen));
}
입출력결과형 파일자료읽기(int fd, void *Daten, size_t Byte_COUNT) {
    if (Byte_COUNT > INTPTR_MAX) return result(-22);
    if (!Daten && Byte_COUNT) return result(-14);
    if (!Byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *Daten_positionéieren = Daten;
    size_t done = 0;
    while (done < Byte_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        Daten_positionéieren[done++] = VALUE;
    }
    return done;
}
입출력결과형 schreiwen_Fichier_Daten(int fd, const void *Daten, size_t Byte_COUNT) {
    if (Byte_COUNT > INTPTR_MAX) return result(-22);
    if (!Daten && Byte_COUNT) return result(-14);
    if (!Byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *Daten_positionéieren = Daten;
    size_t done = 0;
    while (done < Byte_COUNT) {
        int VALUE = jfs_write(fd, Daten_positionéieren[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int Clôture_Fichier(int fd) { return result(jfs_close(fd)); }
Fichier_OFFSET_TYPE sichen_Fichier(int fd, Fichier_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int ewechhuelen_Fichier_Agab_Numm(const char *Wee) { return path_set(Wee) < 0 ? -1 : result(jfs_unlink()); }
int Saz_Fichier_Längt(int fd, Fichier_OFFSET_TYPE d_Gréisst_veränneren) {
    if (d_Gréisst_veränneren < 0 || d_Gréisst_veränneren > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)d_Gréisst_veränneren));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int Fichier_d_Gréisst_veränneren(int fd) { return result(jfs_size(fd)); }

/* Fichier 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *Wee,int Method_MODE,...) { return ariichten_Fichier(Wee,Method_MODE); }
입출력결과형 pk_read(int Fichier,void *Daten,size_t Element_COUNT) { return 파일자료읽기(Fichier,Daten,Element_COUNT); }
입출력결과형 pk_write(int Fichier,const void *Daten,size_t Element_COUNT) { return schreiwen_Fichier_Daten(Fichier,Daten,Element_COUNT); }
int pk_close(int Fichier) { return Clôture_Fichier(Fichier); }
Fichier_OFFSET_TYPE pk_lseek(int Fichier,Fichier_OFFSET_TYPE Distanz,int projezéieren_Racinn) { return sichen_Fichier(Fichier,Distanz,projezéieren_Racinn); }
int pk_unlink(const char *Wee) { return ewechhuelen_Fichier_Agab_Numm(Wee); }
int pk_ftruncate(int Fichier,Fichier_OFFSET_TYPE d_Gréisst_veränneren) { return Saz_Fichier_Längt(Fichier,d_Gréisst_veränneren); }
int pk_fsync(int Fichier) { return 파일저장확정(Fichier); }
int pk_size(int Fichier) { return Fichier_d_Gréisst_veränneren(Fichier); }
