#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ສ້າງ_ຟາຍ(const char *ຟາຍ_ເຂົ້າໃນ_ຊື່, int ສ້າງ_ການຕັ້ງຄ່າ, ...);
int ສ້າງ_ຟາຍ_e47823fb(const char *ຟາຍ_ເຂົ້າໃນ_ຊື່, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ຂໍ້ມູນ, size_t 바이트수);
ssize_t ຂຽນ_ຟາຍ_ຂໍ້ມູນ(int 파일서술자, const void *ຂໍ້ມູນ, size_t 바이트수);
int ປິດ_ຟາຍ(int 파일서술자);
off_t ຊອກຫາ_ຟາຍ(int 파일서술자, off_t ອອບເຊັດ_ຄ່າ, int ໂຄງ_ການ_ເລກຮາກ);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int 파일이름지우기(const char *ຟາຍ_ເຂົ້າໃນ_ຊື່);
int ຊຸດ_ຟາຍ_ຄວາມຍາວ(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ສະຖານະ_ຄ່າ);
int 파일서술자제어(int 파일서술자, int ຄໍາສັ່ງ_1f12b8e2, ...);
#ifdef __cplusplus
}
#endif
#define ອ່ານ_ເທົ່າ_ນັ້ນ_ຄ່າ O_RDONLY
#define 쓰기전용 O_WRONLY
#define ອ່ານ_ຂຽນ O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ຟາຍ_ສະຖານະ stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ຟາຍ_ອອບເຊັດ_ພິມ;
#endif
