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
static int ipadalaAngLandasSaKernel(const char *path) {
    if (!path) return result(-14);
    size_t haba_VALUE = 0;
    while (haba_VALUE < 64 && path[haba_VALUE]) haba_VALUE++;
    if (result(jfs_path_start((int32_t)haba_VALUE)) < 0) return -1;
    for (size_t subscript_VALUE = 0; subscript_VALUE < haba_VALUE; subscript_VALUE++)
        if (result(jfs_path_byte(subscript_VALUE, (unsigned char)path[subscript_VALUE])) < 0) return -1;
    return 0;
}
int buksan_file(const char *path, int buksan_Mga_Setting, ...) {
    // 현재 파일에는 mga_pahintulot 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (ipadalaAngLandasSaKernel(path) < 0) return -1;
    return result(jfs_open(buksan_Mga_Setting));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!data && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_posisyon = data;
    size_t done = 0;
    while (done < byte_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        data_posisyon[done++] = VALUE;
    }
    return done;
}
입출력결과형 sumulat_file_data(int fd, const void *data, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!data && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_posisyon = data;
    size_t done = 0;
    while (done < byte_COUNT) {
        int VALUE = jfs_write(fd, data_posisyon[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int isara_file(int fd) { return result(jfs_close(fd)); }
file_OFFSET_TYPE i_seek_file(int fd, file_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int tanggalin_file_pagpasok_pangalan(const char *path) { return ipadalaAngLandasSaKernel(path) < 0 ? -1 : result(jfs_unlink()); }
int set_file_haba(int fd, file_OFFSET_TYPE sukat_82232621) {
    if (sukat_82232621 < 0 || sukat_82232621 > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)sukat_82232621));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int file_sukat(int fd) { return result(jfs_size(fd)); }

/* file 함수도 독립된 한국어 pormula_VALUE 심볼로 제공한다. */
int pk_open(const char *path,int pamamaraan_MODE,...) { return buksan_file(path,pamamaraan_MODE); }
입출력결과형 pk_read(int file,void *data,size_t item_COUNT) { return 파일자료읽기(file,data,item_COUNT); }
입출력결과형 pk_write(int file,const void *data,size_t item_COUNT) { return sumulat_file_data(file,data,item_COUNT); }
int pk_close(int file) { return isara_file(file); }
file_OFFSET_TYPE pk_lseek(int file,file_OFFSET_TYPE 거리,int Project_root) { return i_seek_file(file,거리,Project_root); }
int pk_unlink(const char *path) { return tanggalin_file_pagpasok_pangalan(path); }
int pk_ftruncate(int file,file_OFFSET_TYPE sukat_82232621) { return set_file_haba(file,sukat_82232621); }
int pk_fsync(int file) { return 파일저장확정(file); }
int pk_size(int file) { return file_sukat(file); }
