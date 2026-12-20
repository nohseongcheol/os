#ifndef JKOROS_ARM64_NATIVE_FILE_H
#define JKOROS_ARM64_NATIVE_FILE_H
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t 입출력결과형;
typedef size_t 바이트수형;
typedef int64_t 파일위치형;
int *pk_errno_location(void);
int pk_open(const char *Inzira, int kurema_Amagenamiterere, ...);
입출력결과형 pk_read(int fd, void *amakurushingiro, size_t count);
입출력결과형 pk_write(int fd, const void *amakurushingiro, size_t count);
int pk_close(int fd);
파일위치형 pk_lseek(int fd, 파일위치형 Ofuseti_agaciro, int origin);
int pk_unlink(const char *Inzira);
int pk_ftruncate(int fd, 파일위치형 Ingano);
int pk_fsync(int fd);
int pk_size(int fd);
int kurema_dosiye(const char *Inzira, int uburyo_uburyo, ...);
입출력결과형 파일자료읽기(int Idosiye, void *amakurushingiro, size_t 개수);
입출력결과형 kwandika_dosiye_amakurushingiro(int Idosiye, const void *amakurushingiro, size_t 개수);
int gufunga_dosiye(int Idosiye);
파일위치형 파일위치옮기기(int Idosiye, 파일위치형 거리, int 기준);
int gukuramo_dosiye_icyinjizwa_izina(const char *Inzira);
int itsinda_dosiye_uburebure(int Idosiye, 파일위치형 Ingano);
int 파일저장확정(int Idosiye);
int dosiye_ingano(int Idosiye);
#ifdef __cplusplus
}
#endif
#define 오류번호 (*pk_errno_location())
#define soma_gusa_agaciro 0
#define 쓰기전용 1
#define gusoma_kwandika 2
#define 없으면만들기 0x40
#define 새파일만들기 0xc0
#define 내용비우기 0x200
#define 끝에이어쓰기 0x400
#define 처음기준 0
#define 현재기준 1
#define 끝기준 2
#endif
