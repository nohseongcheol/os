#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int খোলা_ফাইল(const char *ফাইল_ভুক্তি_নাম, int খোলা_সেটিংস, ...);
int ক্রিয়েট_ফাইল(const char *ফাইল_ভুক্তি_নাম, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ডাটা, size_t 바이트수);
ssize_t লেখা_ফাইল_ডাটা(int 파일서술자, const void *ডাটা, size_t 바이트수);
int বন্ধ_ফাইল(int 파일서술자);
off_t সিক_ফাইল(int 파일서술자, off_t অফসেট_মান, int প্রকল্প_মূল);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int সরানো_ফাইল_ভুক্তি_নাম(const char *ফাইল_ভুক্তি_নাম);
int সেট_ফাইল_দৈর্ঘ্য(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *অবস্হা_মান);
int 파일서술자제어(int 파일서술자, int আদেশ, ...);
#ifdef __cplusplus
}
#endif
#define কেবল_পাঠযোগ্য_মান O_RDONLY
#define 쓰기전용 O_WRONLY
#define পঠন_লিখন O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ফাইল_অবস্থা stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ফাইল_অফসেট_টাইপ_করুন;
#endif
