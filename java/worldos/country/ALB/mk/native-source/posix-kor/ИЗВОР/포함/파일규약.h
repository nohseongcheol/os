#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int отвори_датотека(const char *датотека_внес_име, int отвори_Параметри, ...);
int Create_датотека(const char *датотека_внес_име, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *податоци, size_t бајт_COUNT);
ssize_t запиши_датотека_податоци(int 파일서술자, const void *податоци, size_t бајт_COUNT);
int затвори_датотека(int 파일서술자);
off_t пребарај_датотека(int 파일서술자, off_t OFFSET_VALUE, int Project_корен);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int отстрани_датотека_внес_име(const char *датотека_внес_име);
int збир_датотека_должина(int 파일서술자, off_t бајт_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *статус_VALUE);
int 파일서술자제어(int 파일서술자, int Команда, ...);
#ifdef __cplusplus
}
#endif
#define само_за_читање_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define чита_пишува O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define датотека_статус stat
typedef size_t бајт_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t датотека_OFFSET_TYPE;
#endif
