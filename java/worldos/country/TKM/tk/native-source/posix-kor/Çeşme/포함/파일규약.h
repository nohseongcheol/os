#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int aç_faýl(const char *faýl_girizmeklik_at, int aç_Sazlamalar, ...);
int döretmek_faýl(const char *faýl_girizmeklik_at, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *maglumat, size_t 바이트수);
ssize_t ýaz_faýl_maglumat(int 파일서술자, const void *maglumat, size_t 바이트수);
int ýap_faýl(int 파일서술자);
off_t gözle_faýl(int 파일서술자, off_t Süýşüriş_baha, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int aýyr_faýl_girizmeklik_at(const char *faýl_girizmeklik_at);
int köplük_faýl_dowamlylyk(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ýagdaý_baha);
int 파일서술자제어(int 파일서술자, int buýruk, ...);
#ifdef __cplusplus
}
#endif
#define diňe_okalýan_baha O_RDONLY
#define 쓰기전용 O_WRONLY
#define okalýan_ýazylýan O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define faýl_ýagdaý stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t faýl_Süýşüriş_ýaz;
#endif
