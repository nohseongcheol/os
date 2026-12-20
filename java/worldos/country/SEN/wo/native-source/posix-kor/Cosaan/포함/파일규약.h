#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int sos_bara_denc(const char *bara_denc_dugal_xabaar_tur, int sos_Jekkal_yi, ...);
int sos_bara_denc_e47823fb(const char *bara_denc_dugal_xabaar_tur, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *mbir, size_t 바이트수);
ssize_t biir_bara_denc_mbir(int 파일서술자, const void *mbir, size_t 바이트수);
int Tej_bara_denc(int 파일서술자);
off_t seet_bara_denc(int 파일서술자, off_t Randal_xëyma, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int dandal_bara_denc_dugal_xabaar_tur(const char *bara_denc_dugal_xabaar_tur);
int Boole_gi_bara_denc_diir(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *nekkin_xëyma);
int 파일서술자제어(int 파일서술자, int ndigel, ...);
#ifdef __cplusplus
}
#endif
#define ngir_jaŋarek_la_xëyma O_RDONLY
#define 쓰기전용 O_WRONLY
#define jàng_bind O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define bara_denc_nekkin stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t bara_denc_Randal_xeet;
#endif
