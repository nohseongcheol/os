#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int قۇرۇش_ھۆججەت(const char *ھۆججەت_كىرگۈزۈش_نامى, int قۇرۇش_تەڭشەك, ...);
int قۇرۇش_ھۆججەت_e47823fb(const char *ھۆججەت_كىرگۈزۈش_نامى, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *مەلۇمات, size_t 바이트수);
ssize_t يازماق_ھۆججەت_مەلۇمات(int 파일서술자, const void *مەلۇمات, size_t 바이트수);
int ئاياغ_ھۆججەت(int 파일서술자);
off_t ئىزدەش_ھۆججەت(int 파일서술자, off_t ئاغما_قىممىتى, int كۆرسىتىش_يىلتىز);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int چىقىرىۋەتمەك_ھۆججەت_كىرگۈزۈش_نامى(const char *ھۆججەت_كىرگۈزۈش_نامى);
int توپ_ھۆججەت_ئۇزۇنلۇق(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ھالەت_قىممىتى);
int 파일서술자제어(int 파일서술자, int بۇيرۇق, ...);
#ifdef __cplusplus
}
#endif
#define ئوقۇشقىلا_بولىدىغان_قىممىتى O_RDONLY
#define 쓰기전용 O_WRONLY
#define ئوقۇش_يېزىش O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ھۆججەت_بىكار stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ھۆججەت_ئاغما_تىپ;
#endif
