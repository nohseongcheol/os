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

static int result(int අගය) {
    if (අගය < 0) { 오류번호 = -අගය; return -1; }
    return අගය;
}
static int path_set(const char *මාර්_ගය) {
    if (!මාර්_ගය) return result(-14);
    size_t දිග_අගය = 0;
    while (දිග_අගය < 64 && මාර්_ගය[දිග_අගය]) දිග_අගය++;
    if (result(jfs_path_start((int32_t)දිග_අගය)) < 0) return -1;
    for (size_t යටිලකුණ_අගය = 0; යටිලකුණ_අගය < දිග_අගය; යටිලකුණ_අගය++)
        if (result(jfs_path_byte(යටිලකුණ_අගය, (unsigned char)මාර්_ගය[යටිලකුණ_අගය])) < 0) return -1;
    return 0;
}
int සාදන්න_ගොනුව(const char *මාර්_ගය, int සාදන්න_පසුතල, ...) {
    // 현재 파일에는 අවසර 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(මාර්_ගය) < 0) return -1;
    return result(jfs_open(සාදන්න_පසුතල));
}
입출력결과형 파일자료읽기(int fd, void *දත්ත, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!දත්ත && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = දත්ත;
    size_t done = 0;
    while (done < count) {
        int අගය = jfs_read(fd);
        if (අගය < 0) return done ? (입출력결과형)done : result(අගය);
        if (අගය == 256) break;
        p[done++] = අගය;
    }
    return done;
}
입출력결과형 ලියන්න_ගොනුව_දත්ත(int fd, const void *දත්ත, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!දත්ත && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = දත්ත;
    size_t done = 0;
    while (done < count) {
        int අගය = jfs_write(fd, p[done]);
        if (අගය < 0) return done ? (입출력결과형)done : result(අගය);
        done++;
    }
    return done;
}
int වසන්න_ගොනුව(int fd) { return result(jfs_close(fd)); }
ගොනුව_ඕෆ්සෙට්_ටයිප්_කරන්න සොයන්න_ගොනුව(int fd, ගොනුව_ඕෆ්සෙට්_ටයිප්_කරන්න ඕෆ්සෙට්_අගය, int origin) {
    if (ඕෆ්සෙට්_අගය < -16384 || ඕෆ්සෙට්_අගය > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ඕෆ්සෙට්_අගය, origin));
}
int ඉවත්_කරන්න_ගොනුව_පිවිසුම_නම(const char *මාර්_ගය) { return path_set(මාර්_ගය) < 0 ? -1 : result(jfs_unlink()); }
int කට්ටලය_ගොනුව_දිග(int fd, ගොනුව_ඕෆ්සෙට්_ටයිප්_කරන්න ප්_රමාණය) {
    if (ප්_රමාණය < 0 || ප්_රමාණය > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)ප්_රමාණය));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int ගොනුව_ප්_රමාණනය(int fd) { return result(jfs_size(fd)); }

/* ගොනු 함수도 독립된 한국어 ශ්_රිතය_අගය 심볼로 제공한다. */
int pk_open(const char *මාර්_ගය,int ක්_රමය_ප්_රකාරය,...) { return සාදන්න_ගොනුව(මාර්_ගය,ක්_රමය_ප්_රකාරය); }
입출력결과형 pk_read(int ගොනු,void *දත්ත,size_t 개수) { return 파일자료읽기(ගොනු,දත්ත,개수); }
입출력결과형 pk_write(int ගොනු,const void *දත්ත,size_t 개수) { return ලියන්න_ගොනුව_දත්ත(ගොනු,දත්ත,개수); }
int pk_close(int ගොනු) { return වසන්න_ගොනුව(ගොනු); }
ගොනුව_ඕෆ්සෙට්_ටයිප්_කරන්න pk_lseek(int ගොනු,ගොනුව_ඕෆ්සෙට්_ටයිප්_කරන්න 거리,int 기준) { return සොයන්න_ගොනුව(ගොනු,거리,기준); }
int pk_unlink(const char *මාර්_ගය) { return ඉවත්_කරන්න_ගොනුව_පිවිසුම_නම(මාර්_ගය); }
int pk_ftruncate(int ගොනු,ගොනුව_ඕෆ්සෙට්_ටයිප්_කරන්න ප්_රමාණය) { return කට්ටලය_ගොනුව_දිග(ගොනු,ප්_රමාණය); }
int pk_fsync(int ගොනු) { return 파일저장확정(ගොනු); }
int pk_size(int ගොනු) { return ගොනුව_ප්_රමාණනය(ගොනු); }
