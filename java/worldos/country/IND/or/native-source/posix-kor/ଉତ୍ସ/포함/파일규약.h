#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ଖୋଲିବା_ଫାଇଲ୍(const char *ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, int ଖୋଲିବା_ସେଟିଂସ୍, ...);
int ସୃଷ୍ଟି_ଫାଇଲ୍(const char *ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ଡାଟା, size_t 바이트수);
ssize_t ଲିଖନ_ଫାଇଲ୍_ଡାଟା(int 파일서술자, const void *ଡାଟା, size_t 바이트수);
int ବନ୍ଦ_ଫାଇଲ୍(int 파일서술자);
off_t ସୀକ୍_ଫାଇଲ୍(int 파일서술자, off_t ଅଫ୍_ସେଟ୍_ମୂଲ୍ୟ, int ପ୍ରୋଜେକ୍ଟ୍_ରୁଟ୍);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ଅପସାରଣ_କରିବା_ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ(const char *ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ);
int ସେଟ୍_ଫାଇଲ୍_ଦୈର୍ଘ୍ୟ(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ସ୍ଥିତି_ମୂଲ୍ୟ_e10195a1);
int 파일서술자제어(int 파일서술자, int ନିର୍ଦ୍ଦେଶ, ...);
#ifdef __cplusplus
}
#endif
#define ରିଡ଼୍_ଓନ୍ଲି_ମୂଲ୍ୟ O_RDONLY
#define 쓰기전용 O_WRONLY
#define ପଢିବା_ଲେଖିବା O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ଫାଇଲ୍_ସ୍ଥିତି stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ଫାଇଲ୍_ଅଫ୍_ସେଟ୍_ଟାଇପ୍_କରିବା;
#endif
