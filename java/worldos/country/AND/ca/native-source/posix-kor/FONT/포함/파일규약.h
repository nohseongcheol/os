#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int crear_arxiu(const char *arxiu_introducció_nom, int crear_Configuració, ...);
int Crear_arxiu(const char *arxiu_introducció_nom, mode_t 허가);
ssize_t tancar_arxiu_dades(int 파일서술자, void *dades, size_t byte_COMPT);
ssize_t escriure_arxiu_dades(int 파일서술자, const void *dades, size_t byte_COMPT);
int Tanca_arxiu(int 파일서술자);
off_t cercar_arxiu(int 파일서술자, off_t DESPLAÇAMENT_VALOR, int Project_rel);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int suprimir_arxiu_introducció_nom(const char *arxiu_introducció_nom);
int conjunt_arxiu_durada(int 파일서술자, off_t byte_COMPT);
int 파일저장확정(int 파일서술자);
int tancar_arxiu_estat(int 파일서술자, struct stat *Estat_VALOR);
int 파일서술자제어(int 파일서술자, int Ordre, ...);
#ifdef __cplusplus
}
#endif
#define només_de_lectura_VALOR O_RDONLY
#define 쓰기전용 O_WRONLY
#define lectura_escriptura O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define arxiu_estat stat
typedef size_t byte_COMPT_TIPUS;
typedef ssize_t 입출력결과형;
typedef off_t arxiu_DESPLAÇAMENT_TIPUS;
#endif
