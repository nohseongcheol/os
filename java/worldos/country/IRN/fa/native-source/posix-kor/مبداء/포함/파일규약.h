#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ایجاد_فایل(const char *فایل_ورودی_نام, int ایجاد_تنظیمات, ...);
int ایجاد_فایل_e47823fb(const char *فایل_ورودی_نام, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *داده_ها, size_t 바이트수);
ssize_t نوشتن_فایل_داده_ها(int 파일서술자, const void *داده_ها, size_t 바이트수);
int بستن_فایل(int 파일서술자);
off_t جستجو_کردن_فایل(int 파일서술자, off_t جابجایی_لایه_ای_مقدار, int نمایش_دادن_جذر);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int حذف_فایل_ورودی_نام(const char *فایل_ورودی_نام);
int مجموعه_فایل_طول(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *وضعیت_مقدار);
int 파일서술자제어(int 파일서술자, int فرمان, ...);
#ifdef __cplusplus
}
#endif
#define فقط_خواندنی_مقدار O_RDONLY
#define 쓰기전용 O_WRONLY
#define خواندن_نوشتن O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define فایل_وضعیت stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t فایل_جابجایی_لایه_ای_تایپ_کردن;
#endif
