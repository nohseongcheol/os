#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int адкрыць_файл(const char *файл_увядзенне_імя, int адкрыць_Налады, ...);
int стварыць_файл(const char *файл_увядзенне_імя, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *дадзеныя, size_t 바이트수);
ssize_t напісаць_файл_дадзеныя(int 파일서술자, const void *дадзеныя, size_t 바이트수);
int закрыць_файл(int 파일서술자);
off_t шукаць_файл(int 파일서술자, off_t Зрух_значэнне, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int выдаліць_файл_увядзенне_імя(const char *файл_увядзенне_імя);
int набор_файл_даўжыня(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *стан_значэнне);
int 파일서술자제어(int 파일서술자, int Загад, ...);
#ifdef __cplusplus
}
#endif
#define толькі_для_чытання_значэнне O_RDONLY
#define 쓰기전용 O_WRONLY
#define для_чытання_для_запісу O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define файл_стан stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t файл_Зрух_друкаваць;
#endif
