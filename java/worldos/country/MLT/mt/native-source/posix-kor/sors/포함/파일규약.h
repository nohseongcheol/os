#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int fetaħ_fajl(const char *fajl_entrata_isem, int fetaħ_Settings, ...);
int ħalaq_fajl(const char *fajl_entrata_isem, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t byte_COUNT);
ssize_t kiteb_fajl_data(int 파일서술자, const void *data, size_t byte_COUNT);
int agħlaq_fajl(int 파일서술자);
off_t fittex_fajl(int 파일서술자, off_t OFFSET_VALUE, int pprojetta_għerq);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int neħħa_fajl_entrata_isem(const char *fajl_entrata_isem);
int sett_fajl_tul(int 파일서술자, off_t byte_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *stat_VALUE);
int 파일서술자제어(int 파일서술자, int kmand, ...);
#ifdef __cplusplus
}
#endif
#define qari_biss_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define qari_kitba O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define fajl_stat stat
typedef size_t byte_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t fajl_OFFSET_TYPE;
#endif
