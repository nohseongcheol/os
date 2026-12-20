#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int بنڑاؤ_فائل(const char *فائل_داخلہ_ناں, int بنڑاؤ_سیٹنگاں, ...);
int بنڑاؤ_فائل_e47823fb(const char *فائل_داخلہ_ناں, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *کوائف, size_t 바이트수);
ssize_t لکھو_فائل_کوائف(int 파일서술자, const void *کوائف, size_t 바이트수);
int بند_کرو_فائل(int 파일서술자);
off_t تلاش_کرو_فائل(int 파일서술자, off_t آف_سیٹ_قدر, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ہٹاؤ_فائل_داخلہ_ناں(const char *فائل_داخلہ_ناں);
int سیٹ_فائل_لمبائی(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *حالت_قدر);
int 파일서술자제어(int 파일서술자, int حکم, ...);
#ifdef __cplusplus
}
#endif
#define صرف_مطالعہ_قدر O_RDONLY
#define 쓰기전용 O_WRONLY
#define پڑھو_لکھو O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define فائل_حالت stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t فائل_آف_سیٹ_ٹائپ_کرو;
#endif
