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
    if (VALUE < 0) { chybové_číslo = -VALUE; return -1; }
    return VALUE;
}
static int odovzdaťCestuJadru(const char *Cesta) {
    if (!Cesta) return result(-14);
    size_t dĺžka_VALUE = 0;
    while (dĺžka_VALUE < 64 && Cesta[dĺžka_VALUE]) dĺžka_VALUE++;
    if (result(jfs_path_start((int32_t)dĺžka_VALUE)) < 0) return -1;
    for (size_t dolný_index_VALUE = 0; dolný_index_VALUE < dĺžka_VALUE; dolný_index_VALUE++)
        if (result(jfs_path_byte(dolný_index_VALUE, (unsigned char)Cesta[dolný_index_VALUE])) < 0) return -1;
    return 0;
}
int otvoriť_Súbor(const char *Cesta, int otvoriť_Nastavenia, ...) {
    // v_termíne_splatnosti_položka 파일에는 povolenia 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (odovzdaťCestuJadru(Cesta) < 0) return -1;
    return result(jfs_open(otvoriť_Nastavenia));
}
입출력결과형 파일자료읽기(int fd, void *údaje, size_t Byte_COUNT) {
    if (Byte_COUNT > INTPTR_MAX) return result(-22);
    if (!údaje && Byte_COUNT) return result(-14);
    if (!Byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *údaje_pozícia = údaje;
    size_t Dokončené_úlohy_COUNT = 0;
    while (Dokončené_úlohy_COUNT < Byte_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return Dokončené_úlohy_COUNT ? (입출력결과형)Dokončené_úlohy_COUNT : result(VALUE);
        if (VALUE == 256) break;
        údaje_pozícia[Dokončené_úlohy_COUNT++] = VALUE;
    }
    return Dokončené_úlohy_COUNT;
}
입출력결과형 zapísať_Súbor_údaje(int fd, const void *údaje, size_t Byte_COUNT) {
    if (Byte_COUNT > INTPTR_MAX) return result(-22);
    if (!údaje && Byte_COUNT) return result(-14);
    if (!Byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *údaje_pozícia = údaje;
    size_t Dokončené_úlohy_COUNT = 0;
    while (Dokončené_úlohy_COUNT < Byte_COUNT) {
        int VALUE = jfs_write(fd, údaje_pozícia[Dokončené_úlohy_COUNT]);
        if (VALUE < 0) return Dokončené_úlohy_COUNT ? (입출력결과형)Dokončené_úlohy_COUNT : result(VALUE);
        Dokončené_úlohy_COUNT++;
    }
    return Dokončené_úlohy_COUNT;
}
int Zavrieť_Súbor(int fd) { return result(jfs_close(fd)); }
Súbor_Posun_Typ hľadať_Súbor(int fd, Súbor_Posun_Typ Posun_VALUE, int origin) {
    if (Posun_VALUE < -16384 || Posun_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Posun_VALUE, origin));
}
int odobrať_Súbor_položka_názov(const char *Cesta) { return odovzdaťCestuJadru(Cesta) < 0 ? -1 : result(jfs_unlink()); }
int množina_Súbor_dĺžka(int fd, Súbor_Posun_Typ Veľkosť) {
    if (Veľkosť < 0 || Veľkosť > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Veľkosť));
}
int potvrdenie_ukladací_priestor_súborov(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int veľkosť_súboru(int fd) { return result(jfs_size(fd)); }

/* Súbor 함수도 독립된 Slovenský funkcia_VALUE 심볼로 제공한다. */
int pk_open(const char *Cesta,int metóda_MODE,...) { return otvoriť_Súbor(Cesta,metóda_MODE); }
입출력결과형 pk_read(int Súbor,void *údaje,size_t položka_COUNT) { return 파일자료읽기(Súbor,údaje,položka_COUNT); }
입출력결과형 pk_write(int Súbor,const void *údaje,size_t položka_COUNT) { return zapísať_Súbor_údaje(Súbor,údaje,položka_COUNT); }
int pk_close(int Súbor) { return Zavrieť_Súbor(Súbor); }
Súbor_Posun_Typ pk_lseek(int Súbor,Súbor_Posun_Typ vzdialenosť,int akcia_koreň) { return hľadať_Súbor(Súbor,vzdialenosť,akcia_koreň); }
int pk_unlink(const char *Cesta) { return odobrať_Súbor_položka_názov(Cesta); }
int pk_ftruncate(int Súbor,Súbor_Posun_Typ Veľkosť) { return množina_Súbor_dĺžka(Súbor,Veľkosť); }
int pk_fsync(int Súbor) { return potvrdenie_ukladací_priestor_súborov(Súbor); }
int pk_size(int Súbor) { return veľkosť_súboru(Súbor); }
