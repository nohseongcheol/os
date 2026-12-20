#include "Soubor_ABI.h"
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

static int result(int HODNOTA) {
    if (HODNOTA < 0) { číslo_chyby = -HODNOTA; return -1; }
    return HODNOTA;
}
static int předatCestuJádru(const char *cesta_2) {
    if (!cesta_2) return result(-14);
    size_t délka_HODNOTA = 0;
    while (délka_HODNOTA < 64 && cesta_2[délka_HODNOTA]) délka_HODNOTA++;
    if (result(jfs_path_start((int32_t)délka_HODNOTA)) < 0) return -1;
    for (size_t dolní_index_HODNOTA = 0; dolní_index_HODNOTA < délka_HODNOTA; dolní_index_HODNOTA++)
        if (result(jfs_path_byte(dolní_index_HODNOTA, (unsigned char)cesta_2[dolní_index_HODNOTA])) < 0) return -1;
    return 0;
}
int otevřít_Soubor(const char *cesta_2, int otevřít_Nastavení, ...) {
    // dobrá_zboží 파일에는 oprávnění 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (předatCestuJádru(cesta_2) < 0) return -1;
    return result(jfs_open(otevřít_Nastavení));
}
입출력결과형 파일자료읽기(int Soubor_popisovač, void *data, size_t bajt_POČET) {
    if (bajt_POČET > INTPTR_MAX) return result(-22);
    if (!data && bajt_POČET) return result(-14);
    if (!bajt_POČET) return result(jfs_seek(Soubor_popisovač, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_pozice = data;
    size_t dokončeno_POČET = 0;
    while (dokončeno_POČET < bajt_POČET) {
        int HODNOTA = jfs_read(Soubor_popisovač);
        if (HODNOTA < 0) return dokončeno_POČET ? (입출력결과형)dokončeno_POČET : result(HODNOTA);
        if (HODNOTA == 256) break;
        data_pozice[dokončeno_POČET++] = HODNOTA;
    }
    return dokončeno_POČET;
}
입출력결과형 zápis_Soubor_data(int Soubor_popisovač, const void *data, size_t bajt_POČET) {
    if (bajt_POČET > INTPTR_MAX) return result(-22);
    if (!data && bajt_POČET) return result(-14);
    if (!bajt_POČET) return result(jfs_seek(Soubor_popisovač, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_pozice = data;
    size_t dokončeno_POČET = 0;
    while (dokončeno_POČET < bajt_POČET) {
        int HODNOTA = jfs_write(Soubor_popisovač, data_pozice[dokončeno_POČET]);
        if (HODNOTA < 0) return dokončeno_POČET ? (입출력결과형)dokončeno_POČET : result(HODNOTA);
        dokončeno_POČET++;
    }
    return dokončeno_POČET;
}
int Zavřít_Soubor(int Soubor_popisovač) { return result(jfs_close(Soubor_popisovač)); }
Soubor_POSUN_TYP hledat_Soubor(int Soubor_popisovač, Soubor_POSUN_TYP POSUN_HODNOTA, int hledat_origin) {
    if (POSUN_HODNOTA < -16384 || POSUN_HODNOTA > 16384) return result(-22);
    return result(jfs_seek(Soubor_popisovač, (int32_t)POSUN_HODNOTA, hledat_origin));
}
int odebrat_Soubor_položka_název(const char *cesta_2) { return předatCestuJádru(cesta_2) < 0 ? -1 : result(jfs_unlink()); }
int sada_Soubor_délka(int Soubor_popisovač, Soubor_POSUN_TYP Velikost) {
    if (Velikost < 0 || Velikost > 16384) return result(-22);
    return result(jfs_truncate(Soubor_popisovač, (int32_t)Velikost));
}
int zápis_Files(int Soubor_popisovač) {
    if (result(jfs_size(Soubor_popisovač)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 NEPRAVDA_HODNOTA 응답하지 않는다.
}
int velikost_souboru(int Soubor_popisovač) { return result(jfs_size(Soubor_popisovač)); }

/* název_souboru 함수도 독립된 čeština funkce_HODNOTA 심볼로 제공한다. */
int pk_open(const char *cesta_2,int metoda_MODE,...) { return otevřít_Soubor(cesta_2,metoda_MODE); }
입출력결과형 pk_read(int název_souboru,void *data,size_t zboží_POČET) { return 파일자료읽기(název_souboru,data,zboží_POČET); }
입출력결과형 pk_write(int název_souboru,const void *data,size_t zboží_POČET) { return zápis_Soubor_data(název_souboru,data,zboží_POČET); }
int pk_close(int název_souboru) { return Zavřít_Soubor(název_souboru); }
Soubor_POSUN_TYP pk_lseek(int název_souboru,Soubor_POSUN_TYP vzdálenost,int akce_kořen) { return hledat_Soubor(název_souboru,vzdálenost,akce_kořen); }
int pk_unlink(const char *cesta_2) { return odebrat_Soubor_položka_název(cesta_2); }
int pk_ftruncate(int název_souboru,Soubor_POSUN_TYP Velikost) { return sada_Soubor_délka(název_souboru,Velikost); }
int pk_fsync(int název_souboru) { return zápis_Files(název_souboru); }
int pk_size(int název_souboru) { return velikost_souboru(název_souboru); }
