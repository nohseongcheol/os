#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int agor_ffeil(const char *ffeil_cofnod_enw, int agor_Gosodiadau, ...);
int Creu_ffeil(const char *ffeil_cofnod_enw, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t beit_COUNT);
ssize_t ysgrifennu_ffeil_data(int 파일서술자, const void *data, size_t beit_COUNT);
int cau_ffeil(int 파일서술자);
off_t chwilio_ffeil(int 파일서술자, off_t OFFSET_VALUE, int prosiect_gwraidd);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int tynnu_ffeil_cofnod_enw(const char *ffeil_cofnod_enw);
int set_ffeil_hyd(int 파일서술자, off_t beit_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *cyflwr_VALUE);
int 파일서술자제어(int 파일서술자, int Gorchymyn, ...);
#ifdef __cplusplus
}
#endif
#define darllen_yn_unig_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define darllen_ysgrifennu O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ffeil_cyflwr stat
typedef size_t beit_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t ffeil_OFFSET_TYPE;
#endif
