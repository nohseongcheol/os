#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int відкрито_Файл(const char *Файл_запис_ім_я, int відкрито_Настройки, ...);
int Створення_Файл(const char *Файл_запис_ім_я, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *дані, size_t 바이트수);
ssize_t записування_Файл_дані(int 파일서술자, const void *дані, size_t 바이트수);
int Закрити_Файл(int 파일서술자);
off_t шукати_Файл(int 파일서술자, off_t Зміщена_копія_значення, int Дії_корінь);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int вилучати_Файл_запис_ім_я(const char *Файл_запис_ім_я);
int 파일길이정하기(int 파일서술자, off_t 바이트수);
int затвердження_файлове_сховище(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Стан_значення);
int 파일서술자제어(int 파일서술자, int команда, ...);
#ifdef __cplusplus
}
#endif
#define лише_для_читання_значення O_RDONLY
#define 쓰기전용 O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define скорочувати_Зміст O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define чинний_корінь SEEK_CUR
#define 끝기준 SEEK_END
#define стан_файла stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t Файл_Зміщена_копія_Тип;
#endif
