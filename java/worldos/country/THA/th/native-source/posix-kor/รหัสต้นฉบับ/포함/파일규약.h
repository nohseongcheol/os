#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int เปิด_แฟ้ม(const char *แฟ้ม_รายการ_ชื่อ, int เปิด_การตั้งค่า, ...);
int เปิด_แฟ้ม_e47823fb(const char *แฟ้ม_รายการ_ชื่อ, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ข้อมูล, size_t 바이트수);
ssize_t 파일자료쓰기(int 파일서술자, const void *ข้อมูล, size_t 바이트수);
int ปิด_แฟ้ม(int 파일서술자);
off_t กรอ_แฟ้ม(int 파일서술자, off_t ออฟเซต_ค่า, int แสดง_ราก);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int นําออก_แฟ้ม_รายการ_ชื่อ(const char *แฟ้ม_รายการ_ชื่อ);
int 파일길이정하기(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *สถานะ_ค่า);
int 파일서술자제어(int 파일서술자, int คําสั่ง, ...);
#ifdef __cplusplus
}
#endif
#define อ่านอย่างเดียว_ค่า O_RDONLY
#define แบบเขียนอย่างเดียว_ค่า O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define ปัจจุบัน_ราก SEEK_CUR
#define 끝기준 SEEK_END
#define แฟ้ม_สถานะ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t แฟ้ม_ออฟเซต_ชนิด;
#endif
