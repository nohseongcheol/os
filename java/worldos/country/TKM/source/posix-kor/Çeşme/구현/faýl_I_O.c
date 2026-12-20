#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int netije) {
    if (netije < 0) { 오류번호 = -netije; return -1; }
    return netije;
}
int aç_faýl(const char *faýl_girizmeklik_at, int aç_Sazlamalar, ...) {
    mode_t 허가 = 0;
    if (aç_Sazlamalar & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, aç_Sazlamalar);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)faýl_girizmeklik_at, aç_Sazlamalar, 허가, 0, 0));
}
int döretmek_faýl(const char *faýl_girizmeklik_at, mode_t 허가) { return aç_faýl(faýl_girizmeklik_at, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *maglumat, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)maglumat, 바이트수, 0, 0));
}
ssize_t ýaz_faýl_maglumat(int 파일서술자, const void *maglumat, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)maglumat, 바이트수, 0, 0));
}
int ýap_faýl(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t gözle_faýl(int 파일서술자, off_t Süýşüriş_baha, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Süýşüriş_baha, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *ýagdaý_baha) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)ýagdaý_baha, 0, 0, 0)); }
int aýyr_faýl_girizmeklik_at(const char *faýl_girizmeklik_at) { return 호출결과(jkoros_syscall(38, (int)faýl_girizmeklik_at, 0, 0, 0, 0)); }
int köplük_faýl_dowamlylyk(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int buýruk, ...) {
    int baha = 0;
    if (buýruk == F_DUPFD || buýruk == F_DUPFD_CLOEXEC || buýruk == F_SETFD || buýruk == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, buýruk); baha = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, buýruk, baha, 0, 0));
}

int open(const char *faýl_girizmeklik_at, int aç_Sazlamalar, ...) {
    mode_t 허가 = 0;
    if (aç_Sazlamalar & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, aç_Sazlamalar);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return aç_faýl(faýl_girizmeklik_at, aç_Sazlamalar, 허가);
}
int creat(const char *faýl_girizmeklik_at, mode_t 허가) {
    return döretmek_faýl(faýl_girizmeklik_at, 허가);
}
ssize_t read(int 파일서술자, void *maglumat, size_t 바이트수) {
    return 파일자료읽기(파일서술자, maglumat, 바이트수);
}
ssize_t write(int 파일서술자, const void *maglumat, size_t 바이트수) {
    return ýaz_faýl_maglumat(파일서술자, maglumat, 바이트수);
}
int close(int 파일서술자) {
    return ýap_faýl(파일서술자);
}
off_t lseek(int 파일서술자, off_t Süýşüriş_baha, int 기준) {
    return gözle_faýl(파일서술자, Süýşüriş_baha, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *faýl_girizmeklik_at) {
    return aýyr_faýl_girizmeklik_at(faýl_girizmeklik_at);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return köplük_faýl_dowamlylyk(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *ýagdaý_baha) {
    return 파일상태읽기(파일서술자, ýagdaý_baha);
}
int fcntl(int 파일서술자, int buýruk, ...) {
    int baha = 0;
    if (buýruk == F_DUPFD || buýruk == F_DUPFD_CLOEXEC || buýruk == F_SETFD || buýruk == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, buýruk); baha = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, buýruk, baha);
}
