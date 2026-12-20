#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int åben_fil(const char *fil_post_navn, int åben_Indstillinger, ...);
int åbne_fil(const char *fil_post_navn, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t byte_TÆL);
ssize_t skrive_fil_data(int 파일서술자, const void *data, size_t byte_TÆL);
int Luk_fil(int 파일서술자);
off_t søge_fil(int 파일서술자, off_t FORSKYDNING_VÆRDI, int To_do_rod);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int fjerne_fil_post_navn(const char *fil_post_navn);
int sæt_fil_varighed(int 파일서술자, off_t byte_TÆL);
int udføre_Files(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *status_VÆRDI);
int 파일서술자제어(int 파일서술자, int Kommando, ...);
#ifdef __cplusplus
}
#endif
#define skrivebeskyttet_VÆRDI O_RDONLY
#define 쓰기전용 O_WRONLY
#define læse_skrive O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define afkorte_Indhold O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define aktuel_rod SEEK_CUR
#define afslutte_et_opkald_begyndelsespunkt SEEK_END
#define fil_status stat
typedef size_t byte_TÆL_Type;
typedef ssize_t 입출력결과형;
typedef off_t fil_FORSKYDNING_Type;
#endif
