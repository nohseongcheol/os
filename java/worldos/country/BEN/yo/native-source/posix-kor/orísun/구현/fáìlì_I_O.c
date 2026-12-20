#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int 결과) {
    if (결과 < 0) { 오류번호 = -결과; return -1; }
    return 결과;
}
int ṣí_fáìlì(const char *fáìlì_ìgbéwọlé_orúkọ, int ṣí_Àwọn_ààtò, ...) {
    mode_t 허가 = 0;
    if (ṣí_Àwọn_ààtò & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, ṣí_Àwọn_ààtò);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)fáìlì_ìgbéwọlé_orúkọ, ṣí_Àwọn_ààtò, 허가, 0, 0));
}
int Ṣẹ̀dá_fáìlì(const char *fáìlì_ìgbéwọlé_orúkọ, mode_t 허가) { return ṣí_fáìlì(fáìlì_ìgbéwọlé_orúkọ, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *détà, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)détà, 바이트수, 0, 0));
}
ssize_t kọ_fáìlì_détà(int 파일서술자, const void *détà, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)détà, 바이트수, 0, 0));
}
int pa_dé_fáìlì(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t ṣàwárí_fáìlì(int 파일서술자, off_t Ìtayọ_iye, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Ìtayọ_iye, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *ipò_iye) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)ipò_iye, 0, 0, 0)); }
int ṣèmúkúro_fáìlì_ìgbéwọlé_orúkọ(const char *fáìlì_ìgbéwọlé_orúkọ) { return 호출결과(jkoros_syscall(38, (int)fáìlì_ìgbéwọlé_orúkọ, 0, 0, 0, 0)); }
int ọ̀wọ̀_fáìlì_gígùn(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Àṣẹ, ...) {
    int iye = 0;
    if (Àṣẹ == F_DUPFD || Àṣẹ == F_DUPFD_CLOEXEC || Àṣẹ == F_SETFD || Àṣẹ == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Àṣẹ); iye = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Àṣẹ, iye, 0, 0));
}

int open(const char *fáìlì_ìgbéwọlé_orúkọ, int ṣí_Àwọn_ààtò, ...) {
    mode_t 허가 = 0;
    if (ṣí_Àwọn_ààtò & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, ṣí_Àwọn_ààtò);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return ṣí_fáìlì(fáìlì_ìgbéwọlé_orúkọ, ṣí_Àwọn_ààtò, 허가);
}
int creat(const char *fáìlì_ìgbéwọlé_orúkọ, mode_t 허가) {
    return Ṣẹ̀dá_fáìlì(fáìlì_ìgbéwọlé_orúkọ, 허가);
}
ssize_t read(int 파일서술자, void *détà, size_t 바이트수) {
    return 파일자료읽기(파일서술자, détà, 바이트수);
}
ssize_t write(int 파일서술자, const void *détà, size_t 바이트수) {
    return kọ_fáìlì_détà(파일서술자, détà, 바이트수);
}
int close(int 파일서술자) {
    return pa_dé_fáìlì(파일서술자);
}
off_t lseek(int 파일서술자, off_t Ìtayọ_iye, int 기준) {
    return ṣàwárí_fáìlì(파일서술자, Ìtayọ_iye, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *fáìlì_ìgbéwọlé_orúkọ) {
    return ṣèmúkúro_fáìlì_ìgbéwọlé_orúkọ(fáìlì_ìgbéwọlé_orúkọ);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return ọ̀wọ̀_fáìlì_gígùn(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *ipò_iye) {
    return 파일상태읽기(파일서술자, ipò_iye);
}
int fcntl(int 파일서술자, int Àṣẹ, ...) {
    int iye = 0;
    if (Àṣẹ == F_DUPFD || Àṣẹ == F_DUPFD_CLOEXEC || Àṣẹ == F_SETFD || Àṣẹ == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Àṣẹ); iye = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, Àṣẹ, iye);
}
