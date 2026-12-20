#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int გახსნა_ფაილი(const char *ფაილი_შენატანი_სახელი, int გახსნა_პარამეტრები, ...);
int შექმნა_ფაილი(const char *ფაილი_შენატანი_სახელი, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *მონაცემები, size_t 바이트수);
ssize_t ჩაწერა_ფაილი_მონაცემები(int 파일서술자, const void *მონაცემები, size_t 바이트수);
int დახურვა_ფაილი(int 파일서술자);
off_t ძებნა_ფაილი(int 파일서술자, off_t ოფსეტი_მნიშვნელობა, int პროეცირება_ფესვი);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ამოშლა_ფაილი_შენატანი_სახელი(const char *ფაილი_შენატანი_სახელი);
int ნაკრები_ფაილი_სიგრძე(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *სტატუსი_მნიშვნელობა);
int 파일서술자제어(int 파일서술자, int ბრძანება, ...);
#ifdef __cplusplus
}
#endif
#define მხოლოდ_კითხვადი_მნიშვნელობა O_RDONLY
#define 쓰기전용 O_WRONLY
#define ჩაწერა_წაკითხვა O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ფაილი_სტატუსი stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ფაილი_ოფსეტი_აკრეფა;
#endif
