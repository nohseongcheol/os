#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ᎯᏍᏚᎢ_ᎠᏍᏆᏂᎪᏙᏗ(const char *ᎠᏍᏆᏂᎪᏙᏗ_Ꭵ_ᎧᏁᏉᎢᏍᏙᏗ_ᏚᏙᎥᎢ, int ᎯᏍᏚᎢ_ᏕᎦᎧᎲᎢ, ...);
int 파일만들기(const char *ᎠᏍᏆᏂᎪᏙᏗ_Ꭵ_ᎧᏁᏉᎢᏍᏙᏗ_ᏚᏙᎥᎢ, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ᎦᏟᏌᏅᎯ, size_t 바이트수);
ssize_t ᎪᏪᎶᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᎦᏟᏌᏅᎯ(int 파일서술자, const void *ᎦᏟᏌᏅᎯ, size_t 바이트수);
int ᎯᏍᏚᎲᎦ_ᎠᏍᏆᏂᎪᏙᏗ(int 파일서술자);
off_t 파일위치옮기기(int 파일서술자, off_t 변위, int 기준);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int ᎯᎲᎾ_ᎠᏍᏆᏂᎪᏙᏗ_Ꭵ_ᎧᏁᏉᎢᏍᏙᏗ_ᏚᏙᎥᎢ(const char *ᎠᏍᏆᏂᎪᏙᏗ_Ꭵ_ᎧᏁᏉᎢᏍᏙᏗ_ᏚᏙᎥᎢ);
int ᎦᎪᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᏱᎦᏅᎯᏓ(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ᏄᏍᏗᏓᏅ_ᏧᎬᏩᎶᏗᏯ);
int 파일서술자제어(int 파일서술자, int ᎤᏁᏤᎸᎩ, ...);
#ifdef __cplusplus
}
#endif
#define ᎠᎪᎵᏰᏗᏊ_ᎢᎦᎢ_ᏧᎬᏩᎶᏗᏯ O_RDONLY
#define 쓰기전용 O_WRONLY
#define ᎠᎪᎵᏰᏗᏊ_ᎪᏪᎶᏗ O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ᎠᏍᏆᏂᎪᏙᏗ_ᏄᏍᏗᏓᏅ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t 파일위치형;
#endif
