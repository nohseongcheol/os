#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int తెరువు_ఫైలు(const char *ఫైలు_ప్రవేశం_పేరు, int తెరువు_సెట్టింగ్_లు, ...);
int క్రియేట్_ఫైలు(const char *ఫైలు_ప్రవేశం_పేరు, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *డేటా, size_t 바이트수);
ssize_t వ్రాయి_ఫైలు_డేటా(int 파일서술자, const void *డేటా, size_t 바이트수);
int మూసివేయి_ఫైలు(int 파일서술자);
off_t శోధించు_ఫైలు(int 파일서술자, off_t ఆఫ్_సెట్_మూల్యం, int ప్రొజెక్ట్_మూలం);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int తీసివెయ్యి_ఫైలు_ప్రవేశం_పేరు(const char *ఫైలు_ప్రవేశం_పేరు);
int సెట్_ఫైలు_పొడవు(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *స్థితి_మూల్యం);
int 파일서술자제어(int 파일서술자, int ఆదేశము, ...);
#ifdef __cplusplus
}
#endif
#define చదవడానికి_మాత్రమే_మూల్యం O_RDONLY
#define 쓰기전용 O_WRONLY
#define పఠన_లేఖన O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ఫైలు_లభ్యత stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ఫైలు_ఆఫ్_సెట్_టైప్_చేయండి;
#endif
