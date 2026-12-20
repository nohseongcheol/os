#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ٺاھيو_فائل(const char *فائل_داخلا_نالو, int ٺاھيو_سيٽنگون, ...);
int ٺاھيو_فائل_e47823fb(const char *فائل_داخلا_نالو, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ڪوائف, size_t 바이트수);
ssize_t لکو_فائل_ڪوائف(int 파일서술자, const void *ڪوائف, size_t 바이트수);
int بند_ڪرڻ_فائل(int 파일서술자);
off_t ڳولا_فائل(int 파일서술자, off_t آف_سيٽ_قدر, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int هٽايو_فائل_داخلا_نالو(const char *فائل_داخلا_نالو);
int سيٽ_فائل_لمبائي(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *حالت_قدر);
int 파일서술자제어(int 파일서술자, int حڪم, ...);
#ifdef __cplusplus
}
#endif
#define صرف_مطالعو_قدر O_RDONLY
#define 쓰기전용 O_WRONLY
#define پڙهڻ_لکڻ O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define فائل_حالت stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t فائل_آف_سيٽ_قسم;
#endif
