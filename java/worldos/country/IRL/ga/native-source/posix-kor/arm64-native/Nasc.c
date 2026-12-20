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
static int path_set(const char *CONAIR) {
    if (!CONAIR) return result(-14);
    size_t fad_VALUE = 0;
    while (fad_VALUE < 64 && CONAIR[fad_VALUE]) fad_VALUE++;
    if (result(jfs_path_start((int32_t)fad_VALUE)) < 0) return -1;
    for (size_t foscript_VALUE = 0; foscript_VALUE < fad_VALUE; foscript_VALUE++)
        if (result(jfs_path_byte(foscript_VALUE, (unsigned char)CONAIR[foscript_VALUE])) < 0) return -1;
    return 0;
}
int oscail_comhad(const char *CONAIR, int oscail_Socruithe, ...) {
    // 현재 파일에는 ceadanna_rochtana 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(CONAIR) < 0) return -1;
    return result(jfs_open(oscail_Socruithe));
}
입출력결과형 파일자료읽기(int fd, void *sonraí, size_t beart_COUNT) {
    if (beart_COUNT > INTPTR_MAX) return result(-22);
    if (!sonraí && beart_COUNT) return result(-14);
    if (!beart_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *sonraí_suíomh = sonraí;
    size_t done = 0;
    while (done < beart_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        sonraí_suíomh[done++] = VALUE;
    }
    return done;
}
입출력결과형 scríobh_comhad_sonraí(int fd, const void *sonraí, size_t beart_COUNT) {
    if (beart_COUNT > INTPTR_MAX) return result(-22);
    if (!sonraí && beart_COUNT) return result(-14);
    if (!beart_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *sonraí_suíomh = sonraí;
    size_t done = 0;
    while (done < beart_COUNT) {
        int VALUE = jfs_write(fd, sonraí_suíomh[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int dún_comhad(int fd) { return result(jfs_close(fd)); }
comhad_OFFSET_TYPE lorg_comhad(int fd, comhad_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int bain_comhad_iontráil_ainm(const char *CONAIR) { return path_set(CONAIR) < 0 ? -1 : result(jfs_unlink()); }
int tacar_comhad_fad(int fd, comhad_OFFSET_TYPE Méid) {
    if (Méid < 0 || Méid > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Méid));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int comhad_socraigh_méid(int fd) { return result(jfs_size(fd)); }

/* Comhad 함수도 독립된 Gaeilge feidhm_VALUE 심볼로 제공한다. */
int pk_open(const char *CONAIR,int modh_mód,...) { return oscail_comhad(CONAIR,modh_mód); }
입출력결과형 pk_read(int Comhad,void *sonraí,size_t mír_COUNT) { return 파일자료읽기(Comhad,sonraí,mír_COUNT); }
입출력결과형 pk_write(int Comhad,const void *sonraí,size_t mír_COUNT) { return scríobh_comhad_sonraí(Comhad,sonraí,mír_COUNT); }
int pk_close(int Comhad) { return dún_comhad(Comhad); }
comhad_OFFSET_TYPE pk_lseek(int Comhad,comhad_OFFSET_TYPE achar,int teilgean_fréamh) { return lorg_comhad(Comhad,achar,teilgean_fréamh); }
int pk_unlink(const char *CONAIR) { return bain_comhad_iontráil_ainm(CONAIR); }
int pk_ftruncate(int Comhad,comhad_OFFSET_TYPE Méid) { return tacar_comhad_fad(Comhad,Méid); }
int pk_fsync(int Comhad) { return 파일저장확정(Comhad); }
int pk_size(int Comhad) { return comhad_socraigh_méid(Comhad); }
