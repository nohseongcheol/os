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

static int result(int uara) {
    if (uara < 0) { 오류번호 = -uara; return -1; }
    return uara;
}
static int path_set(const char *ara) {
    if (!ara) return result(-14);
    size_t roa_uara = 0;
    while (roa_uara < 64 && ara[roa_uara]) roa_uara++;
    if (result(jfs_path_start((int32_t)roa_uara)) < 0) return -1;
    for (size_t hauraro_uara = 0; hauraro_uara < roa_uara; hauraro_uara++)
        if (result(jfs_path_byte(hauraro_uara, (unsigned char)ara[hauraro_uara])) < 0) return -1;
    return 0;
}
int tiwhikete_kōnae(const char *ara, int tiwhikete_Ngā_Tautuhinga, ...) {
    // 현재 파일에는 whakaaetanga 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ara) < 0) return -1;
    return result(jfs_open(tiwhikete_Ngā_Tautuhinga));
}
입출력결과형 파일자료읽기(int fd, void *raraunga, size_t paita_COUNT) {
    if (paita_COUNT > INTPTR_MAX) return result(-22);
    if (!raraunga && paita_COUNT) return result(-14);
    if (!paita_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *raraunga_tūranga = raraunga;
    size_t done = 0;
    while (done < paita_COUNT) {
        int uara = jfs_read(fd);
        if (uara < 0) return done ? (입출력결과형)done : result(uara);
        if (uara == 256) break;
        raraunga_tūranga[done++] = uara;
    }
    return done;
}
입출력결과형 tuhi_kōnae_raraunga(int fd, const void *raraunga, size_t paita_COUNT) {
    if (paita_COUNT > INTPTR_MAX) return result(-22);
    if (!raraunga && paita_COUNT) return result(-14);
    if (!paita_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *raraunga_tūranga = raraunga;
    size_t done = 0;
    while (done < paita_COUNT) {
        int uara = jfs_write(fd, raraunga_tūranga[done]);
        if (uara < 0) return done ? (입출력결과형)done : result(uara);
        done++;
    }
    return done;
}
int kati_kōnae(int fd) { return result(jfs_close(fd)); }
kōnae_OFFSET_TYPE kimi_kōnae(int fd, kōnae_OFFSET_TYPE OFFSET_uara, int origin) {
    if (OFFSET_uara < -16384 || OFFSET_uara > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_uara, origin));
}
int tango_kōnae_tāurunga_ingoa(const char *ara) { return path_set(ara) < 0 ? -1 : result(jfs_unlink()); }
int huinga_kōnae_roa(int fd, kōnae_OFFSET_TYPE rahi) {
    if (rahi < 0 || rahi > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)rahi));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_uara 응답하지 않는다.
}
int kōnae_rahi(int fd) { return result(jfs_size(fd)); }

/* Kōnae 함수도 독립된 Reo_Māori TAUMAHI_uara 심볼로 제공한다. */
int pk_open(const char *ara,int aratuka_MODE,...) { return tiwhikete_kōnae(ara,aratuka_MODE); }
입출력결과형 pk_read(int Kōnae,void *raraunga,size_t tuemi_COUNT) { return 파일자료읽기(Kōnae,raraunga,tuemi_COUNT); }
입출력결과형 pk_write(int Kōnae,const void *raraunga,size_t tuemi_COUNT) { return tuhi_kōnae_raraunga(Kōnae,raraunga,tuemi_COUNT); }
int pk_close(int Kōnae) { return kati_kōnae(Kōnae); }
kōnae_OFFSET_TYPE pk_lseek(int Kōnae,kōnae_OFFSET_TYPE mataratanga,int whakaatu_pūtake) { return kimi_kōnae(Kōnae,mataratanga,whakaatu_pūtake); }
int pk_unlink(const char *ara) { return tango_kōnae_tāurunga_ingoa(ara); }
int pk_ftruncate(int Kōnae,kōnae_OFFSET_TYPE rahi) { return huinga_kōnae_roa(Kōnae,rahi); }
int pk_fsync(int Kōnae) { return 파일저장확정(Kōnae); }
int pk_size(int Kōnae) { return kōnae_rahi(Kōnae); }
