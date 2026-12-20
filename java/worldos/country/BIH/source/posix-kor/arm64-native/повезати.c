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

static int result(int вриједност) {
    if (вриједност < 0) { 오류번호 = -вриједност; return -1; }
    return вриједност;
}
static int path_set(const char *пут) {
    if (!пут) return result(-14);
    size_t дужина_вриједност = 0;
    while (дужина_вриједност < 64 && пут[дужина_вриједност]) дужина_вриједност++;
    if (result(jfs_path_start((int32_t)дужина_вриједност)) < 0) return -1;
    for (size_t субскрипт_вриједност = 0; субскрипт_вриједност < дужина_вриједност; субскрипт_вриједност++)
        if (result(jfs_path_byte(субскрипт_вриједност, (unsigned char)пут[субскрипт_вриједност])) < 0) return -1;
    return 0;
}
int отворити_фајл(const char *пут, int отворити_Подешавања, ...) {
    // 현재 파일에는 дозволе 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(пут) < 0) return -1;
    return result(jfs_open(отворити_Подешавања));
}
입출력결과형 파일자료읽기(int fd, void *подаци, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!подаци && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = подаци;
    size_t done = 0;
    while (done < count) {
        int вриједност = jfs_read(fd);
        if (вриједност < 0) return done ? (입출력결과형)done : result(вриједност);
        if (вриједност == 256) break;
        p[done++] = вриједност;
    }
    return done;
}
입출력결과형 писати_фајл_подаци(int fd, const void *подаци, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!подаци && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = подаци;
    size_t done = 0;
    while (done < count) {
        int вриједност = jfs_write(fd, p[done]);
        if (вриједност < 0) return done ? (입출력결과형)done : result(вриједност);
        done++;
    }
    return done;
}
int затворити_фајл(int fd) { return result(jfs_close(fd)); }
파일위치형 претражити_фајл(int fd, 파일위치형 offset, int origin) {
    if (offset < -16384 || offset > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)offset, origin));
}
int уклонити_фајл_унос_назив(const char *пут) { return path_set(пут) < 0 ? -1 : result(jfs_unlink()); }
int именовани_скуп_фајл_дужина(int fd, 파일위치형 подесити_величину) {
    if (подесити_величину < 0 || подесити_величину > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)подесити_величину));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int фајл_подесити_величину(int fd) { return result(jfs_size(fd)); }

/* фајл 함수도 독립된 한국어 функција_вриједност 심볼로 제공한다. */
int pk_open(const char *пут,int 방식,...) { return отворити_фајл(пут,방식); }
입출력결과형 pk_read(int фајл,void *подаци,size_t 개수) { return 파일자료읽기(фајл,подаци,개수); }
입출력결과형 pk_write(int фајл,const void *подаци,size_t 개수) { return писати_фајл_подаци(фајл,подаци,개수); }
int pk_close(int фајл) { return затворити_фајл(фајл); }
파일위치형 pk_lseek(int фајл,파일위치형 거리,int 기준) { return претражити_фајл(фајл,거리,기준); }
int pk_unlink(const char *пут) { return уклонити_фајл_унос_назив(пут); }
int pk_ftruncate(int фајл,파일위치형 подесити_величину) { return именовани_скуп_фајл_дужина(фајл,подесити_величину); }
int pk_fsync(int фајл) { return 파일저장확정(фајл); }
int pk_size(int фајл) { return фајл_подесити_величину(фајл); }
