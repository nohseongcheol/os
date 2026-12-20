#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int kreirati_fajl(const char *fajl_unos_naziv, int kreirati_Postavke, ...);
int Create_fajl(const char *fajl_unos_naziv, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *podaci, size_t bajt_COUNT);
ssize_t pisati_fajl_podaci(int 파일서술자, const void *podaci, size_t bajt_COUNT);
int zatvoriti_fajl(int 파일서술자);
off_t tražiti_fajl(int 파일서술자, off_t Pomak_VALUE, int projicirati_koijen);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ukloniti_fajl_unos_naziv(const char *fajl_unos_naziv);
int skup_fajl_dužina(int 파일서술자, off_t bajt_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *stanje_VALUE);
int 파일서술자제어(int 파일서술자, int Naredba, ...);
#ifdef __cplusplus
}
#endif
#define samo_za_čitanje_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define i_za_čitanje_i_za_pisanje O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define trenutno_koijen SEEK_CUR
#define 끝기준 SEEK_END
#define fajl_stanje stat
typedef size_t bajt_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t fajl_Pomak_TYPE;
#endif
