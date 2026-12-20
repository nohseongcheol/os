#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ṣí_fáìlì(const char *fáìlì_ìgbéwọlé_orúkọ, int ṣí_Àwọn_ààtò, ...);
int Ṣẹ̀dá_fáìlì(const char *fáìlì_ìgbéwọlé_orúkọ, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *détà, size_t 바이트수);
ssize_t kọ_fáìlì_détà(int 파일서술자, const void *détà, size_t 바이트수);
int pa_dé_fáìlì(int 파일서술자);
off_t ṣàwárí_fáìlì(int 파일서술자, off_t Ìtayọ_iye, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ṣèmúkúro_fáìlì_ìgbéwọlé_orúkọ(const char *fáìlì_ìgbéwọlé_orúkọ);
int ọ̀wọ̀_fáìlì_gígùn(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ipò_iye);
int 파일서술자제어(int 파일서술자, int Àṣẹ, ...);
#ifdef __cplusplus
}
#endif
#define kàn_kàá_iye O_RDONLY
#define 쓰기전용 O_WRONLY
#define tí_a_lè_kà_tí_a_lè_kọ O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define fáìlì_ipò stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t fáìlì_Ìtayọ_irú;
#endif
