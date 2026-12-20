#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int کردنەوە_فایل(const char *فایل_تێنووسین_ناو, int کردنەوە_ڕێكبەندەكان, ...);
int دروستکردن_فایل(const char *فایل_تێنووسین_ناو, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *دەیتا, size_t 바이트수);
ssize_t ڕایت_کردن_فایل_دەیتا(int 파일서술자, const void *دەیتا, size_t 바이트수);
int داخستن_فایل(int 파일서술자);
off_t گەڕان_فایل(int 파일서술자, off_t ئۆفسێت_نرخ, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int لابردن_فایل_تێنووسین_ناو(const char *فایل_تێنووسین_ناو);
int سێت_فایل_درێژی(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *دۆخ_نرخ);
int 파일서술자제어(int 파일서술자, int فەرمان, ...);
#ifdef __cplusplus
}
#endif
#define تەنیا_دەخوێنرێتەوە_نرخ O_RDONLY
#define 쓰기전용 O_WRONLY
#define خوێندن_نووسین O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define فایل_دۆخ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t فایل_ئۆفسێت_چاپکردن;
#endif
