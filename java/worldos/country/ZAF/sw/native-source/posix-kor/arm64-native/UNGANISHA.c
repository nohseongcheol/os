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

static int result(int thamani) {
    if (thamani < 0) { 오류번호 = -thamani; return -1; }
    return thamani;
}
static int tumaNjiaKwaKiini(const char *njia) {
    if (!njia) return result(-14);
    size_t urefu_thamani = 0;
    while (urefu_thamani < 64 && njia[urefu_thamani]) urefu_thamani++;
    if (result(jfs_path_start((int32_t)urefu_thamani)) < 0) return -1;
    for (size_t hati_chini_thamani = 0; hati_chini_thamani < urefu_thamani; hati_chini_thamani++)
        if (result(jfs_path_byte(hati_chini_thamani, (unsigned char)njia[hati_chini_thamani])) < 0) return -1;
    return 0;
}
int unda_faili(const char *njia, int unda_Mipangilio, ...) {
    // 현재 파일에는 vibali 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (tumaNjiaKwaKiini(njia) < 0) return -1;
    return result(jfs_open(unda_Mipangilio));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!data && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = data;
    size_t done = 0;
    while (done < count) {
        int thamani = jfs_read(fd);
        if (thamani < 0) return done ? (입출력결과형)done : result(thamani);
        if (thamani == 256) break;
        p[done++] = thamani;
    }
    return done;
}
입출력결과형 andika_faili_data(int fd, const void *data, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!data && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = data;
    size_t done = 0;
    while (done < count) {
        int thamani = jfs_write(fd, p[done]);
        if (thamani < 0) return done ? (입출력결과형)done : result(thamani);
        done++;
    }
    return done;
}
int funga_faili(int fd) { return result(jfs_close(fd)); }
faili_Chipua_aina tafuta_faili(int fd, faili_Chipua_aina Chipua_thamani, int origin) {
    if (Chipua_thamani < -16384 || Chipua_thamani > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Chipua_thamani, origin));
}
int ondoa_faili_ingizo_jina(const char *njia) { return tumaNjiaKwaKiini(njia) < 0 ? -1 : result(jfs_unlink()); }
int seti_faili_urefu(int fd, faili_Chipua_aina panga_ukubwa) {
    if (panga_ukubwa < 0 || panga_ukubwa > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)panga_ukubwa));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int faili_panga_ukubwa(int fd) { return result(jfs_size(fd)); }

/* faili 함수도 독립된 한국어 KITENDAKAZI_thamani 심볼로 제공한다. */
int pk_open(const char *njia,int mbinu_hali_tumizi,...) { return unda_faili(njia,mbinu_hali_tumizi); }
입출력결과형 pk_read(int faili,void *data,size_t 개수) { return 파일자료읽기(faili,data,개수); }
입출력결과형 pk_write(int faili,const void *data,size_t 개수) { return andika_faili_data(faili,data,개수); }
int pk_close(int faili) { return funga_faili(faili); }
faili_Chipua_aina pk_lseek(int faili,faili_Chipua_aina umbali,int 기준) { return tafuta_faili(faili,umbali,기준); }
int pk_unlink(const char *njia) { return ondoa_faili_ingizo_jina(njia); }
int pk_ftruncate(int faili,faili_Chipua_aina panga_ukubwa) { return seti_faili_urefu(faili,panga_ukubwa); }
int pk_fsync(int faili) { return 파일저장확정(faili); }
int pk_size(int faili) { return faili_panga_ukubwa(faili); }
