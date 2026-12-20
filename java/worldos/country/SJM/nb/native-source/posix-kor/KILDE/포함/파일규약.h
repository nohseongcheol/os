#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int åpen_Fil(const char *Fil_oppføring_navn, int åpen_Innstillinger, ...);
int åpne_Fil(const char *Fil_oppføring_navn, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t byte_ANTALL);
ssize_t skrive_Fil_data(int 파일서술자, const void *data, size_t byte_ANTALL);
int Lukk_Fil(int 파일서술자);
off_t søk_Fil(int 파일서술자, off_t FORSKYVNING_VERDI, int speile_rot);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int fjerne_Fil_oppføring_navn(const char *Fil_oppføring_navn);
int sett_Fil_lengde(int 파일서술자, off_t byte_ANTALL);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *status_VERDI);
int 파일서술자제어(int 파일서술자, int Kommando, ...);
#ifdef __cplusplus
}
#endif
#define skrivebeskyttet_VERDI O_RDONLY
#define 쓰기전용 O_WRONLY
#define lese_og_skrive O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define avkorte_Innhold O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define betalt_rot SEEK_CUR
#define avslutte_en_samtale_origo SEEK_END
#define Fil_status stat
typedef size_t byte_ANTALL_Type;
typedef ssize_t 입출력결과형;
typedef off_t Fil_FORSKYVNING_Type;
#endif
