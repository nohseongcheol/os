#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int திற_கோப்பு(const char *கோப்பு_உள்ளீடு_பெயர், int திற_அமைப்புகள், ...);
int உருவாக்கு_கோப்பு(const char *கோப்பு_உள்ளீடு_பெயர், mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *தரவு, size_t 바이트수);
ssize_t எழுது_கோப்பு_தரவு(int 파일서술자, const void *தரவு, size_t 바이트수);
int மூடு_கோப்பு(int 파일서술자);
off_t தேடு_கோப்பு(int 파일서술자, off_t ஆஃப்செட்_மதிப்பு, int திட்டப்பணி_மூலம்);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int அகற்று_கோப்பு_உள்ளீடு_பெயர்(const char *கோப்பு_உள்ளீடு_பெயர்);
int அமை_கோப்பு_நீளம்(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *நிலை_மதிப்பு_e10195a1);
int 파일서술자제어(int 파일서술자, int கட்டளை, ...);
#ifdef __cplusplus
}
#endif
#define படிக்க_மட்டும்_மதிப்பு O_RDONLY
#define எழுதுதல்_மட்டும்_மதிப்பு O_WRONLY
#define படிக்க_எழுத O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define கோப்பு_நிலை stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t கோப்பு_ஆஃப்செட்_வகை;
#endif
