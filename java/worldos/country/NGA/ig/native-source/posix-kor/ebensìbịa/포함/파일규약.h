#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int mepee_ọbọakwụkwọ(const char *ọbọakwụkwọ_ndebà_akara_ahà, int mepee_Mwube, ...);
int mepụta_ọbọakwụkwọ(const char *ọbọakwụkwọ_ndebà_akara_ahà, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *datà, size_t 바이트수);
ssize_t dee_ọbọakwụkwọ_datà(int 파일서술자, const void *datà, size_t 바이트수);
int mmechi_ọbọakwụkwọ(int 파일서술자);
off_t ọchịchọ_ọbọakwụkwọ(int 파일서술자, off_t Nnokwata_valuu, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int wepụ_ọbọakwụkwọ_ndebà_akara_ahà(const char *ọbọakwụkwọ_ndebà_akara_ahà);
int Seti_ọbọakwụkwọ_ogologo(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ọnọdụ_valuu);
int 파일서술자제어(int 파일서술자, int Ntiiwu, ...);
#ifdef __cplusplus
}
#endif
#define ọgụgụ_naanị_valuu O_RDONLY
#define 쓰기전용 O_WRONLY
#define gụọ_dèe O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ọbọakwụkwọ_ọnọdụ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ọbọakwụkwọ_Nnokwata_pinye;
#endif
