#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int 결과) {
    if (결과 < 0) { 오류번호 = -결과; return -1; }
    return 결과;
}
int buɗe_Fayil(const char *Fayil_Mashigar_bayanai_Suna, int buɗe_Saituna, ...) {
    mode_t 허가 = 0;
    if (buɗe_Saituna & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, buɗe_Saituna);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)Fayil_Mashigar_bayanai_Suna, buɗe_Saituna, 허가, 0, 0));
}
int ƙirƙíra_Fayil(const char *Fayil_Mashigar_bayanai_Suna, mode_t 허가) { return buɗe_Fayil(Fayil_Mashigar_bayanai_Suna, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *Tarin_bayani, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)Tarin_bayani, 바이트수, 0, 0));
}
ssize_t Rubuta_Fayil_Tarin_bayani(int 파일서술자, const void *Tarin_bayani, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)Tarin_bayani, 바이트수, 0, 0));
}
int Rufe_Fayil(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t binciko_Fayil(int 파일서술자, off_t Sassautawa_Daraja, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Sassautawa_Daraja, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *Matsayi_Daraja) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)Matsayi_Daraja, 0, 0, 0)); }
int Cire_Fayil_Mashigar_bayanai_Suna(const char *Fayil_Mashigar_bayanai_Suna) { return 호출결과(jkoros_syscall(38, (int)Fayil_Mashigar_bayanai_Suna, 0, 0, 0, 0)); }
int zubi_Fayil_Tsawo(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Umarni, ...) {
    int Daraja = 0;
    if (Umarni == F_DUPFD || Umarni == F_DUPFD_CLOEXEC || Umarni == F_SETFD || Umarni == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Umarni); Daraja = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Umarni, Daraja, 0, 0));
}

int open(const char *Fayil_Mashigar_bayanai_Suna, int buɗe_Saituna, ...) {
    mode_t 허가 = 0;
    if (buɗe_Saituna & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, buɗe_Saituna);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return buɗe_Fayil(Fayil_Mashigar_bayanai_Suna, buɗe_Saituna, 허가);
}
int creat(const char *Fayil_Mashigar_bayanai_Suna, mode_t 허가) {
    return ƙirƙíra_Fayil(Fayil_Mashigar_bayanai_Suna, 허가);
}
ssize_t read(int 파일서술자, void *Tarin_bayani, size_t 바이트수) {
    return 파일자료읽기(파일서술자, Tarin_bayani, 바이트수);
}
ssize_t write(int 파일서술자, const void *Tarin_bayani, size_t 바이트수) {
    return Rubuta_Fayil_Tarin_bayani(파일서술자, Tarin_bayani, 바이트수);
}
int close(int 파일서술자) {
    return Rufe_Fayil(파일서술자);
}
off_t lseek(int 파일서술자, off_t Sassautawa_Daraja, int 기준) {
    return binciko_Fayil(파일서술자, Sassautawa_Daraja, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *Fayil_Mashigar_bayanai_Suna) {
    return Cire_Fayil_Mashigar_bayanai_Suna(Fayil_Mashigar_bayanai_Suna);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return zubi_Fayil_Tsawo(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *Matsayi_Daraja) {
    return 파일상태읽기(파일서술자, Matsayi_Daraja);
}
int fcntl(int 파일서술자, int Umarni, ...) {
    int Daraja = 0;
    if (Umarni == F_DUPFD || Umarni == F_DUPFD_CLOEXEC || Umarni == F_SETFD || Umarni == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Umarni); Daraja = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, Umarni, Daraja);
}
