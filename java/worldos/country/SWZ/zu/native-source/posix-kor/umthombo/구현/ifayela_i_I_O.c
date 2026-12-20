#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int 결과) {
    if (결과 < 0) { 오류번호 = -결과; return -1; }
    return 결과;
}
int vula_ifayela(const char *ifayela_okufakwayo_igama, int vula_Amasethingi, ...) {
    mode_t 허가 = 0;
    if (vula_Amasethingi & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, vula_Amasethingi);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)ifayela_okufakwayo_igama, vula_Amasethingi, 허가, 0, 0));
}
int yakha_ifayela(const char *ifayela_okufakwayo_igama, mode_t 허가) { return vula_ifayela(ifayela_okufakwayo_igama, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *imininingwane, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)imininingwane, 바이트수, 0, 0));
}
ssize_t bhala_ifayela_imininingwane(int 파일서술자, const void *imininingwane, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)imininingwane, 바이트수, 0, 0));
}
int vala_ifayela(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t cinga_ifayela(int 파일서술자, off_t I_ofisethi_inani, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, I_ofisethi_inani, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *isimo_inani) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)isimo_inani, 0, 0, 0)); }
int khipha_ifayela_okufakwayo_igama(const char *ifayela_okufakwayo_igama) { return 호출결과(jkoros_syscall(38, (int)ifayela_okufakwayo_igama, 0, 0, 0, 0)); }
int isethi_ifayela_ubude(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Umlayelo, ...) {
    int inani = 0;
    if (Umlayelo == F_DUPFD || Umlayelo == F_DUPFD_CLOEXEC || Umlayelo == F_SETFD || Umlayelo == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Umlayelo); inani = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Umlayelo, inani, 0, 0));
}

int open(const char *ifayela_okufakwayo_igama, int vula_Amasethingi, ...) {
    mode_t 허가 = 0;
    if (vula_Amasethingi & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, vula_Amasethingi);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return vula_ifayela(ifayela_okufakwayo_igama, vula_Amasethingi, 허가);
}
int creat(const char *ifayela_okufakwayo_igama, mode_t 허가) {
    return yakha_ifayela(ifayela_okufakwayo_igama, 허가);
}
ssize_t read(int 파일서술자, void *imininingwane, size_t 바이트수) {
    return 파일자료읽기(파일서술자, imininingwane, 바이트수);
}
ssize_t write(int 파일서술자, const void *imininingwane, size_t 바이트수) {
    return bhala_ifayela_imininingwane(파일서술자, imininingwane, 바이트수);
}
int close(int 파일서술자) {
    return vala_ifayela(파일서술자);
}
off_t lseek(int 파일서술자, off_t I_ofisethi_inani, int 기준) {
    return cinga_ifayela(파일서술자, I_ofisethi_inani, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *ifayela_okufakwayo_igama) {
    return khipha_ifayela_okufakwayo_igama(ifayela_okufakwayo_igama);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return isethi_ifayela_ubude(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *isimo_inani) {
    return 파일상태읽기(파일서술자, isimo_inani);
}
int fcntl(int 파일서술자, int Umlayelo, ...) {
    int inani = 0;
    if (Umlayelo == F_DUPFD || Umlayelo == F_DUPFD_CLOEXEC || Umlayelo == F_SETFD || Umlayelo == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Umlayelo); inani = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, Umlayelo, inani);
}
