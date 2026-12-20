#include <파일규약.h>
#include "호출경계.h"

int broj_pogreške;
int 호출결과(int REZULTAT) {
    if (REZULTAT < 0) { broj_pogreške = -REZULTAT; return -1; }
    return REZULTAT;
}
int otvoreno_Datoteka(const char *Datoteka_unos_naziv, int otvoreno_Postavke, ...) {
    mode_t 허가 = 0;
    if (otvoreno_Postavke & O_CREAT) {
        __builtin_va_list Argumenti;
        __builtin_va_start(Argumenti, otvoreno_Postavke);
        허가 = __builtin_va_arg(Argumenti, mode_t);
        __builtin_va_end(Argumenti);
    }
    return 호출결과(jkoros_syscall(30, (int)Datoteka_unos_naziv, otvoreno_Postavke, 허가, 0, 0));
}
int Create_Datoteka(const char *Datoteka_unos_naziv, mode_t 허가) { return otvoreno_Datoteka(Datoteka_unos_naziv, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *podaci, size_t bajt_COUNT) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)podaci, bajt_COUNT, 0, 0));
}
ssize_t zapisivanje_Datoteka_podaci(int 파일서술자, const void *podaci, size_t bajt_COUNT) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)podaci, bajt_COUNT, 0, 0));
}
int Zatvori_Datoteka(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t tražiti_Datoteka(int 파일서술자, off_t pomak_VALUE, int akcija_korijen) {
    return 호출결과(jkoros_syscall(34, 파일서술자, pomak_VALUE, akcija_korijen, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *Stanje_VALUE) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)Stanje_VALUE, 0, 0, 0)); }
int ukloniti_Datoteka_unos_naziv(const char *Datoteka_unos_naziv) { return 호출결과(jkoros_syscall(38, (int)Datoteka_unos_naziv, 0, 0, 0, 0)); }
int 파일길이정하기(int 파일서술자, off_t bajt_COUNT) { return 호출결과(jkoros_syscall(39, 파일서술자, bajt_COUNT, 0, 0, 0)); }
int izvršavanje_pohrana_datoteka(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Naredba, ...) {
    int VALUE = 0;
    if (Naredba == F_DUPFD || Naredba == F_DUPFD_CLOEXEC || Naredba == F_SETFD || Naredba == F_SETFL) {
        __builtin_va_list Argumenti;
        __builtin_va_start(Argumenti, Naredba); VALUE = __builtin_va_arg(Argumenti, int); __builtin_va_end(Argumenti);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Naredba, VALUE, 0, 0));
}

int open(const char *Datoteka_unos_naziv, int otvoreno_Postavke, ...) {
    mode_t 허가 = 0;
    if (otvoreno_Postavke & O_CREAT) {
        __builtin_va_list Argumenti;
        __builtin_va_start(Argumenti, otvoreno_Postavke);
        허가 = __builtin_va_arg(Argumenti, mode_t);
        __builtin_va_end(Argumenti);
    }
    return otvoreno_Datoteka(Datoteka_unos_naziv, otvoreno_Postavke, 허가);
}
int creat(const char *Datoteka_unos_naziv, mode_t 허가) {
    return Create_Datoteka(Datoteka_unos_naziv, 허가);
}
ssize_t read(int 파일서술자, void *podaci, size_t bajt_COUNT) {
    return 파일자료읽기(파일서술자, podaci, bajt_COUNT);
}
ssize_t write(int 파일서술자, const void *podaci, size_t bajt_COUNT) {
    return zapisivanje_Datoteka_podaci(파일서술자, podaci, bajt_COUNT);
}
int close(int 파일서술자) {
    return Zatvori_Datoteka(파일서술자);
}
off_t lseek(int 파일서술자, off_t pomak_VALUE, int akcija_korijen) {
    return tražiti_Datoteka(파일서술자, pomak_VALUE, akcija_korijen);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *Datoteka_unos_naziv) {
    return ukloniti_Datoteka_unos_naziv(Datoteka_unos_naziv);
}
int ftruncate(int 파일서술자, off_t bajt_COUNT) {
    return 파일길이정하기(파일서술자, bajt_COUNT);
}
int fsync(int 파일서술자) {
    return izvršavanje_pohrana_datoteka(파일서술자);
}
int fstat(int 파일서술자, struct stat *Stanje_VALUE) {
    return 파일상태읽기(파일서술자, Stanje_VALUE);
}
int fcntl(int 파일서술자, int Naredba, ...) {
    int VALUE = 0;
    if (Naredba == F_DUPFD || Naredba == F_DUPFD_CLOEXEC || Naredba == F_SETFD || Naredba == F_SETFL) {
        __builtin_va_list Argumenti;
        __builtin_va_start(Argumenti, Naredba); VALUE = __builtin_va_arg(Argumenti, int); __builtin_va_end(Argumenti);
    }
    return 파일서술자제어(파일서술자, Naredba, VALUE);
}
