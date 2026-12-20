#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int opne_fil(const char *fil_oppføring_namn, int opne_Innstillingar, ...);
int Opprett_fil(const char *fil_oppføring_namn, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t byte_COUNT);
ssize_t skrive_fil_data(int 파일서술자, const void *data, size_t byte_COUNT);
int Lukk_fil(int 파일서술자);
off_t søk_fil(int 파일서술자, off_t OFFSET_VALUE, int spegle_rot);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int fjerne_fil_oppføring_namn(const char *fil_oppføring_namn);
int sett_fil_lengd(int 파일서술자, off_t byte_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *status_VALUE);
int 파일서술자제어(int 파일서술자, int Kommando, ...);
#ifdef __cplusplus
}
#endif
#define skriveverna_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define lese_og_skrivetilgang O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define betalt_rot SEEK_CUR
#define avslutte_nullpunkt SEEK_END
#define fil_merkje stat
typedef size_t byte_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t fil_OFFSET_TYPE;
#endif
