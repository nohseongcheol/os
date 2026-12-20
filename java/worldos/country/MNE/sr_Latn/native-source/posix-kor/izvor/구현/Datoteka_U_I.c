#include <파일규약.h>
#include "호출경계.h"

int broj_greške;
int 호출결과(int KR) {
    if (KR < 0) { broj_greške = -KR; return -1; }
    return KR;
}
int otvoren_Datoteka(const char *Datoteka_stavka_ime, int otvoren_Postavke, ...) {
    mode_t 허가 = 0;
    if (otvoren_Postavke & O_CREAT) {
        __builtin_va_list Argumenti;
        __builtin_va_start(Argumenti, otvoren_Postavke);
        허가 = __builtin_va_arg(Argumenti, mode_t);
        __builtin_va_end(Argumenti);
    }
    return 호출결과(jkoros_syscall(30, (int)Datoteka_stavka_ime, otvoren_Postavke, 허가, 0, 0));
}
int Create_Datoteka(const char *Datoteka_stavka_ime, mode_t 허가) { return otvoren_Datoteka(Datoteka_stavka_ime, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *podaci, size_t bajt_COUNT) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)podaci, bajt_COUNT, 0, 0));
}
ssize_t 파일자료쓰기(int 파일서술자, const void *podaci, size_t bajt_COUNT) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)podaci, bajt_COUNT, 0, 0));
}
int Zatvori_Datoteka(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t tražiti_Datoteka(int 파일서술자, off_t Pomak_VALUE, int radnja_koren) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Pomak_VALUE, radnja_koren, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *Status_VALUE) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)Status_VALUE, 0, 0, 0)); }
int ukloniti_Datoteka_stavka_ime(const char *Datoteka_stavka_ime) { return 호출결과(jkoros_syscall(38, (int)Datoteka_stavka_ime, 0, 0, 0, 0)); }
int 파일길이정하기(int 파일서술자, off_t bajt_COUNT) { return 호출결과(jkoros_syscall(39, 파일서술자, bajt_COUNT, 0, 0, 0)); }
int izvršavanje_skladište_datoteka(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int komanda, ...) {
    int VALUE = 0;
    if (komanda == F_DUPFD || komanda == F_DUPFD_CLOEXEC || komanda == F_SETFD || komanda == F_SETFL) {
        __builtin_va_list Argumenti;
        __builtin_va_start(Argumenti, komanda); VALUE = __builtin_va_arg(Argumenti, int); __builtin_va_end(Argumenti);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, komanda, VALUE, 0, 0));
}

int open(const char *Datoteka_stavka_ime, int otvoren_Postavke, ...) {
    mode_t 허가 = 0;
    if (otvoren_Postavke & O_CREAT) {
        __builtin_va_list Argumenti;
        __builtin_va_start(Argumenti, otvoren_Postavke);
        허가 = __builtin_va_arg(Argumenti, mode_t);
        __builtin_va_end(Argumenti);
    }
    return otvoren_Datoteka(Datoteka_stavka_ime, otvoren_Postavke, 허가);
}
int creat(const char *Datoteka_stavka_ime, mode_t 허가) {
    return Create_Datoteka(Datoteka_stavka_ime, 허가);
}
ssize_t read(int 파일서술자, void *podaci, size_t bajt_COUNT) {
    return 파일자료읽기(파일서술자, podaci, bajt_COUNT);
}
ssize_t write(int 파일서술자, const void *podaci, size_t bajt_COUNT) {
    return 파일자료쓰기(파일서술자, podaci, bajt_COUNT);
}
int close(int 파일서술자) {
    return Zatvori_Datoteka(파일서술자);
}
off_t lseek(int 파일서술자, off_t Pomak_VALUE, int radnja_koren) {
    return tražiti_Datoteka(파일서술자, Pomak_VALUE, radnja_koren);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *Datoteka_stavka_ime) {
    return ukloniti_Datoteka_stavka_ime(Datoteka_stavka_ime);
}
int ftruncate(int 파일서술자, off_t bajt_COUNT) {
    return 파일길이정하기(파일서술자, bajt_COUNT);
}
int fsync(int 파일서술자) {
    return izvršavanje_skladište_datoteka(파일서술자);
}
int fstat(int 파일서술자, struct stat *Status_VALUE) {
    return 파일상태읽기(파일서술자, Status_VALUE);
}
int fcntl(int 파일서술자, int komanda, ...) {
    int VALUE = 0;
    if (komanda == F_DUPFD || komanda == F_DUPFD_CLOEXEC || komanda == F_SETFD || komanda == F_SETFL) {
        __builtin_va_list Argumenti;
        __builtin_va_start(Argumenti, komanda); VALUE = __builtin_va_arg(Argumenti, int); __builtin_va_end(Argumenti);
    }
    return 파일서술자제어(파일서술자, komanda, VALUE);
}
