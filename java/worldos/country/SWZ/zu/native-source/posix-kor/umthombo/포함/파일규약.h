#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int vula_ifayela(const char *ifayela_okufakwayo_igama, int vula_Amasethingi, ...);
int yakha_ifayela(const char *ifayela_okufakwayo_igama, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *imininingwane, size_t 바이트수);
ssize_t bhala_ifayela_imininingwane(int 파일서술자, const void *imininingwane, size_t 바이트수);
int vala_ifayela(int 파일서술자);
off_t cinga_ifayela(int 파일서술자, off_t I_ofisethi_inani, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int khipha_ifayela_okufakwayo_igama(const char *ifayela_okufakwayo_igama);
int isethi_ifayela_ubude(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *isimo_inani);
int 파일서술자제어(int 파일서술자, int Umlayelo, ...);
#ifdef __cplusplus
}
#endif
#define fundwayo_kuphela_inani O_RDONLY
#define 쓰기전용 O_WRONLY
#define fundeka_bhaleka O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ifayela_isimo stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ifayela_I_ofisethi_thayipha;
#endif
