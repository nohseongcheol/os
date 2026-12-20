#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int fosgail_faidhle(const char *faidhle_cur_a_steach_ainm, int fosgail_roghainnean, ...);
int Create_faidhle(const char *faidhle_cur_a_steach_ainm, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *dàta, size_t baidht_COUNT);
ssize_t sgrìobh_faidhle_dàta(int 파일서술자, const void *dàta, size_t baidht_COUNT);
int dùin_faidhle(int 파일서술자);
off_t sir_faidhle(int 파일서술자, off_t OFFSET_VALUE, int tilg_freumh);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int thoir_air_falbh_faidhle_cur_a_steach_ainm(const char *faidhle_cur_a_steach_ainm);
int seata_faidhle_faid(int 파일서술자, off_t baidht_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *cor_VALUE);
int 파일서술자제어(int 파일서술자, int àithne, ...);
#ifdef __cplusplus
}
#endif
#define ri_leughadh_a_mhàin_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define so_leughte_so_sgrìobhte O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define faidhle_cor stat
typedef size_t baidht_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t faidhle_OFFSET_TYPE;
#endif
