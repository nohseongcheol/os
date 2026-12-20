#ifndef JKOROS_ARM64_NATIVE_FILE_H
#define JKOROS_ARM64_NATIVE_FILE_H
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t 입출력결과형;
typedef size_t bayt_COUNT_TYPE;
typedef int64_t fayl_OFFSET_TYPE;
int *pk_errno_location(void);
int pk_open(const char *yo_l, int ochmoq_Sozlamalar, ...);
입출력결과형 pk_read(int fd, void *ma_lumotlar, size_t bayt_COUNT);
입출력결과형 pk_write(int fd, const void *ma_lumotlar, size_t bayt_COUNT);
int pk_close(int fd);
fayl_OFFSET_TYPE pk_lseek(int fd, fayl_OFFSET_TYPE OFFSET_VALUE, int origin);
int pk_unlink(const char *yo_l);
int pk_ftruncate(int fd, fayl_OFFSET_TYPE Hajmi);
int pk_fsync(int fd);
int pk_size(int fd);
int ochmoq_fayl(const char *yo_l, int uslub_MODE, ...);
입출력결과형 파일자료읽기(int Fayl, void *ma_lumotlar, size_t element_COUNT);
입출력결과형 yozmoq_fayl_ma_lumotlar(int Fayl, const void *ma_lumotlar, size_t element_COUNT);
int yopmoq_fayl(int Fayl);
fayl_OFFSET_TYPE izlamoq_fayl(int Fayl, fayl_OFFSET_TYPE masofa, int Project_ildiz);
int olib_tashlamoq_fayl_kiritish_nom(const char *yo_l);
int to_plam_fayl_uzunlik(int Fayl, fayl_OFFSET_TYPE Hajmi);
int 파일저장확정(int Fayl);
int fayl_o_lcham(int Fayl);
#ifdef __cplusplus
}
#endif
#define 오류번호 (*pk_errno_location())
#define faqat_o_qish_uchun_VALUE 0
#define 쓰기전용 1
#define o_qish_yozish_mumkin 2
#define 없으면만들기 0x40
#define 새파일만들기 0xc0
#define 내용비우기 0x200
#define 끝에이어쓰기 0x400
#define 처음기준 0
#define 현재기준 1
#define 끝기준 2
#endif
