#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int פתח_קובץ(const char *קובץ_ערך_שם, int פתח_הגדרות, ...);
int ליצור_קובץ(const char *קובץ_ערך_שם, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *נתונים, size_t 바이트수);
ssize_t כתיבה_קובץ_נתונים(int 파일서술자, const void *נתונים, size_t 바이트수);
int סגור_קובץ(int 파일서술자);
off_t חפש_קובץ(int 파일서술자, off_t היסט_ערך, int לשקף_בסיס);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int הסר_קובץ_ערך_שם(const char *קובץ_ערך_שם);
int 파일길이정하기(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *מצב_ערך);
int 파일서술자제어(int 파일서술자, int פקודה, ...);
#ifdef __cplusplus
}
#endif
#define לקריאה_בלבד_ערך O_RDONLY
#define כתיבה_בלבד_ערך O_WRONLY
#define קריאה_כתיבה O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define נוכחי_בסיס SEEK_CUR
#define סיים_שיחה_מקור SEEK_END
#define קובץ_מצב stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t קובץ_היסט_כתב;
#endif
