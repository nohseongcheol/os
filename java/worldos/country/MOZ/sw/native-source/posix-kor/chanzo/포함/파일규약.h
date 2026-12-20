#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int unda_faili(const char *faili_ingizo_jina, int unda_Mipangilio, ...);
int unda_faili_e47823fb(const char *faili_ingizo_jina, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t 바이트수);
ssize_t andika_faili_data(int 파일서술자, const void *data, size_t 바이트수);
int funga_faili(int 파일서술자);
off_t tafuta_faili(int 파일서술자, off_t Chipua_thamani, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ondoa_faili_ingizo_jina(const char *faili_ingizo_jina);
int seti_faili_urefu(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *hali_thamani);
int 파일서술자제어(int 파일서술자, int amri, ...);
#ifdef __cplusplus
}
#endif
#define soma_tu_thamani O_RDONLY
#define 쓰기전용 O_WRONLY
#define soma_andika O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define faili_hali stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t faili_Chipua_aina;
#endif
