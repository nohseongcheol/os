#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int සාදන්න_ගොනුව(const char *ගොනුව_පිවිසුම_නම, int සාදන්න_පසුතල, ...);
int සාදන්න_ගොනුව_e47823fb(const char *ගොනුව_පිවිසුම_නම, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *දත්ත, size_t 바이트수);
ssize_t ලියන්න_ගොනුව_දත්ත(int 파일서술자, const void *දත්ත, size_t 바이트수);
int වසන්න_ගොනුව(int 파일서술자);
off_t සොයන්න_ගොනුව(int 파일서술자, off_t ඕෆ්සෙට්_අගය, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ඉවත්_කරන්න_ගොනුව_පිවිසුම_නම(const char *ගොනුව_පිවිසුම_නම);
int කට්ටලය_ගොනුව_දිග(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *තත්වය_අගය);
int 파일서술자제어(int 파일서술자, int විධානය, ...);
#ifdef __cplusplus
}
#endif
#define කියවීම්_පමණි_අගය O_RDONLY
#define 쓰기전용 O_WRONLY
#define කියවීම්_ලිවීම් O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ගොනුව_තත්වය stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ගොනුව_ඕෆ්සෙට්_ටයිප්_කරන්න;
#endif
