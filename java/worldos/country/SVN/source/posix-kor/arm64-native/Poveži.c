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
    if (VALUE < 0) { številka_napake = -VALUE; return -1; }
    return VALUE;
}
static int posredujPotJedru(const char *POT) {
    if (!POT) return result(-14);
    size_t length = 0;
    while (length < 64 && POT[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t podpisano_VALUE = 0; podpisano_VALUE < length; podpisano_VALUE++)
        if (result(jfs_path_byte(podpisano_VALUE, (unsigned char)POT[podpisano_VALUE])) < 0) return -1;
    return 0;
}
int odprto_Datoteka(const char *POT, int odprto_Nastavitve, ...) {
    // sprotno_element 파일에는 dovoljenja 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (posredujPotJedru(POT) < 0) return -1;
    return result(jfs_open(odprto_Nastavitve));
}
입출력결과형 파일자료읽기(int fd, void *podatki, size_t bajt_COUNT) {
    if (bajt_COUNT > INTPTR_MAX) return result(-22);
    if (!podatki && bajt_COUNT) return result(-14);
    if (!bajt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *podatki_položaj = podatki;
    size_t Dokončano_COUNT = 0;
    while (Dokončano_COUNT < bajt_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return Dokončano_COUNT ? (입출력결과형)Dokončano_COUNT : result(VALUE);
        if (VALUE == 256) break;
        podatki_položaj[Dokončano_COUNT++] = VALUE;
    }
    return Dokončano_COUNT;
}
입출력결과형 pisati_Datoteka_podatki(int fd, const void *podatki, size_t bajt_COUNT) {
    if (bajt_COUNT > INTPTR_MAX) return result(-22);
    if (!podatki && bajt_COUNT) return result(-14);
    if (!bajt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *podatki_položaj = podatki;
    size_t Dokončano_COUNT = 0;
    while (Dokončano_COUNT < bajt_COUNT) {
        int VALUE = jfs_write(fd, podatki_položaj[Dokončano_COUNT]);
        if (VALUE < 0) return Dokončano_COUNT ? (입출력결과형)Dokončano_COUNT : result(VALUE);
        Dokončano_COUNT++;
    }
    return Dokončano_COUNT;
}
int Zapri_Datoteka(int fd) { return result(jfs_close(fd)); }
Datoteka_odmik_Tip iskati_Datoteka(int fd, Datoteka_odmik_Tip odmik_VALUE, int origin) {
    if (odmik_VALUE < -16384 || odmik_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)odmik_VALUE, origin));
}
int odstraniti_Datoteka_vnos_ime(const char *POT) { return posredujPotJedru(POT) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, Datoteka_odmik_Tip Velikost) {
    if (Velikost < 0 || Velikost > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Velikost));
}
int potrjevanje_datotečna_shramba(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int velikost_datoteke(int fd) { return result(jfs_size(fd)); }

/* Datoteka 함수도 독립된 slovenščina FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *POT,int metoda_MODE,...) { return odprto_Datoteka(POT,metoda_MODE); }
입출력결과형 pk_read(int Datoteka,void *podatki,size_t element_COUNT) { return 파일자료읽기(Datoteka,podatki,element_COUNT); }
입출력결과형 pk_write(int Datoteka,const void *podatki,size_t element_COUNT) { return pisati_Datoteka_podatki(Datoteka,podatki,element_COUNT); }
int pk_close(int Datoteka) { return Zapri_Datoteka(Datoteka); }
Datoteka_odmik_Tip pk_lseek(int Datoteka,Datoteka_odmik_Tip oddaljenost,int pobuda_koren) { return iskati_Datoteka(Datoteka,oddaljenost,pobuda_koren); }
int pk_unlink(const char *POT) { return odstraniti_Datoteka_vnos_ime(POT); }
int pk_ftruncate(int Datoteka,Datoteka_odmik_Tip Velikost) { return 파일길이정하기(Datoteka,Velikost); }
int pk_fsync(int Datoteka) { return potrjevanje_datotečna_shramba(Datoteka); }
int pk_size(int Datoteka) { return velikost_datoteke(Datoteka); }
