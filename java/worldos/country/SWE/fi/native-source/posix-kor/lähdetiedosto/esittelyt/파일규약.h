#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int avata_Tiedosto(const char *Tiedosto_merkintä_nimi, int avata_Asetukset, ...);
int Luo_Tiedosto(const char *Tiedosto_merkintä_nimi, mode_t 허가);
ssize_t lukea_Tiedosto_data(int 파일서술자, void *data, size_t tavu_LASKE);
ssize_t kirjoitus_Tiedosto_data(int 파일서술자, const void *data, size_t tavu_LASKE);
int Sulje_Tiedosto(int 파일서술자);
off_t hae_Tiedosto(int 파일서술자, off_t SIIRTYMÄ_ARVO, int aloite_juuri);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int poistaa_Tiedosto_merkintä_nimi(const char *Tiedosto_merkintä_nimi);
int ryhmä_Tiedosto_kesto(int 파일서술자, off_t tavu_LASKE);
int vahvistaa_muutokset_Files(int 파일서술자);
int lukea_Tiedosto_tila(int 파일서술자, struct stat *Tila_ARVO);
int 파일서술자제어(int 파일서술자, int komento, ...);
#ifdef __cplusplus
}
#endif
#define vain_luku_ARVO O_RDONLY
#define 쓰기전용 O_WRONLY
#define luku_ja_kirjoitus O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define nykyinen_juuri SEEK_CUR
#define lopettaa_puhelu_origo SEEK_END
#define tiedoston_tila stat
typedef size_t tavu_LASKE_TYYPPI;
typedef ssize_t 입출력결과형;
typedef off_t Tiedosto_SIIRTYMÄ_TYYPPI;
#endif
