#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int bula_faele(const char *faele_go_tsenya_tshedimošo_leina, int bula_Dipeakanyo, ...);
int 파일만들기(const char *faele_go_tsenya_tshedimošo_leina, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t 바이트수);
ssize_t ngwala_faele_data(int 파일서술자, const void *data, size_t 바이트수);
int tswalela_faele(int 파일서술자);
off_t nyaka_faele(int 파일서술자, off_t E_Šetšego_boleng, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int tloša_faele_go_tsenya_tshedimošo_leina(const char *faele_go_tsenya_tshedimošo_leina);
int sehlopha_faele_botelele(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *boemo_boleng);
int 파일서술자제어(int 파일서술자, int Taelo, ...);
#ifdef __cplusplus
}
#endif
#define balwago_fela_boleng O_RDONLY
#define 쓰기전용 O_WRONLY
#define bala_ngwala O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define faele_boemo stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t faele_E_Šetšego_thaepa;
#endif
