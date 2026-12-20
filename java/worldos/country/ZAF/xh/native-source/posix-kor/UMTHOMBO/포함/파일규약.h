#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int vula_ifayile(const char *ifayile_ufako_nkcukacha_igama, int vula_Iisetingi, ...);
int yila_ifayile(const char *ifayile_ufako_nkcukacha_igama, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *iingcombolo, size_t 바이트수);
ssize_t bhala_ifayile_iingcombolo(int 파일서술자, const void *iingcombolo, size_t 바이트수);
int vala_ifayile(int 파일서술자);
off_t khangela_ifayile(int 파일서술자, off_t Ukulinganisa_ixabiso, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int shenxisa_ifayile_ufako_nkcukacha_igama(const char *ifayile_ufako_nkcukacha_igama);
int isethi_ifayile_ubude(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *imo_ixabiso);
int 파일서술자제어(int 파일서술자, int Umyalelo, ...);
#ifdef __cplusplus
}
#endif
#define efundwayo_kuphela_ixabiso O_RDONLY
#define 쓰기전용 O_WRONLY
#define funda_bhala O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ifayile_imo stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ifayile_Ukulinganisa_uhlobo;
#endif
