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
    if (VALUE < 0) { villa_númer = -VALUE; return -1; }
    return VALUE;
}
static int path_set(const char *SLÓÐ) {
    if (!SLÓÐ) return result(-14);
    size_t lengd_VALUE = 0;
    while (lengd_VALUE < 64 && SLÓÐ[lengd_VALUE]) lengd_VALUE++;
    if (result(jfs_path_start((int32_t)lengd_VALUE)) < 0) return -1;
    for (size_t hnéletur_VALUE = 0; hnéletur_VALUE < lengd_VALUE; hnéletur_VALUE++)
        if (result(jfs_path_byte(hnéletur_VALUE, (unsigned char)SLÓÐ[hnéletur_VALUE])) < 0) return -1;
    return 0;
}
int opið_skrá(const char *SLÓÐ, int opið_Stillingar, ...) {
    // 현재 파일에는 heimildir 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(SLÓÐ) < 0) return -1;
    return result(jfs_open(opið_Stillingar));
}
입출력결과형 파일자료읽기(int fd, void *gögn, size_t bæti_COUNT) {
    if (bæti_COUNT > INTPTR_MAX) return result(-22);
    if (!gögn && bæti_COUNT) return result(-14);
    if (!bæti_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *gögn_staða = gögn;
    size_t lokið_COUNT = 0;
    while (lokið_COUNT < bæti_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return lokið_COUNT ? (입출력결과형)lokið_COUNT : result(VALUE);
        if (VALUE == 256) break;
        gögn_staða[lokið_COUNT++] = VALUE;
    }
    return lokið_COUNT;
}
입출력결과형 skrifa_skrá_gögn(int fd, const void *gögn, size_t bæti_COUNT) {
    if (bæti_COUNT > INTPTR_MAX) return result(-22);
    if (!gögn && bæti_COUNT) return result(-14);
    if (!bæti_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *gögn_staða = gögn;
    size_t lokið_COUNT = 0;
    while (lokið_COUNT < bæti_COUNT) {
        int VALUE = jfs_write(fd, gögn_staða[lokið_COUNT]);
        if (VALUE < 0) return lokið_COUNT ? (입출력결과형)lokið_COUNT : result(VALUE);
        lokið_COUNT++;
    }
    return lokið_COUNT;
}
int loka_skrá(int fd) { return result(jfs_close(fd)); }
skrá_OFFSET_TYPE leita_skrá(int fd, skrá_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int fjarlægja_skrá_færsla_heiti(const char *SLÓÐ) { return path_set(SLÓÐ) < 0 ? -1 : result(jfs_unlink()); }
int sett_skrá_lengd(int fd, skrá_OFFSET_TYPE Stærð) {
    if (Stærð < 0 || Stærð > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Stærð));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int skrá_breyta_stærð(int fd) { return result(jfs_size(fd)); }

/* Skrá 함수도 독립된 Íslenska fall_VALUE 심볼로 제공한다. */
int pk_open(const char *SLÓÐ,int aðferð_MODE,...) { return opið_skrá(SLÓÐ,aðferð_MODE); }
입출력결과형 pk_read(int Skrá,void *gögn,size_t vara_COUNT) { return 파일자료읽기(Skrá,gögn,vara_COUNT); }
입출력결과형 pk_write(int Skrá,const void *gögn,size_t vara_COUNT) { return skrifa_skrá_gögn(Skrá,gögn,vara_COUNT); }
int pk_close(int Skrá) { return loka_skrá(Skrá); }
skrá_OFFSET_TYPE pk_lseek(int Skrá,skrá_OFFSET_TYPE fjarlægð,int verk_rót) { return leita_skrá(Skrá,fjarlægð,verk_rót); }
int pk_unlink(const char *SLÓÐ) { return fjarlægja_skrá_færsla_heiti(SLÓÐ); }
int pk_ftruncate(int Skrá,skrá_OFFSET_TYPE Stærð) { return sett_skrá_lengd(Skrá,Stærð); }
int pk_fsync(int Skrá) { return 파일저장확정(Skrá); }
int pk_size(int Skrá) { return skrá_breyta_stærð(Skrá); }
