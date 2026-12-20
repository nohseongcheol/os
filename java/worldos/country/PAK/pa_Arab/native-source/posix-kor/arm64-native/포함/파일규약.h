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
typedef int64_t فائل_آف_سیٹ_ٹائپ_کرو;
int *pk_errno_location(void);
int pk_open(const char *راہ, int بنڑاؤ_سیٹنگاں, ...);
입출력결과형 pk_read(int fd, void *کوائف, size_t count);
입출력결과형 pk_write(int fd, const void *کوائف, size_t count);
int pk_close(int fd);
فائل_آف_سیٹ_ٹائپ_کرو pk_lseek(int fd, فائل_آف_سیٹ_ٹائپ_کرو آف_سیٹ_قدر, int origin);
int pk_unlink(const char *راہ);
int pk_ftruncate(int fd, فائل_آف_سیٹ_ٹائپ_کرو سائز);
int pk_fsync(int fd);
int pk_size(int fd);
int بنڑاؤ_فائل(const char *راہ, int طریقہ_موڈ, ...);
입출력결과형 파일자료읽기(int فائل, void *کوائف, size_t 개수);
입출력결과형 لکھو_فائل_کوائف(int فائل, const void *کوائف, size_t 개수);
int بند_کرو_فائل(int فائل);
فائل_آف_سیٹ_ٹائپ_کرو تلاش_کرو_فائل(int فائل, فائل_آف_سیٹ_ٹائپ_کرو 거리, int 기준);
int ہٹاؤ_فائل_داخلہ_ناں(const char *راہ);
int سیٹ_فائل_لمبائی(int فائل, فائل_آف_سیٹ_ٹائپ_کرو سائز);
int 파일저장확정(int فائل);
int فائل_سائز(int فائل);
#ifdef __cplusplus
}
#endif
#define 오류번호 (*pk_errno_location())
#define صرف_مطالعہ_قدر 0
#define 쓰기전용 1
#define پڑھو_لکھو 2
#define 없으면만들기 0x40
#define 새파일만들기 0xc0
#define 내용비우기 0x200
#define 끝에이어쓰기 0x400
#define 처음기준 0
#define 현재기준 1
#define 끝기준 2
#endif
