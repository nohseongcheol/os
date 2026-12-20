#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int খোলক_ফাইল(const char *ফাইল_প্রবিষ্ট_নাম, int খোলক_ছেটিংছ, ...);
int ক্ৰিয়েট_ফাইল(const char *ফাইল_প্রবিষ্ট_নাম, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ডাটা, size_t 바이트수);
ssize_t লিখক_ফাইল_ডাটা(int 파일서술자, const void *ডাটা, size_t 바이트수);
int বন্ধ_কৰক_ফাইল(int 파일서술자);
off_t ছীক_ফাইল(int 파일서술자, off_t অফছেট_মান, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int আঁতৰাওক_ফাইল_প্রবিষ্ট_নাম(const char *ফাইল_প্রবিষ্ট_নাম);
int ছেট_ফাইল_দৈর্ঘ্য(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *অৱস্থা_মান);
int 파일서술자제어(int 파일서술자, int কমান্ড, ...);
#ifdef __cplusplus
}
#endif
#define ৰিড_অনলি_মান O_RDONLY
#define 쓰기전용 O_WRONLY
#define পঢ়িব_লিখিব_পৰা O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ফাইল_অৱস্থা stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ফাইল_অফছেট_প্ৰকাৰ;
#endif
