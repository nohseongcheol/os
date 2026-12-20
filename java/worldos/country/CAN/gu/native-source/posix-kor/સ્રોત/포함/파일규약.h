#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int બનાવો_ફાઇલ(const char *ફાઇલ_પ્રવેશ_નામ, int બનાવો_સેટિંગ્સ, ...);
int બનાવો_ફાઇલ_e47823fb(const char *ફાઇલ_પ્રવેશ_નામ, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ડેટા, size_t 바이트수);
ssize_t લખો_ફાઇલ_ડેટા(int 파일서술자, const void *ડેટા, size_t 바이트수);
int બંધ_કરો_ફાઇલ(int 파일서술자);
off_t સીક_ફાઇલ(int 파일서술자, off_t ઑફસેટ_મૂલ્ય, int પ્રોજેક્ટ_રૂટ);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int કાઢી_નાંખો_ફાઇલ_પ્રવેશ_નામ(const char *ફાઇલ_પ્રવેશ_નામ);
int સેટ_ફાઇલ_લંબાઈ(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *સ્થિતિ_મૂલ્ય_e10195a1);
int 파일서술자제어(int 파일서술자, int આદેશ, ...);
#ifdef __cplusplus
}
#endif
#define ફક્ત_વાંચવા_માટે_મૂલ્ય O_RDONLY
#define 쓰기전용 O_WRONLY
#define વાંચન_લેખન O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ફાઇલ_સ્થિતિ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ફાઇલ_ઑફસેટ_લખો;
#endif
