#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int bula_faele(const char *faele_tsenyo_leina, int bula_Diseting, ...);
int tlhama_faele(const char *faele_tsenyo_leina, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *tshedimosetso, size_t 바이트수);
ssize_t kwala_faele_tshedimosetso(int 파일서술자, const void *tshedimosetso, size_t 바이트수);
int tswala_faele(int 파일서술자);
off_t batla_faele(int 파일서술자, off_t Baya_ka_Tekatekanyo_Boleng, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int tlosa_faele_tsenyo_leina(const char *faele_tsenyo_leina);
int sete_faele_boleele(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *kemo_Boleng);
int 파일서술자제어(int 파일서술자, int Taelo, ...);
#ifdef __cplusplus
}
#endif
#define puiso_fela_Boleng O_RDONLY
#define 쓰기전용 O_WRONLY
#define buisa_kwala O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define faele_kemo stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t faele_Baya_ka_Tekatekanyo_tlanya;
#endif
