#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int skep_lêer(const char *lêer_inskrywing_naam, int skep_Instellings, ...);
int Skep_lêer(const char *lêer_inskrywing_naam, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t greep_COUNT);
ssize_t skryf_lêer_data(int 파일서술자, const void *data, size_t greep_COUNT);
int sluit_lêer(int 파일서술자);
off_t soek_lêer(int 파일서술자, off_t OFFSET_VALUE, int Project_wortel);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int verwyder_lêer_inskrywing_naam(const char *lêer_inskrywing_naam);
int stel_lêer_lengte(int 파일서술자, off_t greep_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *stand_VALUE);
int 파일서술자제어(int 파일서술자, int Opdrag, ...);
#ifdef __cplusplus
}
#endif
#define leesalleen_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define lees_skryf O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define lêer_stand stat
typedef size_t greep_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t lêer_OFFSET_TYPE;
#endif
