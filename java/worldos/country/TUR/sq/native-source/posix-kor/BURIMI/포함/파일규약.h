#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int hap_skedar(const char *skedar_futje_emër, int hap_cilësimet, ...);
int Krijo_skedar(const char *skedar_futje_emër, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *të_dhëna, size_t bajt_COUNT);
ssize_t shkruaj_skedar_të_dhëna(int 파일서술자, const void *të_dhëna, size_t bajt_COUNT);
int mbyll_skedar(int 파일서술자);
off_t kërko_skedar(int 파일서술자, off_t OFFSET_VALUE, int Project_rrënjë);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int heq_skedar_futje_emër(const char *skedar_futje_emër);
int bashkësi_skedar_gjatësi(int 파일서술자, off_t bajt_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *status_VALUE);
int 파일서술자제어(int 파일서술자, int Komanda, ...);
#ifdef __cplusplus
}
#endif
#define vetëm_për_lexim_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define lexoj_shkruaj O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define skedar_status stat
typedef size_t bajt_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t skedar_OFFSET_TYPE;
#endif
