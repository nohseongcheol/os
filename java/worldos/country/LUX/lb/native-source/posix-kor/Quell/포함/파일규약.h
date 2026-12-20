#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ariichten_Fichier(const char *Fichier_Agab_Numm, int ariichten_Astellungen, ...);
int Create_Fichier(const char *Fichier_Agab_Numm, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *Daten, size_t Byte_COUNT);
ssize_t schreiwen_Fichier_Daten(int 파일서술자, const void *Daten, size_t Byte_COUNT);
int Clôture_Fichier(int 파일서술자);
off_t sichen_Fichier(int 파일서술자, off_t OFFSET_VALUE, int projezéieren_Racinn);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ewechhuelen_Fichier_Agab_Numm(const char *Fichier_Agab_Numm);
int Saz_Fichier_Längt(int 파일서술자, off_t Byte_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Status_VALUE);
int 파일서술자제어(int 파일서술자, int Befeel, ...);
#ifdef __cplusplus
}
#endif
#define schreifgeschützt_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define lies_schreiffäeg O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define Fichier_Status stat
typedef size_t Byte_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t Fichier_OFFSET_TYPE;
#endif
