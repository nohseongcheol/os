#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int opið_skrá(const char *skrá_færsla_heiti, int opið_Stillingar, ...);
int stofna_skrá(const char *skrá_færsla_heiti, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *gögn, size_t bæti_COUNT);
ssize_t skrifa_skrá_gögn(int 파일서술자, const void *gögn, size_t bæti_COUNT);
int loka_skrá(int 파일서술자);
off_t leita_skrá(int 파일서술자, off_t OFFSET_VALUE, int verk_rót);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int fjarlægja_skrá_færsla_heiti(const char *skrá_færsla_heiti);
int sett_skrá_lengd(int 파일서술자, off_t bæti_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *staða_VALUE_e10195a1);
int 파일서술자제어(int 파일서술자, int Skipun, ...);
#ifdef __cplusplus
}
#endif
#define skrifvarið_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define les_skrifheimild O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define skrá_staða stat
typedef size_t bæti_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t skrá_OFFSET_TYPE;
#endif
