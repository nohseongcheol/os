#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int кушодан_файл(const char *файл_ворида_ном, int кушодан_Танзимот, ...);
int эҷод_кардан_файл(const char *файл_ворида_ном, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *иттилоот, size_t 바이트수);
ssize_t навиштан_файл_иттилоот(int 파일서술자, const void *иттилоот, size_t 바이트수);
int пӯшидан_файл(int 파일서술자);
off_t ҷустан_файл(int 파일서술자, off_t Интиқолшавӣ_қимат, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int тоза_кардан_файл_ворида_ном(const char *файл_ворида_ном);
int маҷмуъ_файл_дарозӣ(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *вазъият_қимат);
int 파일서술자제어(int 파일서술자, int фармон, ...);
#ifdef __cplusplus
}
#endif
#define танҳо_барои_хондан_қимат O_RDONLY
#define 쓰기전용 O_WRONLY
#define хондан_навиштан O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define файл_вазъият stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t файл_Интиқолшавӣ_навъ;
#endif
