#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int kurema_dosiye(const char *dosiye_icyinjizwa_izina, int kurema_Amagenamiterere, ...);
int kurema_dosiye_e47823fb(const char *dosiye_icyinjizwa_izina, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *amakurushingiro, size_t 바이트수);
ssize_t kwandika_dosiye_amakurushingiro(int 파일서술자, const void *amakurushingiro, size_t 바이트수);
int gufunga_dosiye(int 파일서술자);
off_t 파일위치옮기기(int 파일서술자, off_t Ofuseti_agaciro, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int gukuramo_dosiye_icyinjizwa_izina(const char *dosiye_icyinjizwa_izina);
int itsinda_dosiye_uburebure(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *imimerere_agaciro);
int 파일서술자제어(int 파일서술자, int Icyo_wifuza, ...);
#ifdef __cplusplus
}
#endif
#define soma_gusa_agaciro O_RDONLY
#define 쓰기전용 O_WRONLY
#define gusoma_kwandika O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define dosiye_imimerere stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t 파일위치형;
#endif
