#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int തുറക്കുക_ഫയല്(const char *ഫയല്_എന്_ട്രി_നാ_മം, int തുറക്കുക_ക്രമീകരണം, ...);
int സൃഷ്_ടിക്കുക_ഫയല്(const char *ഫയല്_എന്_ട്രി_നാ_മം, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ഡാറ്റാ, size_t 바이트수);
ssize_t റൈറ്റ്_ചെയ്യുക_ഫയല്_ഡാറ്റാ(int 파일서술자, const void *ഡാറ്റാ, size_t 바이트수);
int അടയ്ക്കുക_ഫയല്(int 파일서술자);
off_t തിരയുക_ഫയല്(int 파일서술자, off_t ഓഫ്_സെറ്റ്_മൂല്യം, int പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int നീക്കംചെയ്യുക_ഫയല്_എന്_ട്രി_നാ_മം(const char *ഫയല്_എന്_ട്രി_നാ_മം);
int ഗണം_ഫയല്_ദൈര്_ഘ്യം(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *അവസ്ഥ_മൂല്യം);
int 파일서술자제어(int 파일서술자, int ആജ്ഞ, ...);
#ifdef __cplusplus
}
#endif
#define വായന_മാത്രം_മൂല്യം O_RDONLY
#define എഴുതാന്_മാത്രം_മൂല്യം O_WRONLY
#define വായനാ_റൈറ്റ് O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ഫയല്_അവസ്ഥ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ഫയല്_ഓഫ്_സെറ്റ്_ടൈപ്പ്_ചെയ്യുക;
#endif
