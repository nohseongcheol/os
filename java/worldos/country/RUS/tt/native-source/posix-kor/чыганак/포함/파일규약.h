#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ачу_файл(const char *файл_кертү_исем, int ачу_Параметрлар, ...);
int Төзү_файл(const char *файл_кертү_исем, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *мәгълүмат, size_t байт_COUNT);
ssize_t язу_файл_мәгълүмат(int 파일서술자, const void *мәгълүмат, size_t байт_COUNT);
int чик_файл(int 파일서술자);
off_t эзләү_файл(int 파일서술자, off_t OFFSET_VALUE, int экранга_җибәрү_тамыр);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int бетерү_файл_кертү_исем(const char *файл_кертү_исем);
int җыелма_файл_озынлык(int 파일서술자, off_t байт_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *халәт_VALUE);
int 파일서술자제어(int 파일서술자, int команда, ...);
#ifdef __cplusplus
}
#endif
#define укымалы_гына_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define укымалы_язмалы O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define файл_халәт stat
typedef size_t байт_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t файл_OFFSET_TYPE;
#endif
