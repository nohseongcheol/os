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
static int path_set(const char *yo_l) {
    if (!yo_l) return result(-14);
    size_t uzunlik_VALUE = 0;
    while (uzunlik_VALUE < 64 && yo_l[uzunlik_VALUE]) uzunlik_VALUE++;
    if (result(jfs_path_start((int32_t)uzunlik_VALUE)) < 0) return -1;
    for (size_t satr_osti_VALUE = 0; satr_osti_VALUE < uzunlik_VALUE; satr_osti_VALUE++)
        if (result(jfs_path_byte(satr_osti_VALUE, (unsigned char)yo_l[satr_osti_VALUE])) < 0) return -1;
    return 0;
}
int ochmoq_fayl(const char *yo_l, int ochmoq_Sozlamalar, ...) {
    // 현재 파일에는 ruxsatlar 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(yo_l) < 0) return -1;
    return result(jfs_open(ochmoq_Sozlamalar));
}
입출력결과형 파일자료읽기(int fd, void *ma_lumotlar, size_t bayt_COUNT) {
    if (bayt_COUNT > INTPTR_MAX) return result(-22);
    if (!ma_lumotlar && bayt_COUNT) return result(-14);
    if (!bayt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ma_lumotlar_holat = ma_lumotlar;
    size_t done = 0;
    while (done < bayt_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        ma_lumotlar_holat[done++] = VALUE;
    }
    return done;
}
입출력결과형 yozmoq_fayl_ma_lumotlar(int fd, const void *ma_lumotlar, size_t bayt_COUNT) {
    if (bayt_COUNT > INTPTR_MAX) return result(-22);
    if (!ma_lumotlar && bayt_COUNT) return result(-14);
    if (!bayt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ma_lumotlar_holat = ma_lumotlar;
    size_t done = 0;
    while (done < bayt_COUNT) {
        int VALUE = jfs_write(fd, ma_lumotlar_holat[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int yopmoq_fayl(int fd) { return result(jfs_close(fd)); }
fayl_OFFSET_TYPE izlamoq_fayl(int fd, fayl_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int olib_tashlamoq_fayl_kiritish_nom(const char *yo_l) { return path_set(yo_l) < 0 ? -1 : result(jfs_unlink()); }
int to_plam_fayl_uzunlik(int fd, fayl_OFFSET_TYPE Hajmi) {
    if (Hajmi < 0 || Hajmi > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Hajmi));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int fayl_o_lcham(int fd) { return result(jfs_size(fd)); }

/* Fayl 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *yo_l,int uslub_MODE,...) { return ochmoq_fayl(yo_l,uslub_MODE); }
입출력결과형 pk_read(int Fayl,void *ma_lumotlar,size_t element_COUNT) { return 파일자료읽기(Fayl,ma_lumotlar,element_COUNT); }
입출력결과형 pk_write(int Fayl,const void *ma_lumotlar,size_t element_COUNT) { return yozmoq_fayl_ma_lumotlar(Fayl,ma_lumotlar,element_COUNT); }
int pk_close(int Fayl) { return yopmoq_fayl(Fayl); }
fayl_OFFSET_TYPE pk_lseek(int Fayl,fayl_OFFSET_TYPE masofa,int Project_ildiz) { return izlamoq_fayl(Fayl,masofa,Project_ildiz); }
int pk_unlink(const char *yo_l) { return olib_tashlamoq_fayl_kiritish_nom(yo_l); }
int pk_ftruncate(int Fayl,fayl_OFFSET_TYPE Hajmi) { return to_plam_fayl_uzunlik(Fayl,Hajmi); }
int pk_fsync(int Fayl) { return 파일저장확정(Fayl); }
int pk_size(int Fayl) { return fayl_o_lcham(Fayl); }
