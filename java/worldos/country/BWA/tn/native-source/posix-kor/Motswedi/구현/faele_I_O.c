#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int botso) {
    if (botso < 0) { 오류번호 = -botso; return -1; }
    return botso;
}
int bula_faele(const char *faele_tsenyo_leina, int bula_Diseting, ...) {
    mode_t 허가 = 0;
    if (bula_Diseting & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, bula_Diseting);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)faele_tsenyo_leina, bula_Diseting, 허가, 0, 0));
}
int tlhama_faele(const char *faele_tsenyo_leina, mode_t 허가) { return bula_faele(faele_tsenyo_leina, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *tshedimosetso, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)tshedimosetso, 바이트수, 0, 0));
}
ssize_t kwala_faele_tshedimosetso(int 파일서술자, const void *tshedimosetso, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)tshedimosetso, 바이트수, 0, 0));
}
int tswala_faele(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t batla_faele(int 파일서술자, off_t Baya_ka_Tekatekanyo_Boleng, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Baya_ka_Tekatekanyo_Boleng, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *kemo_Boleng) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)kemo_Boleng, 0, 0, 0)); }
int tlosa_faele_tsenyo_leina(const char *faele_tsenyo_leina) { return 호출결과(jkoros_syscall(38, (int)faele_tsenyo_leina, 0, 0, 0, 0)); }
int sete_faele_boleele(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Taelo, ...) {
    int Boleng = 0;
    if (Taelo == F_DUPFD || Taelo == F_DUPFD_CLOEXEC || Taelo == F_SETFD || Taelo == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Taelo); Boleng = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Taelo, Boleng, 0, 0));
}

int open(const char *faele_tsenyo_leina, int bula_Diseting, ...) {
    mode_t 허가 = 0;
    if (bula_Diseting & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, bula_Diseting);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return bula_faele(faele_tsenyo_leina, bula_Diseting, 허가);
}
int creat(const char *faele_tsenyo_leina, mode_t 허가) {
    return tlhama_faele(faele_tsenyo_leina, 허가);
}
ssize_t read(int 파일서술자, void *tshedimosetso, size_t 바이트수) {
    return 파일자료읽기(파일서술자, tshedimosetso, 바이트수);
}
ssize_t write(int 파일서술자, const void *tshedimosetso, size_t 바이트수) {
    return kwala_faele_tshedimosetso(파일서술자, tshedimosetso, 바이트수);
}
int close(int 파일서술자) {
    return tswala_faele(파일서술자);
}
off_t lseek(int 파일서술자, off_t Baya_ka_Tekatekanyo_Boleng, int 기준) {
    return batla_faele(파일서술자, Baya_ka_Tekatekanyo_Boleng, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *faele_tsenyo_leina) {
    return tlosa_faele_tsenyo_leina(faele_tsenyo_leina);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return sete_faele_boleele(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *kemo_Boleng) {
    return 파일상태읽기(파일서술자, kemo_Boleng);
}
int fcntl(int 파일서술자, int Taelo, ...) {
    int Boleng = 0;
    if (Taelo == F_DUPFD || Taelo == F_DUPFD_CLOEXEC || Taelo == F_SETFD || Taelo == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Taelo); Boleng = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, Taelo, Boleng);
}
