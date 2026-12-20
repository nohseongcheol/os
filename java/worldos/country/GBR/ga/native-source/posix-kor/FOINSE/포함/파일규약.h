#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int oscail_comhad(const char *comhad_iontráil_ainm, int oscail_Socruithe, ...);
int Create_comhad(const char *comhad_iontráil_ainm, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *sonraí, size_t beart_COUNT);
ssize_t scríobh_comhad_sonraí(int 파일서술자, const void *sonraí, size_t beart_COUNT);
int dún_comhad(int 파일서술자);
off_t lorg_comhad(int 파일서술자, off_t OFFSET_VALUE, int teilgean_fréamh);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int bain_comhad_iontráil_ainm(const char *comhad_iontráil_ainm);
int tacar_comhad_fad(int 파일서술자, off_t beart_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *staid_VALUE);
int 파일서술자제어(int 파일서술자, int Ordú, ...);
#ifdef __cplusplus
}
#endif
#define inléite_amháin_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define inléite_inscríofa O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define comhad_staid stat
typedef size_t beart_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t comhad_OFFSET_TYPE;
#endif
