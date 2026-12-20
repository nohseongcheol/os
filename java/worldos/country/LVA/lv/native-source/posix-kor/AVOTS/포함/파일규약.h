#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int atvērt_Fails(const char *Fails_ievade_nosaukums, int atvērt_Iestatījumi, ...);
int atvērt_Fails_e47823fb(const char *Fails_ievade_nosaukums, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *dati, size_t byte_COUNT);
ssize_t rakstīšana_Fails_dati(int 파일서술자, const void *dati, size_t byte_COUNT);
int Aizvērt_Fails(int 파일서술자);
off_t meklēt_Fails(int 파일서술자, off_t Nobīde_VALUE, int Project_sakne);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int noņemt_Fails_ievade_nosaukums(const char *Fails_ievade_nosaukums);
int 파일길이정하기(int 파일서술자, off_t byte_COUNT);
int izpilde_failu_krātuve(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Statuss_VALUE);
int 파일서술자제어(int 파일서술자, int Komanda, ...);
#ifdef __cplusplus
}
#endif
#define tikai_lasāms_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define apraut_Satura_rādītājs O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define pašreizējais_sakne SEEK_CUR
#define 끝기준 SEEK_END
#define Fails_statuss stat
typedef size_t byte_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t Fails_Nobīde_TYPE;
#endif
