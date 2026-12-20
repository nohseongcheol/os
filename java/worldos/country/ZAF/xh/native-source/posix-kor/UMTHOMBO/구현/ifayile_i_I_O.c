#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int 결과) {
    if (결과 < 0) { 오류번호 = -결과; return -1; }
    return 결과;
}
int vula_ifayile(const char *ifayile_ufako_nkcukacha_igama, int vula_Iisetingi, ...) {
    mode_t 허가 = 0;
    if (vula_Iisetingi & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, vula_Iisetingi);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)ifayile_ufako_nkcukacha_igama, vula_Iisetingi, 허가, 0, 0));
}
int yila_ifayile(const char *ifayile_ufako_nkcukacha_igama, mode_t 허가) { return vula_ifayile(ifayile_ufako_nkcukacha_igama, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *iingcombolo, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)iingcombolo, 바이트수, 0, 0));
}
ssize_t bhala_ifayile_iingcombolo(int 파일서술자, const void *iingcombolo, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)iingcombolo, 바이트수, 0, 0));
}
int vala_ifayile(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t khangela_ifayile(int 파일서술자, off_t Ukulinganisa_ixabiso, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Ukulinganisa_ixabiso, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *imo_ixabiso) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)imo_ixabiso, 0, 0, 0)); }
int shenxisa_ifayile_ufako_nkcukacha_igama(const char *ifayile_ufako_nkcukacha_igama) { return 호출결과(jkoros_syscall(38, (int)ifayile_ufako_nkcukacha_igama, 0, 0, 0, 0)); }
int isethi_ifayile_ubude(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Umyalelo, ...) {
    int ixabiso = 0;
    if (Umyalelo == F_DUPFD || Umyalelo == F_DUPFD_CLOEXEC || Umyalelo == F_SETFD || Umyalelo == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Umyalelo); ixabiso = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Umyalelo, ixabiso, 0, 0));
}

int open(const char *ifayile_ufako_nkcukacha_igama, int vula_Iisetingi, ...) {
    mode_t 허가 = 0;
    if (vula_Iisetingi & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, vula_Iisetingi);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return vula_ifayile(ifayile_ufako_nkcukacha_igama, vula_Iisetingi, 허가);
}
int creat(const char *ifayile_ufako_nkcukacha_igama, mode_t 허가) {
    return yila_ifayile(ifayile_ufako_nkcukacha_igama, 허가);
}
ssize_t read(int 파일서술자, void *iingcombolo, size_t 바이트수) {
    return 파일자료읽기(파일서술자, iingcombolo, 바이트수);
}
ssize_t write(int 파일서술자, const void *iingcombolo, size_t 바이트수) {
    return bhala_ifayile_iingcombolo(파일서술자, iingcombolo, 바이트수);
}
int close(int 파일서술자) {
    return vala_ifayile(파일서술자);
}
off_t lseek(int 파일서술자, off_t Ukulinganisa_ixabiso, int 기준) {
    return khangela_ifayile(파일서술자, Ukulinganisa_ixabiso, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *ifayile_ufako_nkcukacha_igama) {
    return shenxisa_ifayile_ufako_nkcukacha_igama(ifayile_ufako_nkcukacha_igama);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return isethi_ifayile_ubude(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *imo_ixabiso) {
    return 파일상태읽기(파일서술자, imo_ixabiso);
}
int fcntl(int 파일서술자, int Umyalelo, ...) {
    int ixabiso = 0;
    if (Umyalelo == F_DUPFD || Umyalelo == F_DUPFD_CLOEXEC || Umyalelo == F_SETFD || Umyalelo == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Umyalelo); ixabiso = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, Umyalelo, ixabiso);
}
