#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int buɗe_Fayil(const char *Fayil_Mashigar_bayanai_Suna, int buɗe_Saituna, ...);
int ƙirƙíra_Fayil(const char *Fayil_Mashigar_bayanai_Suna, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *Tarin_bayani, size_t 바이트수);
ssize_t Rubuta_Fayil_Tarin_bayani(int 파일서술자, const void *Tarin_bayani, size_t 바이트수);
int Rufe_Fayil(int 파일서술자);
off_t binciko_Fayil(int 파일서술자, off_t Sassautawa_Daraja, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int Cire_Fayil_Mashigar_bayanai_Suna(const char *Fayil_Mashigar_bayanai_Suna);
int zubi_Fayil_Tsawo(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Matsayi_Daraja);
int 파일서술자제어(int 파일서술자, int Umarni, ...);
#ifdef __cplusplus
}
#endif
#define karanta_kawai_Daraja O_RDONLY
#define 쓰기전용 O_WRONLY
#define Rubutuwa_karantuwa O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define Fayil_samuwa stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t Fayil_Sassautawa_rubuta;
#endif
