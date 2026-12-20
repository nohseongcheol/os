#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int tokeo) {
    if (tokeo < 0) { 오류번호 = -tokeo; return -1; }
    return tokeo;
}
int unda_faili(const char *faili_ingizo_jina, int unda_Mipangilio, ...) {
    mode_t 허가 = 0;
    if (unda_Mipangilio & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, unda_Mipangilio);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)faili_ingizo_jina, unda_Mipangilio, 허가, 0, 0));
}
int unda_faili_e47823fb(const char *faili_ingizo_jina, mode_t 허가) { return unda_faili(faili_ingizo_jina, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)data, 바이트수, 0, 0));
}
ssize_t andika_faili_data(int 파일서술자, const void *data, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)data, 바이트수, 0, 0));
}
int funga_faili(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t tafuta_faili(int 파일서술자, off_t Chipua_thamani, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Chipua_thamani, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *hali_thamani) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)hali_thamani, 0, 0, 0)); }
int ondoa_faili_ingizo_jina(const char *faili_ingizo_jina) { return 호출결과(jkoros_syscall(38, (int)faili_ingizo_jina, 0, 0, 0, 0)); }
int seti_faili_urefu(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int amri, ...) {
    int thamani = 0;
    if (amri == F_DUPFD || amri == F_DUPFD_CLOEXEC || amri == F_SETFD || amri == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, amri); thamani = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, amri, thamani, 0, 0));
}

int open(const char *faili_ingizo_jina, int unda_Mipangilio, ...) {
    mode_t 허가 = 0;
    if (unda_Mipangilio & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, unda_Mipangilio);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return unda_faili(faili_ingizo_jina, unda_Mipangilio, 허가);
}
int creat(const char *faili_ingizo_jina, mode_t 허가) {
    return unda_faili_e47823fb(faili_ingizo_jina, 허가);
}
ssize_t read(int 파일서술자, void *data, size_t 바이트수) {
    return 파일자료읽기(파일서술자, data, 바이트수);
}
ssize_t write(int 파일서술자, const void *data, size_t 바이트수) {
    return andika_faili_data(파일서술자, data, 바이트수);
}
int close(int 파일서술자) {
    return funga_faili(파일서술자);
}
off_t lseek(int 파일서술자, off_t Chipua_thamani, int 기준) {
    return tafuta_faili(파일서술자, Chipua_thamani, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *faili_ingizo_jina) {
    return ondoa_faili_ingizo_jina(faili_ingizo_jina);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return seti_faili_urefu(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *hali_thamani) {
    return 파일상태읽기(파일서술자, hali_thamani);
}
int fcntl(int 파일서술자, int amri, ...) {
    int thamani = 0;
    if (amri == F_DUPFD || amri == F_DUPFD_CLOEXEC || amri == F_SETFD || amri == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, amri); thamani = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, amri, thamani);
}
