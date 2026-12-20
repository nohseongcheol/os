#include <파일규약.h>
#include "호출경계.h"

int errorearen_zenbaki;
int 호출결과(int EMAITZA) {
    if (EMAITZA < 0) { errorearen_zenbaki = -EMAITZA; return -1; }
    return EMAITZA;
}
int ireki_fitxategi(const char *fitxategi_sarrera_izen, int ireki_Ezarpenak, ...) {
    mode_t 허가 = 0;
    if (ireki_Ezarpenak & O_CREAT) {
        __builtin_va_list Argumentuak;
        __builtin_va_start(Argumentuak, ireki_Ezarpenak);
        허가 = __builtin_va_arg(Argumentuak, mode_t);
        __builtin_va_end(Argumentuak);
    }
    return 호출결과(jkoros_syscall(30, (int)fitxategi_sarrera_izen, ireki_Ezarpenak, 허가, 0, 0));
}
int sortu_fitxategi(const char *fitxategi_sarrera_izen, mode_t 허가) { return ireki_fitxategi(fitxategi_sarrera_izen, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *datuak, size_t byte_ZENBATU) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)datuak, byte_ZENBATU, 0, 0));
}
ssize_t idatzi_fitxategi_datuak(int 파일서술자, const void *datuak, size_t byte_ZENBATU) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)datuak, byte_ZENBATU, 0, 0));
}
int itxi_fitxategi(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t bilatu_fitxategi(int 파일서술자, off_t Geruzak_balio, int Project_erro) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Geruzak_balio, Project_erro, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *Egoera_balio) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)Egoera_balio, 0, 0, 0)); }
int kendu_fitxategi_sarrera_izen(const char *fitxategi_sarrera_izen) { return 호출결과(jkoros_syscall(38, (int)fitxategi_sarrera_izen, 0, 0, 0, 0)); }
int sorta_fitxategi_luzera(int 파일서술자, off_t byte_ZENBATU) { return 호출결과(jkoros_syscall(39, 파일서술자, byte_ZENBATU, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Komandoa, ...) {
    int balio = 0;
    if (Komandoa == F_DUPFD || Komandoa == F_DUPFD_CLOEXEC || Komandoa == F_SETFD || Komandoa == F_SETFL) {
        __builtin_va_list Argumentuak;
        __builtin_va_start(Argumentuak, Komandoa); balio = __builtin_va_arg(Argumentuak, int); __builtin_va_end(Argumentuak);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Komandoa, balio, 0, 0));
}

int open(const char *fitxategi_sarrera_izen, int ireki_Ezarpenak, ...) {
    mode_t 허가 = 0;
    if (ireki_Ezarpenak & O_CREAT) {
        __builtin_va_list Argumentuak;
        __builtin_va_start(Argumentuak, ireki_Ezarpenak);
        허가 = __builtin_va_arg(Argumentuak, mode_t);
        __builtin_va_end(Argumentuak);
    }
    return ireki_fitxategi(fitxategi_sarrera_izen, ireki_Ezarpenak, 허가);
}
int creat(const char *fitxategi_sarrera_izen, mode_t 허가) {
    return sortu_fitxategi(fitxategi_sarrera_izen, 허가);
}
ssize_t read(int 파일서술자, void *datuak, size_t byte_ZENBATU) {
    return 파일자료읽기(파일서술자, datuak, byte_ZENBATU);
}
ssize_t write(int 파일서술자, const void *datuak, size_t byte_ZENBATU) {
    return idatzi_fitxategi_datuak(파일서술자, datuak, byte_ZENBATU);
}
int close(int 파일서술자) {
    return itxi_fitxategi(파일서술자);
}
off_t lseek(int 파일서술자, off_t Geruzak_balio, int Project_erro) {
    return bilatu_fitxategi(파일서술자, Geruzak_balio, Project_erro);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *fitxategi_sarrera_izen) {
    return kendu_fitxategi_sarrera_izen(fitxategi_sarrera_izen);
}
int ftruncate(int 파일서술자, off_t byte_ZENBATU) {
    return sorta_fitxategi_luzera(파일서술자, byte_ZENBATU);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *Egoera_balio) {
    return 파일상태읽기(파일서술자, Egoera_balio);
}
int fcntl(int 파일서술자, int Komandoa, ...) {
    int balio = 0;
    if (Komandoa == F_DUPFD || Komandoa == F_DUPFD_CLOEXEC || Komandoa == F_SETFD || Komandoa == F_SETFL) {
        __builtin_va_list Argumentuak;
        __builtin_va_start(Argumentuak, Komandoa); balio = __builtin_va_arg(Argumentuak, int); __builtin_va_end(Argumentuak);
    }
    return 파일서술자제어(파일서술자, Komandoa, balio);
}
