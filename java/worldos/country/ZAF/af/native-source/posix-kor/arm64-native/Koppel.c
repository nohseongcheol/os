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
static int stuurPadNaKern(const char *Pad) {
    if (!Pad) return result(-14);
    size_t lengte_VALUE = 0;
    while (lengte_VALUE < 64 && Pad[lengte_VALUE]) lengte_VALUE++;
    if (result(jfs_path_start((int32_t)lengte_VALUE)) < 0) return -1;
    for (size_t voetskrif_VALUE = 0; voetskrif_VALUE < lengte_VALUE; voetskrif_VALUE++)
        if (result(jfs_path_byte(voetskrif_VALUE, (unsigned char)Pad[voetskrif_VALUE])) < 0) return -1;
    return 0;
}
int skep_lêer(const char *Pad, int skep_Instellings, ...) {
    // 현재 파일에는 toestemmings 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (stuurPadNaKern(Pad) < 0) return -1;
    return result(jfs_open(skep_Instellings));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t greep_COUNT) {
    if (greep_COUNT > INTPTR_MAX) return result(-22);
    if (!data && greep_COUNT) return result(-14);
    if (!greep_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_plaas = data;
    size_t done = 0;
    while (done < greep_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        data_plaas[done++] = VALUE;
    }
    return done;
}
입출력결과형 skryf_lêer_data(int fd, const void *data, size_t greep_COUNT) {
    if (greep_COUNT > INTPTR_MAX) return result(-22);
    if (!data && greep_COUNT) return result(-14);
    if (!greep_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_plaas = data;
    size_t done = 0;
    while (done < greep_COUNT) {
        int VALUE = jfs_write(fd, data_plaas[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int sluit_lêer(int fd) { return result(jfs_close(fd)); }
lêer_OFFSET_TYPE soek_lêer(int fd, lêer_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int verwyder_lêer_inskrywing_naam(const char *Pad) { return stuurPadNaKern(Pad) < 0 ? -1 : result(jfs_unlink()); }
int stel_lêer_lengte(int fd, lêer_OFFSET_TYPE Grootte) {
    if (Grootte < 0 || Grootte > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Grootte));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int lêer_verstel(int fd) { return result(jfs_size(fd)); }

/* Lêer 함수도 독립된 한국어 funksie_VALUE 심볼로 제공한다. */
int pk_open(const char *Pad,int metode_MODE,...) { return skep_lêer(Pad,metode_MODE); }
입출력결과형 pk_read(int Lêer,void *data,size_t item_COUNT) { return 파일자료읽기(Lêer,data,item_COUNT); }
입출력결과형 pk_write(int Lêer,const void *data,size_t item_COUNT) { return skryf_lêer_data(Lêer,data,item_COUNT); }
int pk_close(int Lêer) { return sluit_lêer(Lêer); }
lêer_OFFSET_TYPE pk_lseek(int Lêer,lêer_OFFSET_TYPE afstand,int Project_wortel) { return soek_lêer(Lêer,afstand,Project_wortel); }
int pk_unlink(const char *Pad) { return verwyder_lêer_inskrywing_naam(Pad); }
int pk_ftruncate(int Lêer,lêer_OFFSET_TYPE Grootte) { return stel_lêer_lengte(Lêer,Grootte); }
int pk_fsync(int Lêer) { return 파일저장확정(Lêer); }
int pk_size(int Lêer) { return lêer_verstel(Lêer); }
