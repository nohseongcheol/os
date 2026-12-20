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
typedef int64_t faele_Baya_ka_Tekatekanyo_tlanya;
int *pk_errno_location(void);
int pk_open(const char *tsela, int bula_Diseting, ...);
입출력결과형 pk_read(int fd, void *tshedimosetso, size_t count);
입출력결과형 pk_write(int fd, const void *tshedimosetso, size_t count);
int pk_close(int fd);
faele_Baya_ka_Tekatekanyo_tlanya pk_lseek(int fd, faele_Baya_ka_Tekatekanyo_tlanya Baya_ka_Tekatekanyo_Boleng, int origin);
int pk_unlink(const char *tsela);
int pk_ftruncate(int fd, faele_Baya_ka_Tekatekanyo_tlanya lekanya);
int pk_fsync(int fd);
int pk_size(int fd);
int bula_faele(const char *tsela, int mokgwa_mokgwa, ...);
입출력결과형 파일자료읽기(int faele, void *tshedimosetso, size_t 개수);
입출력결과형 kwala_faele_tshedimosetso(int faele, const void *tshedimosetso, size_t 개수);
int tswala_faele(int faele);
faele_Baya_ka_Tekatekanyo_tlanya batla_faele(int faele, faele_Baya_ka_Tekatekanyo_tlanya kgala, int 기준);
int tlosa_faele_tsenyo_leina(const char *tsela);
int sete_faele_boleele(int faele, faele_Baya_ka_Tekatekanyo_tlanya lekanya);
int 파일저장확정(int faele);
int faele_lekanya(int faele);
#ifdef __cplusplus
}
#endif
#define 오류번호 (*pk_errno_location())
#define puiso_fela_Boleng 0
#define 쓰기전용 1
#define buisa_kwala 2
#define 없으면만들기 0x40
#define 새파일만들기 0xc0
#define 내용비우기 0x200
#define 끝에이어쓰기 0x400
#define 처음기준 0
#define 현재기준 1
#define 끝기준 2
#endif
