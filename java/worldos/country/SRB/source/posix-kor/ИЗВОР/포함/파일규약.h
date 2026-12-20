#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int креирати_фајл(const char *фајл_унос_име, int креирати_Поставке, ...);
int Направи_фајл(const char *фајл_унос_име, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *подаци, size_t 바이트수);
ssize_t писати_фајл_подаци(int 파일서술자, const void *подаци, size_t 바이트수);
int затварање_фајл(int 파일서술자);
off_t тражити_фајл(int 파일서술자, off_t Помак_вриједност, int пројектовати_корен);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int уклонити_фајл_унос_име(const char *фајл_унос_име);
int скуп_фајл_дужина(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *стање_вриједност);
int 파일서술자제어(int 파일서술자, int Наредба, ...);
#ifdef __cplusplus
}
#endif
#define само_за_читање_вриједност O_RDONLY
#define 쓰기전용 O_WRONLY
#define за_читање_писање O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define актуелно_корен SEEK_CUR
#define 끝기준 SEEK_END
#define фајл_стање stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t фајл_Помак_тип;
#endif
