#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int нээх_файл(const char *файл_оролт_нэр, int нээх_Тохиргоо, ...);
int үүсгэх_файл(const char *файл_оролт_нэр, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *өгөгдөл, size_t 바이트수);
ssize_t бичих_файл_өгөгдөл(int 파일서술자, const void *өгөгдөл, size_t 바이트수);
int хаах_файл(int 파일서술자);
off_t хайх_файл(int 파일서술자, off_t Оффсет_утга, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int арилгах_файл_оролт_нэр(const char *файл_оролт_нэр);
int багц_файл_урт(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *төлөв_утга);
int 파일서술자제어(int 파일서술자, int Тушаал, ...);
#ifdef __cplusplus
}
#endif
#define зөвхөн_унших_утга O_RDONLY
#define 쓰기전용 O_WRONLY
#define унших_бичих O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define файл_төлөв stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t файл_Оффсет_бичих;
#endif
