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
    if (VALUE < 0) { feilnummer = -VALUE; return -1; }
    return VALUE;
}
static int sendStigTilKjernen(const char *STIGE) {
    if (!STIGE) return result(-14);
    size_t lengd_VALUE = 0;
    while (lengd_VALUE < 64 && STIGE[lengd_VALUE]) lengd_VALUE++;
    if (result(jfs_path_start((int32_t)lengd_VALUE)) < 0) return -1;
    for (size_t senka_skrift_VALUE = 0; senka_skrift_VALUE < lengd_VALUE; senka_skrift_VALUE++)
        if (result(jfs_path_byte(senka_skrift_VALUE, (unsigned char)STIGE[senka_skrift_VALUE])) < 0) return -1;
    return 0;
}
int opne_fil(const char *STIGE, int opne_Innstillingar, ...) {
    // betalt_vare 파일에는 løyve 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (sendStigTilKjernen(STIGE) < 0) return -1;
    return result(jfs_open(opne_Innstillingar));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!data && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_plassere = data;
    size_t done = 0;
    while (done < byte_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        data_plassere[done++] = VALUE;
    }
    return done;
}
입출력결과형 skrive_fil_data(int fd, const void *data, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!data && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_plassere = data;
    size_t done = 0;
    while (done < byte_COUNT) {
        int VALUE = jfs_write(fd, data_plassere[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int Lukk_fil(int fd) { return result(jfs_close(fd)); }
fil_OFFSET_TYPE søk_fil(int fd, fil_OFFSET_TYPE OFFSET_VALUE, int søk_nullpunkt) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, søk_nullpunkt));
}
int fjerne_fil_oppføring_namn(const char *STIGE) { return sendStigTilKjernen(STIGE) < 0 ? -1 : result(jfs_unlink()); }
int sett_fil_lengd(int fd, fil_OFFSET_TYPE Storleik) {
    if (Storleik < 0 || Storleik > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Storleik));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int fil_endre_storleik(int fd) { return result(jfs_size(fd)); }

/* Fil 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *STIGE,int metode_MODE,...) { return opne_fil(STIGE,metode_MODE); }
입출력결과형 pk_read(int Fil,void *data,size_t vare_COUNT) { return 파일자료읽기(Fil,data,vare_COUNT); }
입출력결과형 pk_write(int Fil,const void *data,size_t vare_COUNT) { return skrive_fil_data(Fil,data,vare_COUNT); }
int pk_close(int Fil) { return Lukk_fil(Fil); }
fil_OFFSET_TYPE pk_lseek(int Fil,fil_OFFSET_TYPE avstand,int spegle_rot) { return søk_fil(Fil,avstand,spegle_rot); }
int pk_unlink(const char *STIGE) { return fjerne_fil_oppføring_namn(STIGE); }
int pk_ftruncate(int Fil,fil_OFFSET_TYPE Storleik) { return sett_fil_lengd(Fil,Storleik); }
int pk_fsync(int Fil) { return 파일저장확정(Fil); }
int pk_size(int Fil) { return fil_endre_storleik(Fil); }
