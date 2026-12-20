#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ανοίγω_Αρχείο(const char *Αρχείο_καταχώρηση_όνομα, int ανοίγω_Ρυθμίσεις, ...);
int ανοίγω_Αρχείο_e47823fb(const char *Αρχείο_καταχώρηση_όνομα, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *δεδομένα, size_t 바이트수);
ssize_t εγγράφω_Αρχείο_δεδομένα(int 파일서술자, const void *δεδομένα, size_t 바이트수);
int κλείνω_Αρχείο(int 파일서술자);
off_t αναζητώ_Αρχείο(int 파일서술자, off_t Υπέρθεση_τιμή, int έργο_ρίζα);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int καταργώ_Αρχείο_καταχώρηση_όνομα(const char *Αρχείο_καταχώρηση_όνομα);
int σύνολο_Αρχείο_διάρκεια(int 파일서술자, off_t 바이트수);
int δέσμευση_Αρχεία(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *Κατάσταση_τιμή);
int 파일서술자제어(int 파일서술자, int Εντολή, ...);
#ifdef __cplusplus
}
#endif
#define μόνο_για_ανάγνωση_τιμή O_RDONLY
#define μόνο_για_εγγραφή_τιμή O_WRONLY
#define 읽고쓰기 O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define περικοπή_Περιεχόμενα O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define τρέχων_ρίζα SEEK_CUR
#define Τελική_οντότητα_προέλευση SEEK_END
#define Αρχείο_κατάσταση stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t Αρχείο_Υπέρθεση_Τύπος;
#endif
