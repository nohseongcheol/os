#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int tiwhikete_kōnae(const char *kōnae_tāurunga_ingoa, int tiwhikete_Ngā_Tautuhinga, ...);
int Waihanga_kōnae(const char *kōnae_tāurunga_ingoa, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *raraunga, size_t paita_COUNT);
ssize_t tuhi_kōnae_raraunga(int 파일서술자, const void *raraunga, size_t paita_COUNT);
int kati_kōnae(int 파일서술자);
off_t kimi_kōnae(int 파일서술자, off_t OFFSET_uara, int whakaatu_pūtake);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int tango_kōnae_tāurunga_ingoa(const char *kōnae_tāurunga_ingoa);
int huinga_kōnae_roa(int 파일서술자, off_t paita_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *tūnga_uara);
int 파일서술자제어(int 파일서술자, int tono, ...);
#ifdef __cplusplus
}
#endif
#define pānui_anake_uara O_RDONLY
#define 쓰기전용 O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define kōnae_tūnga stat
typedef size_t paita_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t kōnae_OFFSET_TYPE;
#endif
