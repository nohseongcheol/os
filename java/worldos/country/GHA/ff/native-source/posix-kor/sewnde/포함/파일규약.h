#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int udditde_fiilde(const char *fiilde_naatnugol_innde, int 열기설정, ...);
int 파일만들기(const char *fiilde_naatnugol_innde, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *keɓe, size_t 바이트수);
ssize_t winndude_fiilde_keɓe(int 파일서술자, const void *keɓe, size_t 바이트수);
int uddude_fiilde(int 파일서술자);
off_t 파일위치옮기기(int 파일서술자, off_t 변위, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ittude_fiilde_naatnugol_innde(const char *fiilde_naatnugol_innde);
int 파일길이정하기(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ngonka_njaru);
int 파일서술자제어(int 파일서술자, int ginol, ...);
#ifdef __cplusplus
}
#endif
#define janngotooɗo_tan_njaru O_RDONLY
#define 쓰기전용 O_WRONLY
#define tar_winndu O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define fiilde_ngonka stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t 파일위치형;
#endif
