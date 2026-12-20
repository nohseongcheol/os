#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ochmoq_fayl(const char *fayl_kiritish_nom, int ochmoq_Sozlamalar, ...);
int Yaratish_fayl(const char *fayl_kiritish_nom, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ma_lumotlar, size_t bayt_COUNT);
ssize_t yozmoq_fayl_ma_lumotlar(int 파일서술자, const void *ma_lumotlar, size_t bayt_COUNT);
int yopmoq_fayl(int 파일서술자);
off_t izlamoq_fayl(int 파일서술자, off_t OFFSET_VALUE, int Project_ildiz);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int olib_tashlamoq_fayl_kiritish_nom(const char *fayl_kiritish_nom);
int to_plam_fayl_uzunlik(int 파일서술자, off_t bayt_COUNT);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *holat_VALUE_e10195a1);
int 파일서술자제어(int 파일서술자, int Buyruq, ...);
#ifdef __cplusplus
}
#endif
#define faqat_o_qish_uchun_VALUE O_RDONLY
#define 쓰기전용 O_WRONLY
#define o_qish_yozish_mumkin O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define fayl_holat stat
typedef size_t bayt_COUNT_TYPE;
typedef ssize_t 입출력결과형;
typedef off_t fayl_OFFSET_TYPE;
#endif
