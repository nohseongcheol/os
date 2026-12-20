#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int avama_Fail(const char *Fail_kirje_nimetus, int avama_Sätted, ...);
int avama_Fail_e47823fb(const char *Fail_kirje_nimetus, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *andmed, size_t bait_COUNT);
ssize_t kirjutamine_Fail_andmed(int 파일서술자, const void *andmed, size_t bait_COUNT);
int Sule_Fail(int 파일서술자);
off_t otsima_Fail(int 파일서술자, off_t nihe_VALUE, int Project_juur);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int eemaldama_Fail_kirje_nimetus(const char *Fail_kirje_nimetus);
int 파일길이정하기(int 파일서술자, off_t bait_COUNT);
int kinnitamine_failisalvestusruum(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Olek_VALUE);
int 파일서술자제어(int 파일서술자, int Käsk, ...);
#ifdef __cplusplus
}
#endif
#define kirjutuskaitstud_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define lühendama_Sisu O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define tähtaja_piires_juur SEEK_CUR
#define 끝기준 SEEK_END
#define Fail_olek stat
typedef size_t bait_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t Fail_nihe_TYPE;
#endif
