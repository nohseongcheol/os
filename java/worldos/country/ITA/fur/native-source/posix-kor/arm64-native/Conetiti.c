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

static int result(int value) {
    if (value < 0) { 오류번호 = -value; return -1; }
    return value;
}
static int path_set(const char *Percors) {
    if (!Percors) return result(-14);
    size_t length = 0;
    while (length < 64 && Percors[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t i = 0; i < length; i++)
        if (result(jfs_path_byte(i, (unsigned char)Percors[i])) < 0) return -1;
    return 0;
}
int Vierç_file(const char *Percors, int flags, ...) {
    // 현재 파일에는 접근권한 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Percors) < 0) return -1;
    return result(jfs_open(flags));
}
입출력결과형 파일자료읽기(int fd, void *buffer, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!buffer && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = buffer;
    size_t done = 0;
    while (done < count) {
        int value = jfs_read(fd);
        if (value < 0) return done ? (입출력결과형)done : result(value);
        if (value == 256) break;
        p[done++] = value;
    }
    return done;
}
입출력결과형 파일자료쓰기(int fd, const void *buffer, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!buffer && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = buffer;
    size_t done = 0;
    while (done < count) {
        int value = jfs_write(fd, p[done]);
        if (value < 0) return done ? (입출력결과형)done : result(value);
        done++;
    }
    return done;
}
int 파일닫기(int fd) { return result(jfs_close(fd)); }
파일위치형 파일위치옮기기(int fd, 파일위치형 offset, int origin) {
    if (offset < -16384 || offset > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)offset, origin));
}
int 파일이름지우기(const char *Percors) { return path_set(Percors) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, 파일위치형 Dimension) {
    if (Dimension < 0 || Dimension > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Dimension));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Fals 응답하지 않는다.
}
int 파일크기(int fd) { return result(jfs_size(fd)); }

/* Figure 함수도 독립된 한국어 Funzion 심볼로 제공한다. */
int pk_open(const char *Percors,int 방식,...) { return Vierç_file(Percors,방식); }
입출력결과형 pk_read(int Figure,void *자료,size_t 개수) { return 파일자료읽기(Figure,자료,개수); }
입출력결과형 pk_write(int Figure,const void *자료,size_t 개수) { return 파일자료쓰기(Figure,자료,개수); }
int pk_close(int Figure) { return 파일닫기(Figure); }
파일위치형 pk_lseek(int Figure,파일위치형 trat,int 기준) { return 파일위치옮기기(Figure,trat,기준); }
int pk_unlink(const char *Percors) { return 파일이름지우기(Percors); }
int pk_ftruncate(int Figure,파일위치형 Dimension) { return 파일길이정하기(Figure,Dimension); }
int pk_fsync(int Figure) { return 파일저장확정(Figure); }
int pk_size(int Figure) { return 파일크기(Figure); }
