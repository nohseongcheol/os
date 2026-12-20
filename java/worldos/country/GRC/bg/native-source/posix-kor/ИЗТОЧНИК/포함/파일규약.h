#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int отварям_Файл(const char *Файл_запис_препратка_към_клетка, int отварям_Настройки, ...);
int Създаване_Файл(const char *Файл_запис_препратка_към_клетка, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *данни, size_t 바이트수);
ssize_t записване_Файл_данни(int 파일서술자, const void *данни, size_t 바이트수);
int затварям_Файл(int 파일서술자);
off_t търся_Файл(int 파일서술자, off_t Изместване_стойност, int проект_корен);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int премахвам_Файл_запис_препратка_към_клетка(const char *Файл_запис_препратка_към_клетка);
int 파일길이정하기(int 파일서술자, off_t 바이트수);
int фиксиране_място_за_съхранение_на_файлове(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Състояние_стойност);
int 파일서술자제어(int 파일서술자, int Команда, ...);
#ifdef __cplusplus
}
#endif
#define само_за_четене_стойност O_RDONLY
#define 쓰기전용 O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define съкращавам_Съдържание O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define в_срок_корен SEEK_CUR
#define 끝기준 SEEK_END
#define Файл_статус stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t Файл_Изместване_Тип;
#endif
