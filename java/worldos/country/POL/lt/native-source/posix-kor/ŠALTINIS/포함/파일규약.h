#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int kurti_Failas(const char *Failas_įrašas_pavadinimas, int kurti_Parametrai, ...);
int kurti_Failas_e47823fb(const char *Failas_įrašas_pavadinimas, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *duomenys, size_t baitas_COUNT);
ssize_t rašymas_Failas_duomenys(int 파일서술자, const void *duomenys, size_t baitas_COUNT);
int Uždaryti_Failas(int 파일서술자);
off_t ieškoti_Failas(int 파일서술자, off_t OFFSET_VALUE, int Project_šaknis);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int pašalinti_Failas_įrašas_pavadinimas(const char *Failas_įrašas_pavadinimas);
int 파일길이정하기(int 파일서술자, off_t baitas_COUNT);
int vykdymas_failų_saugykla(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Būsena_VALUE);
int 파일서술자제어(int 파일서술자, int Komanda, ...);
#ifdef __cplusplus
}
#endif
#define tik_skaitomas_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define trumpinti_Turinys O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define dabartinis_šaknis SEEK_CUR
#define 끝기준 SEEK_END
#define Failas_būsena stat
typedef size_t baitas_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t Failas_OFFSET_TYPE;
#endif
