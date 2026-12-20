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

static int result(int balio) {
    if (balio < 0) { errorearen_zenbaki = -balio; return -1; }
    return balio;
}
static int bidaliBideaNukleora(const char *Bide_izena) {
    if (!Bide_izena) return result(-14);
    size_t luzera_balio = 0;
    while (luzera_balio < 64 && Bide_izena[luzera_balio]) luzera_balio++;
    if (result(jfs_path_start((int32_t)luzera_balio)) < 0) return -1;
    for (size_t azpiindize_balio = 0; azpiindize_balio < luzera_balio; azpiindize_balio++)
        if (result(jfs_path_byte(azpiindize_balio, (unsigned char)Bide_izena[azpiindize_balio])) < 0) return -1;
    return 0;
}
int ireki_fitxategi(const char *Bide_izena, int ireki_Ezarpenak, ...) {
    // 현재 파일에는 baimenak 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (bidaliBideaNukleora(Bide_izena) < 0) return -1;
    return result(jfs_open(ireki_Ezarpenak));
}
입출력결과형 파일자료읽기(int fd, void *datuak, size_t byte_ZENBATU) {
    if (byte_ZENBATU > INTPTR_MAX) return result(-22);
    if (!datuak && byte_ZENBATU) return result(-14);
    if (!byte_ZENBATU) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *datuak_kargu = datuak;
    size_t Osatutakoak_ZENBATU = 0;
    while (Osatutakoak_ZENBATU < byte_ZENBATU) {
        int balio = jfs_read(fd);
        if (balio < 0) return Osatutakoak_ZENBATU ? (입출력결과형)Osatutakoak_ZENBATU : result(balio);
        if (balio == 256) break;
        datuak_kargu[Osatutakoak_ZENBATU++] = balio;
    }
    return Osatutakoak_ZENBATU;
}
입출력결과형 idatzi_fitxategi_datuak(int fd, const void *datuak, size_t byte_ZENBATU) {
    if (byte_ZENBATU > INTPTR_MAX) return result(-22);
    if (!datuak && byte_ZENBATU) return result(-14);
    if (!byte_ZENBATU) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *datuak_kargu = datuak;
    size_t Osatutakoak_ZENBATU = 0;
    while (Osatutakoak_ZENBATU < byte_ZENBATU) {
        int balio = jfs_write(fd, datuak_kargu[Osatutakoak_ZENBATU]);
        if (balio < 0) return Osatutakoak_ZENBATU ? (입출력결과형)Osatutakoak_ZENBATU : result(balio);
        Osatutakoak_ZENBATU++;
    }
    return Osatutakoak_ZENBATU;
}
int itxi_fitxategi(int fd) { return result(jfs_close(fd)); }
fitxategi_Geruzak_MOTA bilatu_fitxategi(int fd, fitxategi_Geruzak_MOTA Geruzak_balio, int origin) {
    if (Geruzak_balio < -16384 || Geruzak_balio > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Geruzak_balio, origin));
}
int kendu_fitxategi_sarrera_izen(const char *Bide_izena) { return bidaliBideaNukleora(Bide_izena) < 0 ? -1 : result(jfs_unlink()); }
int sorta_fitxategi_luzera(int fd, fitxategi_Geruzak_MOTA Tamaina) {
    if (Tamaina < 0 || Tamaina > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Tamaina));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALTSUA_balio 응답하지 않는다.
}
int 파일크기(int fd) { return result(jfs_size(fd)); }

/* Fitxategia 함수도 독립된 Euskara FUNTZIOA_balio 심볼로 제공한다. */
int pk_open(const char *Bide_izena,int 방식,...) { return ireki_fitxategi(Bide_izena,방식); }
입출력결과형 pk_read(int Fitxategia,void *datuak,size_t elementu_ZENBATU) { return 파일자료읽기(Fitxategia,datuak,elementu_ZENBATU); }
입출력결과형 pk_write(int Fitxategia,const void *datuak,size_t elementu_ZENBATU) { return idatzi_fitxategi_datuak(Fitxategia,datuak,elementu_ZENBATU); }
int pk_close(int Fitxategia) { return itxi_fitxategi(Fitxategia); }
fitxategi_Geruzak_MOTA pk_lseek(int Fitxategia,fitxategi_Geruzak_MOTA distantzia,int Project_erro) { return bilatu_fitxategi(Fitxategia,distantzia,Project_erro); }
int pk_unlink(const char *Bide_izena) { return kendu_fitxategi_sarrera_izen(Bide_izena); }
int pk_ftruncate(int Fitxategia,fitxategi_Geruzak_MOTA Tamaina) { return sorta_fitxategi_luzera(Fitxategia,Tamaina); }
int pk_fsync(int Fitxategia) { return 파일저장확정(Fitxategia); }
int pk_size(int Fitxategia) { return 파일크기(Fitxategia); }
