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
static int path_set(const char *ПАТЕКА) {
    if (!ПАТЕКА) return result(-14);
    size_t должина_VALUE = 0;
    while (должина_VALUE < 64 && ПАТЕКА[должина_VALUE]) должина_VALUE++;
    if (result(jfs_path_start((int32_t)должина_VALUE)) < 0) return -1;
    for (size_t индекс_VALUE = 0; индекс_VALUE < должина_VALUE; индекс_VALUE++)
        if (result(jfs_path_byte(индекс_VALUE, (unsigned char)ПАТЕКА[индекс_VALUE])) < 0) return -1;
    return 0;
}
int отвори_датотека(const char *ПАТЕКА, int отвори_Параметри, ...) {
    // 현재 파일에는 дозволи 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ПАТЕКА) < 0) return -1;
    return result(jfs_open(отвори_Параметри));
}
입출력결과형 파일자료읽기(int fd, void *податоци, size_t бајт_COUNT) {
    if (бајт_COUNT > INTPTR_MAX) return result(-22);
    if (!податоци && бајт_COUNT) return result(-14);
    if (!бајт_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *податоци_позиционирање = податоци;
    size_t done = 0;
    while (done < бајт_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        податоци_позиционирање[done++] = VALUE;
    }
    return done;
}
입출력결과형 запиши_датотека_податоци(int fd, const void *податоци, size_t бајт_COUNT) {
    if (бајт_COUNT > INTPTR_MAX) return result(-22);
    if (!податоци && бајт_COUNT) return result(-14);
    if (!бајт_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *податоци_позиционирање = податоци;
    size_t done = 0;
    while (done < бајт_COUNT) {
        int VALUE = jfs_write(fd, податоци_позиционирање[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int затвори_датотека(int fd) { return result(jfs_close(fd)); }
датотека_OFFSET_TYPE пребарај_датотека(int fd, датотека_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int отстрани_датотека_внес_име(const char *ПАТЕКА) { return path_set(ПАТЕКА) < 0 ? -1 : result(jfs_unlink()); }
int збир_датотека_должина(int fd, датотека_OFFSET_TYPE Големина) {
    if (Големина < 0 || Големина > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Големина));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int датотека_големина(int fd) { return result(jfs_size(fd)); }

/* Датотека 함수도 독립된 Македонски ФУНКЦИЈА_VALUE 심볼로 제공한다. */
int pk_open(const char *ПАТЕКА,int метод_MODE,...) { return отвори_датотека(ПАТЕКА,метод_MODE); }
입출력결과형 pk_read(int Датотека,void *податоци,size_t ставка_COUNT) { return 파일자료읽기(Датотека,податоци,ставка_COUNT); }
입출력결과형 pk_write(int Датотека,const void *податоци,size_t ставка_COUNT) { return запиши_датотека_податоци(Датотека,податоци,ставка_COUNT); }
int pk_close(int Датотека) { return затвори_датотека(Датотека); }
датотека_OFFSET_TYPE pk_lseek(int Датотека,датотека_OFFSET_TYPE диста́нца,int Project_корен) { return пребарај_датотека(Датотека,диста́нца,Project_корен); }
int pk_unlink(const char *ПАТЕКА) { return отстрани_датотека_внес_име(ПАТЕКА); }
int pk_ftruncate(int Датотека,датотека_OFFSET_TYPE Големина) { return збир_датотека_должина(Датотека,Големина); }
int pk_fsync(int Датотека) { return 파일저장확정(Датотека); }
int pk_size(int Датотека) { return датотека_големина(Датотека); }
