#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int matuirli_ini(const char *ini_Iliniku_atiq, int 열기설정, ...);
int 파일만들기(const char *ini_Iliniku_atiq, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *titiqqat, size_t 바이트수);
ssize_t titiraq_ini_titiqqat(int 파일서술자, const void *titiqqat, size_t 바이트수);
int matuli_ini(int 파일서술자);
off_t qinirli_ini(int 파일서술자, off_t 변위, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int sanirvalli_ini_Iliniku_atiq(const char *ini_Iliniku_atiq);
int attiqsimaniit_ini_takininga(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *qanuilinganiq_atuutilik);
int 파일서술자제어(int 파일서술자, int piqujijjut, ...);
#ifdef __cplusplus
}
#endif
#define takugatuinnaq_atuutilik O_RDONLY
#define 쓰기전용 O_WRONLY
#define uqalimaarli_titirarli O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ini_qanuilinganiq stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t 파일위치형;
#endif
