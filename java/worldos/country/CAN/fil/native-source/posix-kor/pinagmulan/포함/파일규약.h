#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int buksan_file(const char *file_pagpasok_pangalan, int buksan_Mga_Setting, ...);
int Create_file(const char *file_pagpasok_pangalan, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t byte_COUNT);
ssize_t sumulat_file_data(int 파일서술자, const void *data, size_t byte_COUNT);
int isara_file(int 파일서술자);
off_t i_seek_file(int 파일서술자, off_t OFFSET_VALUE, int Project_root);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int tanggalin_file_pagpasok_pangalan(const char *file_pagpasok_pangalan);
int set_file_haba(int 파일서술자, off_t byte_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *katayuan_VALUE);
int 파일서술자제어(int 파일서술자, int utos, ...);
#ifdef __cplusplus
}
#endif
#define mababasa_lamang_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define nababasa_nasusulatan O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define file_katayuan stat
typedef size_t byte_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t file_OFFSET_TYPE;
#endif
