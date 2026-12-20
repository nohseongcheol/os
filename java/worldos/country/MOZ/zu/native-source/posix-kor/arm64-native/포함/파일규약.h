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
typedef int64_t ifayela_I_ofisethi_thayipha;
int *pk_errno_location(void);
int pk_open(const char *Indlela_2, int vula_Amasethingi, ...);
입출력결과형 pk_read(int fd, void *imininingwane, size_t count);
입출력결과형 pk_write(int fd, const void *imininingwane, size_t count);
int pk_close(int fd);
ifayela_I_ofisethi_thayipha pk_lseek(int fd, ifayela_I_ofisethi_thayipha I_ofisethi_inani, int origin);
int pk_unlink(const char *Indlela_2);
int pk_ftruncate(int fd, ifayela_I_ofisethi_thayipha Ubungako);
int pk_fsync(int fd);
int pk_size(int fd);
int vula_ifayela(const char *Indlela_2, int indlela_inqubo, ...);
입출력결과형 파일자료읽기(int Ihele, void *imininingwane, size_t 개수);
입출력결과형 bhala_ifayela_imininingwane(int Ihele, const void *imininingwane, size_t 개수);
int vala_ifayela(int Ihele);
ifayela_I_ofisethi_thayipha cinga_ifayela(int Ihele, ifayela_I_ofisethi_thayipha ibanga, int 기준);
int khipha_ifayela_okufakwayo_igama(const char *Indlela_2);
int isethi_ifayela_ubude(int Ihele, ifayela_I_ofisethi_thayipha Ubungako);
int 파일저장확정(int Ihele);
int ifayela_linganisa(int Ihele);
#ifdef __cplusplus
}
#endif
#define 오류번호 (*pk_errno_location())
#define fundwayo_kuphela_inani 0
#define 쓰기전용 1
#define fundeka_bhaleka 2
#define 없으면만들기 0x40
#define 새파일만들기 0xc0
#define 내용비우기 0x200
#define 끝에이어쓰기 0x400
#define 처음기준 0
#define 현재기준 1
#define 끝기준 2
#endif
