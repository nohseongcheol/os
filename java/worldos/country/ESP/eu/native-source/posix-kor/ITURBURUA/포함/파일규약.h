#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ireki_fitxategi(const char *fitxategi_sarrera_izen, int ireki_Ezarpenak, ...);
int sortu_fitxategi(const char *fitxategi_sarrera_izen, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *datuak, size_t byte_ZENBATU);
ssize_t idatzi_fitxategi_datuak(int 파일서술자, const void *datuak, size_t byte_ZENBATU);
int itxi_fitxategi(int 파일서술자);
off_t bilatu_fitxategi(int 파일서술자, off_t Geruzak_balio, int Project_erro);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int kendu_fitxategi_sarrera_izen(const char *fitxategi_sarrera_izen);
int sorta_fitxategi_luzera(int 파일서술자, off_t byte_ZENBATU);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Egoera_balio);
int 파일서술자제어(int 파일서술자, int Komandoa, ...);
#ifdef __cplusplus
}
#endif
#define irakurtzeko_soilik_balio O_RDONLY
#define 쓰기전용 O_WRONLY
#define irakurri_idatzi O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define fitxategi_egoera stat
typedef size_t byte_ZENBATU_MOTA;
typedef ssize_t 입출력결과형;
typedef off_t fitxategi_Geruzak_MOTA;
#endif
