#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ክፈት_ፋይል(const char *ፋይል_ምእታው_ሽም, int ክፈት_ኣቀማምጣታት, ...);
int ፍጠር_ፋይል(const char *ፋይል_ምእታው_ሽም, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ሓበሬታ, size_t 바이트수);
ssize_t ጸሓፍ_ፋይል_ሓበሬታ(int 파일서술자, const void *ሓበሬታ, size_t 바이트수);
int ዕጸው_ፋይል(int 파일서술자);
off_t መድለዪ_ፋይል(int 파일서술자, off_t ሽፋን_ዋጋ, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ኣልግስ_ፋይል_ምእታው_ሽም(const char *ፋይል_ምእታው_ሽም);
int እኩብ_ፋይል_ንውሓት(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ደረጃ_ዋጋ);
int 파일서술자제어(int 파일서술자, int ትእዛዝ, ...);
#ifdef __cplusplus
}
#endif
#define ንምንባብ_ጥራይ_ዋጋ O_RDONLY
#define 쓰기전용 O_WRONLY
#define ኣንብብ_ጽሓፍ O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ፋይል_ደረጃ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ፋይል_ሽፋን_ዓይነት;
#endif
