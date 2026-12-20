#ifndef 자체파일호출규약머리
#define 자체파일호출규약머리
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t 입출력결과형;
typedef size_t 바이트수형;
typedef int64_t 파일위치형;
int *오류번호주소얻기(void) __asm__("pk_errno_location");
int *pk_errno_location(void);
int 체계파일열기(const char *경로, int 선택설정, ...) __asm__("pk_open");
int pk_open(const char *경로, int 선택설정, ...);
입출력결과형 체계파일읽기(int 파일서술자, void *자료, size_t 바이트수) __asm__("pk_read");
입출력결과형 pk_read(int 파일서술자, void *자료, size_t 바이트수);
입출력결과형 체계파일쓰기(int 파일서술자, const void *자료, size_t 바이트수) __asm__("pk_write");
입출력결과형 pk_write(int 파일서술자, const void *자료, size_t 바이트수);
int 체계파일닫기(int 파일서술자) __asm__("pk_close");
int pk_close(int 파일서술자);
파일위치형 체계파일위치옮기기(int 파일서술자, 파일위치형 옮길거리, int 기준점) __asm__("pk_lseek");
파일위치형 pk_lseek(int 파일서술자, 파일위치형 옮길거리, int 기준점);
int 체계파일이름지우기(const char *경로) __asm__("pk_unlink");
int pk_unlink(const char *경로);
int 체계파일길이정하기(int 파일서술자, 파일위치형 새크기) __asm__("pk_ftruncate");
int pk_ftruncate(int 파일서술자, 파일위치형 새크기);
int 체계파일저장확정(int 파일서술자) __asm__("pk_fsync");
int pk_fsync(int 파일서술자);
int 체계파일크기읽기(int 파일서술자) __asm__("pk_size");
int pk_size(int 파일서술자);
int 파일열기(const char *경로, int 방식, ...);
입출력결과형 파일자료읽기(int 파일, void *자료, size_t 개수);
입출력결과형 파일자료쓰기(int 파일, const void *자료, size_t 개수);
int 파일닫기(int 파일);
파일위치형 파일위치옮기기(int 파일, 파일위치형 거리, int 기준);
int 파일이름지우기(const char *경로);
int 파일길이정하기(int 파일, 파일위치형 크기);
int 파일저장확정(int 파일);
int 파일크기(int 파일);
#ifdef __cplusplus
}
#endif
#define 오류번호 (*오류번호주소얻기())
#define 읽기전용 0
#define 쓰기전용 1
#define 읽고쓰기 2
#define 없으면만들기 0x40
#define 새파일만들기 0xc0
#define 내용비우기 0x200
#define 끝에이어쓰기 0x400
#define 처음기준 0
#define 현재기준 1
#define 끝기준 2
#endif
