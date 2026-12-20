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
    if (VALUE < 0) { număr_de_eroare = -VALUE; return -1; }
    return VALUE;
}
static int transmiteCaleaNucleului(const char *Cale) {
    if (!Cale) return result(-14);
    size_t lungime_VALUE = 0;
    while (lungime_VALUE < 64 && Cale[lungime_VALUE]) lungime_VALUE++;
    if (result(jfs_path_start((int32_t)lungime_VALUE)) < 0) return -1;
    for (size_t indice_VALUE = 0; indice_VALUE < lungime_VALUE; indice_VALUE++)
        if (result(jfs_path_byte(indice_VALUE, (unsigned char)Cale[indice_VALUE])) < 0) return -1;
    return 0;
}
int crea_Fișier(const char *Cale, int crea_Setări, ...) {
    // curent_element 파일에는 permisiuni 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (transmiteCaleaNucleului(Cale) < 0) return -1;
    return result(jfs_open(crea_Setări));
}
입출력결과형 파일자료읽기(int fd, void *date, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!date && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *date_poziție = date;
    size_t Finalizate_COUNT = 0;
    while (Finalizate_COUNT < byte_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return Finalizate_COUNT ? (입출력결과형)Finalizate_COUNT : result(VALUE);
        if (VALUE == 256) break;
        date_poziție[Finalizate_COUNT++] = VALUE;
    }
    return Finalizate_COUNT;
}
입출력결과형 scriere_Fișier_date(int fd, const void *date, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!date && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *date_poziție = date;
    size_t Finalizate_COUNT = 0;
    while (Finalizate_COUNT < byte_COUNT) {
        int VALUE = jfs_write(fd, date_poziție[Finalizate_COUNT]);
        if (VALUE < 0) return Finalizate_COUNT ? (입출력결과형)Finalizate_COUNT : result(VALUE);
        Finalizate_COUNT++;
    }
    return Finalizate_COUNT;
}
int închide_Fișier(int fd) { return result(jfs_close(fd)); }
Fișier_OFFSET_Tip căuta_Fișier(int fd, Fișier_OFFSET_Tip OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int elimina_Fișier_intrare_nume(const char *Cale) { return transmiteCaleaNucleului(Cale) < 0 ? -1 : result(jfs_unlink()); }
int set_Fișier_lungime(int fd, Fișier_OFFSET_Tip Mărime) {
    if (Mărime < 0 || Mărime > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Mărime));
}
int comitere_Fișiere(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int dimensiune_fișier(int fd) { return result(jfs_size(fd)); }

/* Fișier 함수도 독립된 Română funcție_VALUE 심볼로 제공한다. */
int pk_open(const char *Cale,int metodă_mod,...) { return crea_Fișier(Cale,metodă_mod); }
입출력결과형 pk_read(int Fișier,void *date,size_t element_COUNT) { return 파일자료읽기(Fișier,date,element_COUNT); }
입출력결과형 pk_write(int Fișier,const void *date,size_t element_COUNT) { return scriere_Fișier_date(Fișier,date,element_COUNT); }
int pk_close(int Fișier) { return închide_Fișier(Fișier); }
Fișier_OFFSET_Tip pk_lseek(int Fișier,Fișier_OFFSET_Tip distanță,int Project_rădăcină) { return căuta_Fișier(Fișier,distanță,Project_rădăcină); }
int pk_unlink(const char *Cale) { return elimina_Fișier_intrare_nume(Cale); }
int pk_ftruncate(int Fișier,Fișier_OFFSET_Tip Mărime) { return set_Fișier_lungime(Fișier,Mărime); }
int pk_fsync(int Fișier) { return comitere_Fișiere(Fișier); }
int pk_size(int Fișier) { return dimensiune_fișier(Fișier); }
