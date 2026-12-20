#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int skapa_fil(const char *fil_post_namn, int skapa_Inställningar, ...);
int Skapa_fil(const char *fil_post_namn, mode_t beviljande_behörighet);
ssize_t läsa_fil_data(int 파일서술자, void *data, size_t byte_ANTAL);
ssize_t skriva_fil_data(int 파일서술자, const void *data, size_t byte_ANTAL);
int Stäng_fil(int 파일서술자);
off_t söka_fil(int 파일서술자, off_t FÖRSKJUTNING_värde, int åtgärd_rot);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ta_bort_fil_post_namn(const char *fil_post_namn);
int uppsättning_fil_längd(int 파일서술자, off_t byte_ANTAL);
int incheckning_Files(int 파일서술자);
int läsa_fil_status(int 파일서술자, struct stat *status_värde);
int 파일서술자제어(int 파일서술자, int kommando, ...);
#ifdef __cplusplus
}
#endif
#define skrivskyddad_värde O_RDONLY
#define 쓰기전용 O_WRONLY
#define läsa_skriva O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define trimma_Innehåll O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define aktuellt_rot SEEK_CUR
#define avsluta_origo SEEK_END
#define filstatus stat
typedef size_t byte_ANTAL_Typ;
typedef ssize_t 입출력결과형;
typedef off_t fil_FÖRSKJUTNING_Typ;
#endif
