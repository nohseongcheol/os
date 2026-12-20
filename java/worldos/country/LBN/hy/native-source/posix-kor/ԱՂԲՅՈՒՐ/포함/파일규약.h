#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int բացել_նիշք(const char *նիշք_մուտքագրում_անուն, int բացել_Կարգավորումներ, ...);
int Կերտի_ր_նիշք(const char *նիշք_մուտքագրում_անուն, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *տվյալ, size_t 바이트수);
ssize_t գրել_նիշք_տվյալ(int 파일서술자, const void *տվյալ, size_t 바이트수);
int փակել_նիշք(int 파일서술자);
off_t որոնել_նիշք(int 파일서술자, off_t Տեղաշարժում_արժեք, int արձակել_արմատ);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int հեռացնել_նիշք_մուտքագրում_անուն(const char *նիշք_մուտքագրում_անուն);
int կազմ_նիշք_տեւողություն(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *վիճակ_արժեք);
int 파일서술자제어(int 파일서술자, int Հրահանգ, ...);
#ifdef __cplusplus
}
#endif
#define միայն_կարդալու_արժեք O_RDONLY
#define 쓰기전용 O_WRONLY
#define կարդալ_գրել O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define նիշք_վիճակ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t նիշք_Տեղաշարժում_մուտքագրել;
#endif
