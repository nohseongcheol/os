#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int 결과) {
    if (결과 < 0) { 오류번호 = -결과; return -1; }
    return 결과;
}
int sos_bara_denc(const char *bara_denc_dugal_xabaar_tur, int sos_Jekkal_yi, ...) {
    mode_t 허가 = 0;
    if (sos_Jekkal_yi & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, sos_Jekkal_yi);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)bara_denc_dugal_xabaar_tur, sos_Jekkal_yi, 허가, 0, 0));
}
int sos_bara_denc_e47823fb(const char *bara_denc_dugal_xabaar_tur, mode_t 허가) { return sos_bara_denc(bara_denc_dugal_xabaar_tur, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *mbir, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)mbir, 바이트수, 0, 0));
}
ssize_t biir_bara_denc_mbir(int 파일서술자, const void *mbir, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)mbir, 바이트수, 0, 0));
}
int Tej_bara_denc(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t seet_bara_denc(int 파일서술자, off_t Randal_xëyma, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Randal_xëyma, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *nekkin_xëyma) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)nekkin_xëyma, 0, 0, 0)); }
int dandal_bara_denc_dugal_xabaar_tur(const char *bara_denc_dugal_xabaar_tur) { return 호출결과(jkoros_syscall(38, (int)bara_denc_dugal_xabaar_tur, 0, 0, 0, 0)); }
int Boole_gi_bara_denc_diir(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int ndigel, ...) {
    int xëyma = 0;
    if (ndigel == F_DUPFD || ndigel == F_DUPFD_CLOEXEC || ndigel == F_SETFD || ndigel == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, ndigel); xëyma = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, ndigel, xëyma, 0, 0));
}

int open(const char *bara_denc_dugal_xabaar_tur, int sos_Jekkal_yi, ...) {
    mode_t 허가 = 0;
    if (sos_Jekkal_yi & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, sos_Jekkal_yi);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return sos_bara_denc(bara_denc_dugal_xabaar_tur, sos_Jekkal_yi, 허가);
}
int creat(const char *bara_denc_dugal_xabaar_tur, mode_t 허가) {
    return sos_bara_denc_e47823fb(bara_denc_dugal_xabaar_tur, 허가);
}
ssize_t read(int 파일서술자, void *mbir, size_t 바이트수) {
    return 파일자료읽기(파일서술자, mbir, 바이트수);
}
ssize_t write(int 파일서술자, const void *mbir, size_t 바이트수) {
    return biir_bara_denc_mbir(파일서술자, mbir, 바이트수);
}
int close(int 파일서술자) {
    return Tej_bara_denc(파일서술자);
}
off_t lseek(int 파일서술자, off_t Randal_xëyma, int 기준) {
    return seet_bara_denc(파일서술자, Randal_xëyma, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *bara_denc_dugal_xabaar_tur) {
    return dandal_bara_denc_dugal_xabaar_tur(bara_denc_dugal_xabaar_tur);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return Boole_gi_bara_denc_diir(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *nekkin_xëyma) {
    return 파일상태읽기(파일서술자, nekkin_xëyma);
}
int fcntl(int 파일서술자, int ndigel, ...) {
    int xëyma = 0;
    if (ndigel == F_DUPFD || ndigel == F_DUPFD_CLOEXEC || ndigel == F_SETFD || ndigel == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, ndigel); xëyma = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, ndigel, xëyma);
}
