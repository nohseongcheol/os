#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int buka_fail(const char *fail_pemasukan_nama, int buka_Seting, ...);
int cipta_fail(const char *fail_pemasukan_nama, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t bait_COUNT);
ssize_t tulis_fail_data(int 파일서술자, const void *data, size_t bait_COUNT);
int Tutup_fail(int 파일서술자);
off_t cari_fail(int 파일서술자, off_t Ofset_VALUE, int projek_akar);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int alih_keluar_fail_pemasukan_nama(const char *fail_pemasukan_nama);
int set_fail_kepanjangan(int 파일서술자, off_t bait_COUNT);
int lakukan_storan_fail(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *status_VALUE);
int 파일서술자제어(int 파일서술자, int Perintah, ...);
#ifdef __cplusplus
}
#endif
#define baca_sahaja_VALUE O_RDONLY
#define tulis_sahaja_VALUE O_WRONLY
#define baca_tulis O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define potong_TOC O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define status_fail stat
typedef size_t bait_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t fail_Ofset_TYPE;
#endif
