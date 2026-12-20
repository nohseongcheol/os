#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int otvoriť_Súbor(const char *Súbor_položka_názov, int otvoriť_Nastavenia, ...);
int Create_Súbor(const char *Súbor_položka_názov, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *údaje, size_t Byte_COUNT);
ssize_t zapísať_Súbor_údaje(int 파일서술자, const void *údaje, size_t Byte_COUNT);
int Zavrieť_Súbor(int 파일서술자);
off_t hľadať_Súbor(int 파일서술자, off_t Posun_VALUE, int akcia_koreň);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int odobrať_Súbor_položka_názov(const char *Súbor_položka_názov);
int množina_Súbor_dĺžka(int 파일서술자, off_t Byte_COUNT);
int potvrdenie_ukladací_priestor_súborov(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Stav_VALUE);
int 파일서술자제어(int 파일서술자, int Príkaz, ...);
#ifdef __cplusplus
}
#endif
#define iba_na_čítanie_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define na_čítanie_a_zapisovanie O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define skrátiť_Obsah O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define v_termíne_splatnosti_koreň SEEK_CUR
#define 끝기준 SEEK_END
#define Súbor_stav stat
typedef size_t Byte_COUNT_Typ;
typedef ssize_t 입출력결과형;
typedef off_t Súbor_Posun_Typ;
#endif
