#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int crea_Fișier(const char *Fișier_intrare_nume, int crea_Setări, ...);
int crea_Fișier_e47823fb(const char *Fișier_intrare_nume, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *date, size_t byte_COUNT);
ssize_t scriere_Fișier_date(int 파일서술자, const void *date, size_t byte_COUNT);
int închide_Fișier(int 파일서술자);
off_t căuta_Fișier(int 파일서술자, off_t OFFSET_VALUE, int Project_rădăcină);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int elimina_Fișier_intrare_nume(const char *Fișier_intrare_nume);
int set_Fișier_lungime(int 파일서술자, off_t byte_COUNT);
int comitere_Fișiere(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Stare_VALUE);
int 파일서술자제어(int 파일서술자, int Comandă, ...);
#ifdef __cplusplus
}
#endif
#define doar_în_citire_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define citire_scriere O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define trunchia_TOC O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define curent_rădăcină SEEK_CUR
#define 끝기준 SEEK_END
#define Fișier_stare stat
typedef size_t byte_COUNT_Tip;
typedef ssize_t 입출력결과형;
typedef off_t Fișier_OFFSET_Tip;
#endif
