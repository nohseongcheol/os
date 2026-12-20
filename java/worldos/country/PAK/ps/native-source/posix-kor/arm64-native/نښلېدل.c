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

static int result(int ارزښت) {
    if (ارزښت < 0) { 오류번호 = -ارزښت; return -1; }
    return ارزښت;
}
static int path_set(const char *يونلور) {
    if (!يونلور) return result(-14);
    size_t اوږدوالى_ارزښت = 0;
    while (اوږدوالى_ارزښت < 64 && يونلور[اوږدوالى_ارزښت]) اوږدوالى_ارزښت++;
    if (result(jfs_path_start((int32_t)اوږدوالى_ارزښت)) < 0) return -1;
    for (size_t i = 0; i < اوږدوالى_ارزښت; i++)
        if (result(jfs_path_byte(i, (unsigned char)يونلور[i])) < 0) return -1;
    return 0;
}
int 파일열기(const char *يونلور, int flags, ...) {
    // 현재 파일에는 پرېښلې 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(يونلور) < 0) return -1;
    return result(jfs_open(flags));
}
입출력결과형 파일자료읽기(int fd, void *اومتوک, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!اومتوک && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = اومتوک;
    size_t done = 0;
    while (done < count) {
        int ارزښت = jfs_read(fd);
        if (ارزښت < 0) return done ? (입출력결과형)done : result(ارزښت);
        if (ارزښت == 256) break;
        p[done++] = ارزښت;
    }
    return done;
}
입출력결과형 ليکل_دوتنه_اومتوک(int fd, const void *اومتوک, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!اومتوک && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = اومتوک;
    size_t done = 0;
    while (done < count) {
        int ارزښت = jfs_write(fd, p[done]);
        if (ارزښت < 0) return done ? (입출력결과형)done : result(ارزښت);
        done++;
    }
    return done;
}
int بندول_دوتنه(int fd) { return result(jfs_close(fd)); }
파일위치형 파일위치옮기기(int fd, 파일위치형 offset, int origin) {
    if (offset < -16384 || offset > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)offset, origin));
}
int 파일이름지우기(const char *يونلور) { return path_set(يونلور) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, 파일위치형 کچ) {
    if (کچ < 0 || کچ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)کچ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int 파일크기(int fd) { return result(jfs_size(fd)); }

/* دوتنه 함수도 독립된 한국어 함수 심볼로 제공한다. */
int pk_open(const char *يونلور,int 방식,...) { return 파일열기(يونلور,방식); }
입출력결과형 pk_read(int دوتنه,void *اومتوک,size_t 개수) { return 파일자료읽기(دوتنه,اومتوک,개수); }
입출력결과형 pk_write(int دوتنه,const void *اومتوک,size_t 개수) { return ليکل_دوتنه_اومتوک(دوتنه,اومتوک,개수); }
int pk_close(int دوتنه) { return بندول_دوتنه(دوتنه); }
파일위치형 pk_lseek(int دوتنه,파일위치형 واټن,int 기준) { return 파일위치옮기기(دوتنه,واټن,기준); }
int pk_unlink(const char *يونلور) { return 파일이름지우기(يونلور); }
int pk_ftruncate(int دوتنه,파일위치형 کچ) { return 파일길이정하기(دوتنه,کچ); }
int pk_fsync(int دوتنه) { return 파일저장확정(دوتنه); }
int pk_size(int دوتنه) { return 파일크기(دوتنه); }
