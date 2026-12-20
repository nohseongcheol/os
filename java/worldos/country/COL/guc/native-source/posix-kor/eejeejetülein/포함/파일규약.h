#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int 파일열기(const char *파일이름, int 열기설정, ...);
int 파일만들기(const char *파일이름, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *atijaaya, size_t 바이트수);
ssize_t ashajaa_anaajaalaa_atijaaya(int 파일서술자, const void *atijaaya, size_t 바이트수);
int asürülaa_anaajaalaa(int 파일서술자);
off_t 파일위치옮기기(int 파일서술자, off_t 변위, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int 파일이름지우기(const char *파일이름);
int 파일길이정하기(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *jamakua_iparülein_ajutuu);
int 파일서술자제어(int 파일서술자, int aluwataaya, ...);
#ifdef __cplusplus
}
#endif
#define 읽기전용 O_RDONLY
#define 쓰기전용 O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define anaajaalaa_jamakua_iparülein stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t 파일위치형;
#endif
