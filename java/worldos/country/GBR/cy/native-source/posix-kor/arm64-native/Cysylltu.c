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
static int path_set(const char *LLWYBR) {
    if (!LLWYBR) return result(-14);
    size_t hyd_VALUE = 0;
    while (hyd_VALUE < 64 && LLWYBR[hyd_VALUE]) hyd_VALUE++;
    if (result(jfs_path_start((int32_t)hyd_VALUE)) < 0) return -1;
    for (size_t is_ysgrif_VALUE = 0; is_ysgrif_VALUE < hyd_VALUE; is_ysgrif_VALUE++)
        if (result(jfs_path_byte(is_ysgrif_VALUE, (unsigned char)LLWYBR[is_ysgrif_VALUE])) < 0) return -1;
    return 0;
}
int agor_ffeil(const char *LLWYBR, int agor_Gosodiadau, ...) {
    // 현재 파일에는 caniatâd 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(LLWYBR) < 0) return -1;
    return result(jfs_open(agor_Gosodiadau));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t beit_COUNT) {
    if (beit_COUNT > INTPTR_MAX) return result(-22);
    if (!data && beit_COUNT) return result(-14);
    if (!beit_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_safle = data;
    size_t done = 0;
    while (done < beit_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        data_safle[done++] = VALUE;
    }
    return done;
}
입출력결과형 ysgrifennu_ffeil_data(int fd, const void *data, size_t beit_COUNT) {
    if (beit_COUNT > INTPTR_MAX) return result(-22);
    if (!data && beit_COUNT) return result(-14);
    if (!beit_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_safle = data;
    size_t done = 0;
    while (done < beit_COUNT) {
        int VALUE = jfs_write(fd, data_safle[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int cau_ffeil(int fd) { return result(jfs_close(fd)); }
ffeil_OFFSET_TYPE chwilio_ffeil(int fd, ffeil_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int tynnu_ffeil_cofnod_enw(const char *LLWYBR) { return path_set(LLWYBR) < 0 ? -1 : result(jfs_unlink()); }
int set_ffeil_hyd(int fd, ffeil_OFFSET_TYPE Maint) {
    if (Maint < 0 || Maint > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Maint));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int ffeil_newid_maint(int fd) { return result(jfs_size(fd)); }

/* Ffeil 함수도 독립된 Cymraeg SWYDDOGAETH_VALUE 심볼로 제공한다. */
int pk_open(const char *LLWYBR,int dull_MODE,...) { return agor_ffeil(LLWYBR,dull_MODE); }
입출력결과형 pk_read(int Ffeil,void *data,size_t eitem_COUNT) { return 파일자료읽기(Ffeil,data,eitem_COUNT); }
입출력결과형 pk_write(int Ffeil,const void *data,size_t eitem_COUNT) { return ysgrifennu_ffeil_data(Ffeil,data,eitem_COUNT); }
int pk_close(int Ffeil) { return cau_ffeil(Ffeil); }
ffeil_OFFSET_TYPE pk_lseek(int Ffeil,ffeil_OFFSET_TYPE ffordd,int prosiect_gwraidd) { return chwilio_ffeil(Ffeil,ffordd,prosiect_gwraidd); }
int pk_unlink(const char *LLWYBR) { return tynnu_ffeil_cofnod_enw(LLWYBR); }
int pk_ftruncate(int Ffeil,ffeil_OFFSET_TYPE Maint) { return set_ffeil_hyd(Ffeil,Maint); }
int pk_fsync(int Ffeil) { return 파일저장확정(Ffeil); }
int pk_size(int Ffeil) { return ffeil_newid_maint(Ffeil); }
