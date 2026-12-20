#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int abrir_Ficheiro(const char *Ficheiro_introdución_nome, int abrir_Configuración, ...);
int crear_Ficheiro(const char *Ficheiro_introdución_nome, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *datos, size_t byte_CONTAR);
ssize_t escribir_Ficheiro_datos(int 파일서술자, const void *datos, size_t byte_CONTAR);
int peche_Ficheiro(int 파일서술자);
off_t buscar_Ficheiro(int 파일서술자, off_t DESPRAZAMENTO_VALOR, int Project_raíz);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int eliminar_Ficheiro_introdución_nome(const char *Ficheiro_introdución_nome);
int conxunto_Ficheiro_duración(int 파일서술자, off_t byte_CONTAR);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Estado_VALOR);
int 파일서술자제어(int 파일서술자, int Orde, ...);
#ifdef __cplusplus
}
#endif
#define só_de_lectura_VALOR O_RDONLY
#define 쓰기전용 O_WRONLY
#define de_lectura_e_escrita O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define ao_corrente_raíz SEEK_CUR
#define 끝기준 SEEK_END
#define Ficheiro_estado stat
typedef size_t byte_CONTAR_TIPO;
typedef ssize_t 입출력결과형;
typedef off_t Ficheiro_DESPRAZAMENTO_TIPO;
#endif
