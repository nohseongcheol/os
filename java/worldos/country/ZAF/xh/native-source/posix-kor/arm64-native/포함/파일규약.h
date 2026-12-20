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
typedef int64_t ifayile_Ukulinganisa_uhlobo;
int *pk_errno_location(void);
int pk_open(const char *INDLELA, int vula_Iisetingi, ...);
입출력결과형 pk_read(int fd, void *iingcombolo, size_t count);
입출력결과형 pk_write(int fd, const void *iingcombolo, size_t count);
int pk_close(int fd);
ifayile_Ukulinganisa_uhlobo pk_lseek(int fd, ifayile_Ukulinganisa_uhlobo Ukulinganisa_ixabiso, int origin);
int pk_unlink(const char *INDLELA);
int pk_ftruncate(int fd, ifayile_Ukulinganisa_uhlobo Ubukhulu);
int pk_fsync(int fd);
int pk_size(int fd);
int vula_ifayile(const char *INDLELA, int imethodi_imo, ...);
입출력결과형 파일자료읽기(int iFayili, void *iingcombolo, size_t 개수);
입출력결과형 bhala_ifayile_iingcombolo(int iFayili, const void *iingcombolo, size_t 개수);
int vala_ifayile(int iFayili);
ifayile_Ukulinganisa_uhlobo khangela_ifayile(int iFayili, ifayile_Ukulinganisa_uhlobo umgama, int 기준);
int shenxisa_ifayile_ufako_nkcukacha_igama(const char *INDLELA);
int isethi_ifayile_ubude(int iFayili, ifayile_Ukulinganisa_uhlobo Ubukhulu);
int 파일저장확정(int iFayili);
int ifayile_isayizi(int iFayili);
#ifdef __cplusplus
}
#endif
#define 오류번호 (*pk_errno_location())
#define efundwayo_kuphela_ixabiso 0
#define 쓰기전용 1
#define funda_bhala 2
#define 없으면만들기 0x40
#define 새파일만들기 0xc0
#define 내용비우기 0x200
#define 끝에이어쓰기 0x400
#define 처음기준 0
#define 현재기준 1
#define 끝기준 2
#endif
