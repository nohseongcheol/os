#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ክፈት_ፋይል(const char *ፋይል_ምዝግብ_ስም, int ክፈት_ቅንብሮች, ...);
int ፍጠር_ፋይል(const char *ፋይል_ምዝግብ_ስም, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ውሂብ, size_t 바이트수);
ssize_t ጻፍ_ፋይል_ውሂብ(int 파일서술자, const void *ውሂብ, size_t 바이트수);
int ዝጋ_ፋይል(int 파일서술자);
off_t ፈልግ_ፋይል(int 파일서술자, off_t ዝንፍ_እሴት, int አሳይ_ስር);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int አስወግድ_ፋይል_ምዝግብ_ስም(const char *ፋይል_ምዝግብ_ስም);
int ስብስብ_ፋይል_ርዝመት(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ዞን_እሴት);
int 파일서술자제어(int 파일서술자, int ትእዛዝ, ...);
#ifdef __cplusplus
}
#endif
#define ተነባቢ_ብቻ_እሴት O_RDONLY
#define 쓰기전용 O_WRONLY
#define ተነባቢ_የሚጻፍበት O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ፋይል_ዞን stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ፋይል_ዝንፍ_ተይብ;
#endif
