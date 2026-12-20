#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ашу_файл(const char *файл_енгізу_аты, int ашу_Параметрлер, ...);
int жасау_файл(const char *файл_енгізу_аты, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *деректер, size_t 바이트수);
ssize_t жазу_файл_деректер(int 파일서술자, const void *деректер, size_t 바이트수);
int Жабу_файл(int 파일서술자);
off_t іздеу_файл(int 파일서술자, off_t жылжыту_мән_450fc799, int жоба_түбір);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int жою_файл_енгізу_аты(const char *файл_енгізу_аты);
int жинақ_файл_ұзындық(int 파일서술자, off_t 바이트수);
int бекіту_файл_сақтау_орны(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *күй_мән);
int 파일서술자제어(int 파일서술자, int Команда, ...);
#ifdef __cplusplus
}
#endif
#define тек_оқу_үшін_мән O_RDONLY
#define 쓰기전용 O_WRONLY
#define оқу_жазу O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define қысқарту_Мазмұны O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define ток_түбір SEEK_CUR
#define 끝기준 SEEK_END
#define файл_күй stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t файл_жылжыту_Түрі;
#endif
