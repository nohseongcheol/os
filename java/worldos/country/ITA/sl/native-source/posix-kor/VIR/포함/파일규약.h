#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int odprto_Datoteka(const char *Datoteka_vnos_ime, int odprto_Nastavitve, ...);
int Ustvari_Datoteka(const char *Datoteka_vnos_ime, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *podatki, size_t bajt_COUNT);
ssize_t pisati_Datoteka_podatki(int 파일서술자, const void *podatki, size_t bajt_COUNT);
int Zapri_Datoteka(int 파일서술자);
off_t iskati_Datoteka(int 파일서술자, off_t odmik_VALUE, int pobuda_koren);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int odstraniti_Datoteka_vnos_ime(const char *Datoteka_vnos_ime);
int 파일길이정하기(int 파일서술자, off_t bajt_COUNT);
int potrjevanje_datotečna_shramba(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *stanje_VALUE);
int 파일서술자제어(int 파일서술자, int Ukaz, ...);
#ifdef __cplusplus
}
#endif
#define samo_za_branje_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define branje_pisanje O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define sprotno_koren SEEK_CUR
#define 끝기준 SEEK_END
#define Datoteka_stanje stat
typedef size_t bajt_COUNT_Tip;
typedef ssize_t 입출력결과형;
typedef off_t Datoteka_odmik_Tip;
#endif
