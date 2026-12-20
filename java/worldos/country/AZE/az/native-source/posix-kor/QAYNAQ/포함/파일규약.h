#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int açmaq_fayl(const char *fayl_daxiletmə_ad, int açmaq_Parametrlər, ...);
int yarat_fayl(const char *fayl_daxiletmə_ad, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *verilənlər, size_t bayt_COUNT);
ssize_t yazmaq_fayl_verilənlər(int 파일서술자, const void *verilənlər, size_t bayt_COUNT);
int bağlamaq_fayl(int 파일서술자);
off_t axtarmaq_fayl(int 파일서술자, off_t OFFSET_VALUE, int Project_kök);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int silmək_fayl_daxiletmə_ad(const char *fayl_daxiletmə_ad);
int Dəst_fayl_uzunluq(int 파일서술자, off_t bayt_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *vəziyyət_VALUE);
int 파일서술자제어(int 파일서술자, int Əmr, ...);
#ifdef __cplusplus
}
#endif
#define yalnız_oxunan_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define oxunan_yazılan O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define fayl_vəziyyət stat
typedef size_t bayt_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t fayl_OFFSET_TYPE;
#endif
