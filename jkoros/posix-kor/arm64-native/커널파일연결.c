#include "파일호출규약.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t 자바경로시작(int32_t) __asm__("jfs_path_start");
extern int32_t 자바경로바이트(int32_t, int32_t) __asm__("jfs_path_byte");
extern int32_t 자바파일열기(int32_t) __asm__("jfs_open");
extern int32_t 자바파일바이트읽기(int32_t) __asm__("jfs_read");
extern int32_t 자바파일바이트쓰기(int32_t, int32_t) __asm__("jfs_write");
extern int32_t 자바파일닫기(int32_t) __asm__("jfs_close");
extern int32_t 자바파일위치옮기기(int32_t, int32_t, int32_t) __asm__("jfs_seek");
extern int32_t 자바파일이름지우기(void) __asm__("jfs_unlink");
extern int32_t 자바파일길이정하기(int32_t, int32_t) __asm__("jfs_truncate");
extern int32_t 자바파일크기읽기(int32_t) __asm__("jfs_size");

static int 오류반영(int 반환값) {
    if (반환값 < 0) { 오류번호 = -반환값; return -1; }
    return 반환값;
}
static int 경로전달(const char *경로) {
    if (!경로) return 오류반영(-14);
    size_t 길이 = 0;
    while (길이 < 64 && 경로[길이]) 길이++;
    if (오류반영(자바경로시작((int32_t)길이)) < 0) return -1;
    for (size_t 순번 = 0; 순번 < 길이; 순번++)
        if (오류반영(자바경로바이트(순번, (unsigned char)경로[순번])) < 0) return -1;
    return 0;
}
int 체계파일열기(const char *경로, int 선택설정, ...) {
    // 현재 파일에는 접근권한 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (경로전달(경로) < 0) return -1;
    return 오류반영(자바파일열기(선택설정));
}
입출력결과형 체계파일읽기(int 파일서술자, void *자료, size_t 바이트수) {
    if (바이트수 > INTPTR_MAX) return 오류반영(-22);
    if (!자료 && 바이트수) return 오류반영(-14);
    if (!바이트수) return 오류반영(자바파일위치옮기기(파일서술자, 0, 1)) < 0 ? -1 : 0;
    unsigned char *자료위치 = 자료;
    size_t 처리한바이트수 = 0;
    while (처리한바이트수 < 바이트수) {
        int 반환값 = 자바파일바이트읽기(파일서술자);
        if (반환값 < 0) return 처리한바이트수 ? (입출력결과형)처리한바이트수 : 오류반영(반환값);
        if (반환값 == 256) break;
        자료위치[처리한바이트수++] = 반환값;
    }
    return 처리한바이트수;
}
입출력결과형 체계파일쓰기(int 파일서술자, const void *자료, size_t 바이트수) {
    if (바이트수 > INTPTR_MAX) return 오류반영(-22);
    if (!자료 && 바이트수) return 오류반영(-14);
    if (!바이트수) return 오류반영(자바파일위치옮기기(파일서술자, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *자료위치 = 자료;
    size_t 처리한바이트수 = 0;
    while (처리한바이트수 < 바이트수) {
        int 반환값 = 자바파일바이트쓰기(파일서술자, 자료위치[처리한바이트수]);
        if (반환값 < 0) return 처리한바이트수 ? (입출력결과형)처리한바이트수 : 오류반영(반환값);
        처리한바이트수++;
    }
    return 처리한바이트수;
}
int 체계파일닫기(int 파일서술자) { return 오류반영(자바파일닫기(파일서술자)); }
파일위치형 체계파일위치옮기기(int 파일서술자, 파일위치형 옮길거리, int 기준점) {
    if (옮길거리 < -16384 || 옮길거리 > 16384) return 오류반영(-22);
    return 오류반영(자바파일위치옮기기(파일서술자, (int32_t)옮길거리, 기준점));
}
int 체계파일이름지우기(const char *경로) { return 경로전달(경로) < 0 ? -1 : 오류반영(자바파일이름지우기()); }
int 체계파일길이정하기(int 파일서술자, 파일위치형 새크기) {
    if (새크기 < 0 || 새크기 > 16384) return 오류반영(-22);
    return 오류반영(자바파일길이정하기(파일서술자, (int32_t)새크기));
}
int 체계파일저장확정(int 파일서술자) {
    if (오류반영(자바파일크기읽기(파일서술자)) < 0) return -1;
    return 오류반영(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int 체계파일크기읽기(int 파일서술자) { return 오류반영(자바파일크기읽기(파일서술자)); }

/* 파일 함수도 독립된 한국어 함수 심볼로 제공한다. */
int 파일열기(const char *경로,int 방식,...) { return 체계파일열기(경로,방식); }
입출력결과형 파일자료읽기(int 파일,void *자료,size_t 개수) { return 체계파일읽기(파일,자료,개수); }
입출력결과형 파일자료쓰기(int 파일,const void *자료,size_t 개수) { return 체계파일쓰기(파일,자료,개수); }
int 파일닫기(int 파일) { return 체계파일닫기(파일); }
파일위치형 파일위치옮기기(int 파일,파일위치형 거리,int 기준) { return 체계파일위치옮기기(파일,거리,기준); }
int 파일이름지우기(const char *경로) { return 체계파일이름지우기(경로); }
int 파일길이정하기(int 파일,파일위치형 크기) { return 체계파일길이정하기(파일,크기); }
int 파일저장확정(int 파일) { return 체계파일저장확정(파일); }
int 파일크기(int 파일) { return 체계파일크기읽기(파일); }
