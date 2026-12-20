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
static int path_set(const char *Yul) {
    if (!Yul) return result(-14);
    size_t озынлык_VALUE = 0;
    while (озынлык_VALUE < 64 && Yul[озынлык_VALUE]) озынлык_VALUE++;
    if (result(jfs_path_start((int32_t)озынлык_VALUE)) < 0) return -1;
    for (size_t аскы_юл_VALUE = 0; аскы_юл_VALUE < озынлык_VALUE; аскы_юл_VALUE++)
        if (result(jfs_path_byte(аскы_юл_VALUE, (unsigned char)Yul[аскы_юл_VALUE])) < 0) return -1;
    return 0;
}
int ачу_файл(const char *Yul, int ачу_Параметрлар, ...) {
    // 현재 파일에는 хокук_бирү 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Yul) < 0) return -1;
    return result(jfs_open(ачу_Параметрлар));
}
입출력결과형 파일자료읽기(int fd, void *мәгълүмат, size_t байт_COUNT) {
    if (байт_COUNT > INTPTR_MAX) return result(-22);
    if (!мәгълүмат && байт_COUNT) return result(-14);
    if (!байт_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *мәгълүмат_урнаштыру = мәгълүмат;
    size_t done = 0;
    while (done < байт_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        мәгълүмат_урнаштыру[done++] = VALUE;
    }
    return done;
}
입출력결과형 язу_файл_мәгълүмат(int fd, const void *мәгълүмат, size_t байт_COUNT) {
    if (байт_COUNT > INTPTR_MAX) return result(-22);
    if (!мәгълүмат && байт_COUNT) return result(-14);
    if (!байт_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *мәгълүмат_урнаштыру = мәгълүмат;
    size_t done = 0;
    while (done < байт_COUNT) {
        int VALUE = jfs_write(fd, мәгълүмат_урнаштыру[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int чик_файл(int fd) { return result(jfs_close(fd)); }
файл_OFFSET_TYPE эзләү_файл(int fd, файл_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int бетерү_файл_кертү_исем(const char *Yul) { return path_set(Yul) < 0 ? -1 : result(jfs_unlink()); }
int җыелма_файл_озынлык(int fd, файл_OFFSET_TYPE үлчәмен_үзгәртү) {
    if (үлчәмен_үзгәртү < 0 || үлчәмен_үзгәртү > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)үлчәмен_үзгәртү));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int файл_үлчәмен_үзгәртү(int fd) { return result(jfs_size(fd)); }

/* Birem 함수도 독립된 Татарча ФУНКЦИЯ_VALUE 심볼로 제공한다. */
int pk_open(const char *Yul,int ысул_MODE,...) { return ачу_файл(Yul,ысул_MODE); }
입출력결과형 pk_read(int Birem,void *мәгълүмат,size_t элемент_COUNT) { return 파일자료읽기(Birem,мәгълүмат,элемент_COUNT); }
입출력결과형 pk_write(int Birem,const void *мәгълүмат,size_t элемент_COUNT) { return язу_файл_мәгълүмат(Birem,мәгълүмат,элемент_COUNT); }
int pk_close(int Birem) { return чик_файл(Birem); }
файл_OFFSET_TYPE pk_lseek(int Birem,файл_OFFSET_TYPE ара,int экранга_җибәрү_тамыр) { return эзләү_файл(Birem,ара,экранга_җибәрү_тамыр); }
int pk_unlink(const char *Yul) { return бетерү_файл_кертү_исем(Yul); }
int pk_ftruncate(int Birem,файл_OFFSET_TYPE үлчәмен_үзгәртү) { return җыелма_файл_озынлык(Birem,үлчәмен_үзгәртү); }
int pk_fsync(int Birem) { return 파일저장확정(Birem); }
int pk_size(int Birem) { return файл_үлчәмен_үзгәртү(Birem); }
