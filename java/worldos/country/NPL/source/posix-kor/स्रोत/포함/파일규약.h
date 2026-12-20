#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int सिर्जना_फाइल(const char *फाइल_प्रविष्टि_नाम, int सिर्जना_सेटिङहरू, ...);
int सिर्जना_फाइल_e47823fb(const char *फाइल_प्रविष्टि_नाम, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *लगत, size_t 바이트수);
ssize_t लेख्नुहोस्_फाइल_लगत(int 파일서술자, const void *लगत, size_t 바이트수);
int बन्द_गर्नुहोस्_फाइल(int 파일서술자);
off_t खोज्नुहोस्_फाइल(int 파일서술자, off_t अफसेट_मान, int परियोजना_रूट);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int हटाउनुहोस्_फाइल_प्रविष्टि_नाम(const char *फाइल_प्रविष्टि_नाम);
int सेट_फाइल_लम्बाइ(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *स्थिति_मान);
int 파일서술자제어(int 파일서술자, int आदेश, ...);
#ifdef __cplusplus
}
#endif
#define पढ्न_मात्र_मान O_RDONLY
#define 쓰기전용 O_WRONLY
#define पढ्न_लेख्_न O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define फाइल_स्थिति stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t फाइल_अफसेट_प्रकार;
#endif
