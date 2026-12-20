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
static int path_set(const char *POZICIONI) {
    if (!POZICIONI) return result(-14);
    size_t gjatësi_VALUE = 0;
    while (gjatësi_VALUE < 64 && POZICIONI[gjatësi_VALUE]) gjatësi_VALUE++;
    if (result(jfs_path_start((int32_t)gjatësi_VALUE)) < 0) return -1;
    for (size_t shkrim_i_poshtëm_VALUE = 0; shkrim_i_poshtëm_VALUE < gjatësi_VALUE; shkrim_i_poshtëm_VALUE++)
        if (result(jfs_path_byte(shkrim_i_poshtëm_VALUE, (unsigned char)POZICIONI[shkrim_i_poshtëm_VALUE])) < 0) return -1;
    return 0;
}
int hap_skedar(const char *POZICIONI, int hap_cilësimet, ...) {
    // 현재 파일에는 autorizime 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(POZICIONI) < 0) return -1;
    return result(jfs_open(hap_cilësimet));
}
입출력결과형 파일자료읽기(int fd, void *të_dhëna, size_t bajt_COUNT) {
    if (bajt_COUNT > INTPTR_MAX) return result(-22);
    if (!të_dhëna && bajt_COUNT) return result(-14);
    if (!bajt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *të_dhëna_pozicioni = të_dhëna;
    size_t done = 0;
    while (done < bajt_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        të_dhëna_pozicioni[done++] = VALUE;
    }
    return done;
}
입출력결과형 shkruaj_skedar_të_dhëna(int fd, const void *të_dhëna, size_t bajt_COUNT) {
    if (bajt_COUNT > INTPTR_MAX) return result(-22);
    if (!të_dhëna && bajt_COUNT) return result(-14);
    if (!bajt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *të_dhëna_pozicioni = të_dhëna;
    size_t done = 0;
    while (done < bajt_COUNT) {
        int VALUE = jfs_write(fd, të_dhëna_pozicioni[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int mbyll_skedar(int fd) { return result(jfs_close(fd)); }
skedar_OFFSET_TYPE kërko_skedar(int fd, skedar_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int heq_skedar_futje_emër(const char *POZICIONI) { return path_set(POZICIONI) < 0 ? -1 : result(jfs_unlink()); }
int bashkësi_skedar_gjatësi(int fd, skedar_OFFSET_TYPE Madhësi) {
    if (Madhësi < 0 || Madhësi > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Madhësi));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int skedar_ndryshoj_përmasat(int fd) { return result(jfs_size(fd)); }

/* Kartelë 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *POZICIONI,int metoda_MODE,...) { return hap_skedar(POZICIONI,metoda_MODE); }
입출력결과형 pk_read(int Kartelë,void *të_dhëna,size_t njësi_COUNT) { return 파일자료읽기(Kartelë,të_dhëna,njësi_COUNT); }
입출력결과형 pk_write(int Kartelë,const void *të_dhëna,size_t njësi_COUNT) { return shkruaj_skedar_të_dhëna(Kartelë,të_dhëna,njësi_COUNT); }
int pk_close(int Kartelë) { return mbyll_skedar(Kartelë); }
skedar_OFFSET_TYPE pk_lseek(int Kartelë,skedar_OFFSET_TYPE distancë,int Project_rrënjë) { return kërko_skedar(Kartelë,distancë,Project_rrënjë); }
int pk_unlink(const char *POZICIONI) { return heq_skedar_futje_emër(POZICIONI); }
int pk_ftruncate(int Kartelë,skedar_OFFSET_TYPE Madhësi) { return bashkësi_skedar_gjatësi(Kartelë,Madhësi); }
int pk_fsync(int Kartelë) { return 파일저장확정(Kartelë); }
int pk_size(int Kartelë) { return skedar_ndryshoj_përmasat(Kartelë); }
