#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int 결과) {
    if (결과 < 0) { 오류번호 = -결과; return -1; }
    return 결과;
}
int bula_faele(const char *faele_go_tsenya_tshedimošo_leina, int bula_Dipeakanyo, ...) {
    mode_t 허가 = 0;
    if (bula_Dipeakanyo & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, bula_Dipeakanyo);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)faele_go_tsenya_tshedimošo_leina, bula_Dipeakanyo, 허가, 0, 0));
}
int 파일만들기(const char *faele_go_tsenya_tshedimošo_leina, mode_t 허가) { return bula_faele(faele_go_tsenya_tshedimošo_leina, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)data, 바이트수, 0, 0));
}
ssize_t ngwala_faele_data(int 파일서술자, const void *data, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)data, 바이트수, 0, 0));
}
int tswalela_faele(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t nyaka_faele(int 파일서술자, off_t E_Šetšego_boleng, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, E_Šetšego_boleng, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *boemo_boleng) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)boemo_boleng, 0, 0, 0)); }
int tloša_faele_go_tsenya_tshedimošo_leina(const char *faele_go_tsenya_tshedimošo_leina) { return 호출결과(jkoros_syscall(38, (int)faele_go_tsenya_tshedimošo_leina, 0, 0, 0, 0)); }
int sehlopha_faele_botelele(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Taelo, ...) {
    int boleng = 0;
    if (Taelo == F_DUPFD || Taelo == F_DUPFD_CLOEXEC || Taelo == F_SETFD || Taelo == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Taelo); boleng = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Taelo, boleng, 0, 0));
}

int open(const char *faele_go_tsenya_tshedimošo_leina, int bula_Dipeakanyo, ...) {
    mode_t 허가 = 0;
    if (bula_Dipeakanyo & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, bula_Dipeakanyo);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return bula_faele(faele_go_tsenya_tshedimošo_leina, bula_Dipeakanyo, 허가);
}
int creat(const char *faele_go_tsenya_tshedimošo_leina, mode_t 허가) {
    return 파일만들기(faele_go_tsenya_tshedimošo_leina, 허가);
}
ssize_t read(int 파일서술자, void *data, size_t 바이트수) {
    return 파일자료읽기(파일서술자, data, 바이트수);
}
ssize_t write(int 파일서술자, const void *data, size_t 바이트수) {
    return ngwala_faele_data(파일서술자, data, 바이트수);
}
int close(int 파일서술자) {
    return tswalela_faele(파일서술자);
}
off_t lseek(int 파일서술자, off_t E_Šetšego_boleng, int 기준) {
    return nyaka_faele(파일서술자, E_Šetšego_boleng, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *faele_go_tsenya_tshedimošo_leina) {
    return tloša_faele_go_tsenya_tshedimošo_leina(faele_go_tsenya_tshedimošo_leina);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return sehlopha_faele_botelele(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *boemo_boleng) {
    return 파일상태읽기(파일서술자, boemo_boleng);
}
int fcntl(int 파일서술자, int Taelo, ...) {
    int boleng = 0;
    if (Taelo == F_DUPFD || Taelo == F_DUPFD_CLOEXEC || Taelo == F_SETFD || Taelo == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Taelo); boleng = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, Taelo, boleng);
}
