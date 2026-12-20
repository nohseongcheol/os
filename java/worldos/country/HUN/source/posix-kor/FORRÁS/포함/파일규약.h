#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int készít_Fájl(const char *Fájl_bejegyzés_név, int készít_Gépház, ...);
int készít_Fájl_e47823fb(const char *Fájl_bejegyzés_név, mode_t engedély_engedély);
ssize_t 파일자료읽기(int 파일서술자, void *adat, size_t bájt_DARAB);
ssize_t ír_Fájl_adat(int 파일서술자, const void *adat, size_t bájt_DARAB);
int bezár_Fájl(int 파일서술자);
off_t keres_Fájl(int 파일서술자, off_t Ofszet_ÉRTÉK, int teendő_gyök);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int eltávolít_Fájl_bejegyzés_név(const char *Fájl_bejegyzés_név);
int halmaz_Fájl_hossz(int 파일서술자, off_t bájt_DARAB);
int véglegesít_Files(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Állapot_ÉRTÉK);
int 파일서술자제어(int 파일서술자, int Parancs, ...);
#ifdef __cplusplus
}
#endif
#define írásvédett_ÉRTÉK O_RDONLY
#define 쓰기전용 O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define vág_Tartalom O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define aktuális_gyök SEEK_CUR
#define megszüntet_eredet SEEK_END
#define Fájl_állapot stat
typedef size_t bájt_DARAB_beír;
typedef ssize_t 입출력결과형;
typedef off_t Fájl_Ofszet_beír;
#endif
