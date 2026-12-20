#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int 결과) {
    if (결과 < 0) { 오류번호 = -결과; return -1; }
    return 결과;
}
int mepee_ọbọakwụkwọ(const char *ọbọakwụkwọ_ndebà_akara_ahà, int mepee_Mwube, ...) {
    mode_t 허가 = 0;
    if (mepee_Mwube & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, mepee_Mwube);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)ọbọakwụkwọ_ndebà_akara_ahà, mepee_Mwube, 허가, 0, 0));
}
int mepụta_ọbọakwụkwọ(const char *ọbọakwụkwọ_ndebà_akara_ahà, mode_t 허가) { return mepee_ọbọakwụkwọ(ọbọakwụkwọ_ndebà_akara_ahà, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *datà, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)datà, 바이트수, 0, 0));
}
ssize_t dee_ọbọakwụkwọ_datà(int 파일서술자, const void *datà, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)datà, 바이트수, 0, 0));
}
int mmechi_ọbọakwụkwọ(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t ọchịchọ_ọbọakwụkwọ(int 파일서술자, off_t Nnokwata_valuu, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Nnokwata_valuu, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *ọnọdụ_valuu) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)ọnọdụ_valuu, 0, 0, 0)); }
int wepụ_ọbọakwụkwọ_ndebà_akara_ahà(const char *ọbọakwụkwọ_ndebà_akara_ahà) { return 호출결과(jkoros_syscall(38, (int)ọbọakwụkwọ_ndebà_akara_ahà, 0, 0, 0, 0)); }
int Seti_ọbọakwụkwọ_ogologo(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Ntiiwu, ...) {
    int valuu = 0;
    if (Ntiiwu == F_DUPFD || Ntiiwu == F_DUPFD_CLOEXEC || Ntiiwu == F_SETFD || Ntiiwu == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Ntiiwu); valuu = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Ntiiwu, valuu, 0, 0));
}

int open(const char *ọbọakwụkwọ_ndebà_akara_ahà, int mepee_Mwube, ...) {
    mode_t 허가 = 0;
    if (mepee_Mwube & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, mepee_Mwube);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return mepee_ọbọakwụkwọ(ọbọakwụkwọ_ndebà_akara_ahà, mepee_Mwube, 허가);
}
int creat(const char *ọbọakwụkwọ_ndebà_akara_ahà, mode_t 허가) {
    return mepụta_ọbọakwụkwọ(ọbọakwụkwọ_ndebà_akara_ahà, 허가);
}
ssize_t read(int 파일서술자, void *datà, size_t 바이트수) {
    return 파일자료읽기(파일서술자, datà, 바이트수);
}
ssize_t write(int 파일서술자, const void *datà, size_t 바이트수) {
    return dee_ọbọakwụkwọ_datà(파일서술자, datà, 바이트수);
}
int close(int 파일서술자) {
    return mmechi_ọbọakwụkwọ(파일서술자);
}
off_t lseek(int 파일서술자, off_t Nnokwata_valuu, int 기준) {
    return ọchịchọ_ọbọakwụkwọ(파일서술자, Nnokwata_valuu, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *ọbọakwụkwọ_ndebà_akara_ahà) {
    return wepụ_ọbọakwụkwọ_ndebà_akara_ahà(ọbọakwụkwọ_ndebà_akara_ahà);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return Seti_ọbọakwụkwọ_ogologo(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *ọnọdụ_valuu) {
    return 파일상태읽기(파일서술자, ọnọdụ_valuu);
}
int fcntl(int 파일서술자, int Ntiiwu, ...) {
    int valuu = 0;
    if (Ntiiwu == F_DUPFD || Ntiiwu == F_DUPFD_CLOEXEC || Ntiiwu == F_SETFD || Ntiiwu == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Ntiiwu); valuu = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, Ntiiwu, valuu);
}
