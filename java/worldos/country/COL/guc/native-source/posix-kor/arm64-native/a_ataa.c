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

static int result(int ajutuu) {
    if (ajutuu < 0) { 오류번호 = -ajutuu; return -1; }
    return ajutuu;
}
static int path_set(const char *wopu_a_ttaaleemüin) {
    if (!wopu_a_ttaaleemüin) return result(-14);
    size_t akaliaa_ajutuu = 0;
    while (akaliaa_ajutuu < 64 && wopu_a_ttaaleemüin[akaliaa_ajutuu]) akaliaa_ajutuu++;
    if (result(jfs_path_start((int32_t)akaliaa_ajutuu)) < 0) return -1;
    for (size_t i = 0; i < akaliaa_ajutuu; i++)
        if (result(jfs_path_byte(i, (unsigned char)wopu_a_ttaaleemüin[i])) < 0) return -1;
    return 0;
}
int 파일열기(const char *wopu_a_ttaaleemüin, int flags, ...) {
    // 현재 파일에는 aapaakii 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(wopu_a_ttaaleemüin) < 0) return -1;
    return result(jfs_open(flags));
}
입출력결과형 파일자료읽기(int fd, void *atijaaya, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!atijaaya && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = atijaaya;
    size_t done = 0;
    while (done < count) {
        int ajutuu = jfs_read(fd);
        if (ajutuu < 0) return done ? (입출력결과형)done : result(ajutuu);
        if (ajutuu == 256) break;
        p[done++] = ajutuu;
    }
    return done;
}
입출력결과형 ashajaa_anaajaalaa_atijaaya(int fd, const void *atijaaya, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!atijaaya && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = atijaaya;
    size_t done = 0;
    while (done < count) {
        int ajutuu = jfs_write(fd, p[done]);
        if (ajutuu < 0) return done ? (입출력결과형)done : result(ajutuu);
        done++;
    }
    return done;
}
int asürülaa_anaajaalaa(int fd) { return result(jfs_close(fd)); }
파일위치형 파일위치옮기기(int fd, 파일위치형 offset, int origin) {
    if (offset < -16384 || offset > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)offset, origin));
}
int 파일이름지우기(const char *wopu_a_ttaaleemüin) { return path_set(wopu_a_ttaaleemüin) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, 파일위치형 size) {
    if (size < 0 || size > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)size));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int 파일크기(int fd) { return result(jfs_size(fd)); }

/* anaajaalaa 함수도 독립된 한국어 함수 심볼로 제공한다. */
int pk_open(const char *wopu_a_ttaaleemüin,int 방식,...) { return 파일열기(wopu_a_ttaaleemüin,방식); }
입출력결과형 pk_read(int anaajaalaa,void *atijaaya,size_t 개수) { return 파일자료읽기(anaajaalaa,atijaaya,개수); }
입출력결과형 pk_write(int anaajaalaa,const void *atijaaya,size_t 개수) { return ashajaa_anaajaalaa_atijaaya(anaajaalaa,atijaaya,개수); }
int pk_close(int anaajaalaa) { return asürülaa_anaajaalaa(anaajaalaa); }
파일위치형 pk_lseek(int anaajaalaa,파일위치형 거리,int 기준) { return 파일위치옮기기(anaajaalaa,거리,기준); }
int pk_unlink(const char *wopu_a_ttaaleemüin) { return 파일이름지우기(wopu_a_ttaaleemüin); }
int pk_ftruncate(int anaajaalaa,파일위치형 Ajaꞌapüin) { return 파일길이정하기(anaajaalaa,Ajaꞌapüin); }
int pk_fsync(int anaajaalaa) { return 파일저장확정(anaajaalaa); }
int pk_size(int anaajaalaa) { return 파일크기(anaajaalaa); }
