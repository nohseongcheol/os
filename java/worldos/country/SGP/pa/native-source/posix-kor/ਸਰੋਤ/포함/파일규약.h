#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ਖੋਲੋ_ਲਿਖਤ_ਪੱਤਰ(const char *ਲਿਖਤ_ਪੱਤਰ_ਦਾਖਲਾ_ਨਾਮ, int ਖੋਲੋ_ਸੈਟਿੰਗਾਂ, ...);
int ਬਣਾਓ_ਲਿਖਤ_ਪੱਤਰ(const char *ਲਿਖਤ_ਪੱਤਰ_ਦਾਖਲਾ_ਨਾਮ, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ਸਮੱਗਰੀ, size_t 바이트수);
ssize_t ਲਿੱਖੋ_ਲਿਖਤ_ਪੱਤਰ_ਸਮੱਗਰੀ(int 파일서술자, const void *ਸਮੱਗਰੀ, size_t 바이트수);
int ਬੰਦ_ਕਰੋ_ਲਿਖਤ_ਪੱਤਰ(int 파일서술자);
off_t ਸੀਕ_ਲਿਖਤ_ਪੱਤਰ(int 파일서술자, off_t ਔਫਸੈਟ_ਕੀਮਤ, int ਪ੍ਰੋਜੈਕਟ_ਰੂਟ);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ਹਟਾਉਣਾ_ਲਿਖਤ_ਪੱਤਰ_ਦਾਖਲਾ_ਨਾਮ(const char *ਲਿਖਤ_ਪੱਤਰ_ਦਾਖਲਾ_ਨਾਮ);
int ਸੈਟ_ਲਿਖਤ_ਪੱਤਰ_ਲੰਬਾਈ(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ਸਥਿਤੀ_ਕੀਮਤ);
int 파일서술자제어(int 파일서술자, int ਕਮਾਂਡ, ...);
#ifdef __cplusplus
}
#endif
#define ਸਿਰਫ਼_ਪੜ੍ਹੋ_ਕੀਮਤ O_RDONLY
#define 쓰기전용 O_WRONLY
#define ਪੜ੍ਹਨ_ਲਿਖਣ O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ਲਿਖਤ_ਪੱਤਰ_ਸਥਿਤੀ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ਲਿਖਤ_ਪੱਤਰ_ਔਫਸੈਟ_ਟਾਈਪ_ਕਰੋ;
#endif
