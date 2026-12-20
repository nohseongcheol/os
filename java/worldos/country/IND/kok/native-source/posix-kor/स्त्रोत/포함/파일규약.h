#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int उगडचें_फायल(const char *फायल_प्रवेश_नांव, int उगडचें_मांडावळी, ...);
int निर्माण_करचें_फायल(const char *फायल_प्रवेश_नांव, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *डेटा, size_t बायट_COUNT);
ssize_t बरोवचें_फायल_डेटा(int 파일서술자, const void *डेटा, size_t बायट_COUNT);
int शेवट_फायल(int 파일서술자);
off_t सोद_फायल(int 파일서술자, off_t ऑफसॅट_मोल, int प्रॉजॅक्ट_रूट);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int काडचें_फायल_प्रवेश_नांव(const char *फायल_प्रवेश_नांव);
int संच_फायल_लांबाय(int 파일서술자, off_t बायट_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *स्थिती_मोल_e10195a1);
int 파일서술자제어(int 파일서술자, int आदेश, ...);
#ifdef __cplusplus
}
#endif
#define फकत_वाचचें_मोल O_RDONLY
#define 쓰기전용 O_WRONLY
#define वाचन_बरप O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define फायल_स्थिती stat
typedef size_t बायट_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t फायल_ऑफसॅट_TYPE;
#endif
