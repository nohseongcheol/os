#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int buat_file(const char *file_entri_nama, int buat_Pengaturan, ...);
int Buat_file(const char *file_entri_nama, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t byte_COUNT);
ssize_t tulis_file_data(int 파일서술자, const void *data, size_t byte_COUNT);
int Tutup_file(int 파일서술자);
off_t cari_file(int 파일서술자, off_t OFFSET_VALUE, int Tugas_akar);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int hapus_file_entri_nama(const char *file_entri_nama);
int set_file_panjang(int 파일서술자, off_t byte_COUNT);
int penerapan_Files(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Status_VALUE);
int 파일서술자제어(int 파일서술자, int perintah, ...);
#ifdef __cplusplus
}
#endif
#define baca_saja_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define baca_tulis O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define saat_ini_akar SEEK_CUR
#define 끝기준 SEEK_END
#define status_berkas stat
typedef size_t byte_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t file_OFFSET_TYPE;
#endif
