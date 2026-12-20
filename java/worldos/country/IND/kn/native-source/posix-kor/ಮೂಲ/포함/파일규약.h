#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ರಚಿಸು_ಫೈಲ್(const char *ಫೈಲ್_ನಮೂದು_ಹೆಸರು, int ರಚಿಸು_ಸೆಟ್ಟಿಂಗ್ಸ್, ...);
int ರಚಿಸು_ಫೈಲ್_e47823fb(const char *ಫೈಲ್_ನಮೂದು_ಹೆಸರು, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ಡೇಟಾ, size_t 바이트수);
ssize_t ಬರೆ_ಫೈಲ್_ಡೇಟಾ(int 파일서술자, const void *ಡೇಟಾ, size_t 바이트수);
int ಮುಚ್ಚು_ಫೈಲ್(int 파일서술자);
off_t ಸೀಕ್_ಫೈಲ್(int 파일서술자, off_t ಆಫ್_ಸೆಟ್_ಮೌಲ್ಯ, int ಬಿಂಬಿಸು_ಮೂಲ);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ತೆಗೆ_ಫೈಲ್_ನಮೂದು_ಹೆಸರು(const char *ಫೈಲ್_ನಮೂದು_ಹೆಸರು);
int ಸೆಟ್_ಫೈಲ್_ಉದ್ದ(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ಸ್ಥಿತಿ_ಮೌಲ್ಯ);
int 파일서술자제어(int 파일서술자, int ಆಜ್ಞೆ, ...);
#ifdef __cplusplus
}
#endif
#define ಓದಲು_ಮಾತ್ರ_ಮೌಲ್ಯ O_RDONLY
#define 쓰기전용 O_WRONLY
#define ಓದು_ಬರೆ O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ಫೈಲ್_ಲಭ್ಯತೆ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ಫೈಲ್_ಆಫ್_ಸೆಟ್_ಪ್ರಕಾರ;
#endif
