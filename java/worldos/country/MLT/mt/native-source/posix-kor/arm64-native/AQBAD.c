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
static int path_set(const char *mogħdija) {
    if (!mogħdija) return result(-14);
    size_t tul_VALUE = 0;
    while (tul_VALUE < 64 && mogħdija[tul_VALUE]) tul_VALUE++;
    if (result(jfs_path_start((int32_t)tul_VALUE)) < 0) return -1;
    for (size_t subscript_VALUE = 0; subscript_VALUE < tul_VALUE; subscript_VALUE++)
        if (result(jfs_path_byte(subscript_VALUE, (unsigned char)mogħdija[subscript_VALUE])) < 0) return -1;
    return 0;
}
int fetaħ_fajl(const char *mogħdija, int fetaħ_Settings, ...) {
    // 현재 파일에는 permessi 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(mogħdija) < 0) return -1;
    return result(jfs_open(fetaħ_Settings));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!data && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_pożizzjoni = data;
    size_t done = 0;
    while (done < byte_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        data_pożizzjoni[done++] = VALUE;
    }
    return done;
}
입출력결과형 kiteb_fajl_data(int fd, const void *data, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!data && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_pożizzjoni = data;
    size_t done = 0;
    while (done < byte_COUNT) {
        int VALUE = jfs_write(fd, data_pożizzjoni[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int agħlaq_fajl(int fd) { return result(jfs_close(fd)); }
fajl_OFFSET_TYPE fittex_fajl(int fd, fajl_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int neħħa_fajl_entrata_isem(const char *mogħdija) { return path_set(mogħdija) < 0 ? -1 : result(jfs_unlink()); }
int sett_fajl_tul(int fd, fajl_OFFSET_TYPE daqqas) {
    if (daqqas < 0 || daqqas > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)daqqas));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int fajl_daqqas(int fd) { return result(jfs_size(fd)); }

/* fajl 함수도 독립된 Malti FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *mogħdija,int metodu_MODE,...) { return fetaħ_fajl(mogħdija,metodu_MODE); }
입출력결과형 pk_read(int fajl,void *data,size_t element_COUNT) { return 파일자료읽기(fajl,data,element_COUNT); }
입출력결과형 pk_write(int fajl,const void *data,size_t element_COUNT) { return kiteb_fajl_data(fajl,data,element_COUNT); }
int pk_close(int fajl) { return agħlaq_fajl(fajl); }
fajl_OFFSET_TYPE pk_lseek(int fajl,fajl_OFFSET_TYPE 거리,int pprojetta_għerq) { return fittex_fajl(fajl,거리,pprojetta_għerq); }
int pk_unlink(const char *mogħdija) { return neħħa_fajl_entrata_isem(mogħdija); }
int pk_ftruncate(int fajl,fajl_OFFSET_TYPE daqqas) { return sett_fajl_tul(fajl,daqqas); }
int pk_fsync(int fajl) { return 파일저장확정(fajl); }
int pk_size(int fajl) { return fajl_daqqas(fajl); }
