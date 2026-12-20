#include <파일규약.h>
#include "호출경계.h"

int número_d_error;
int 호출결과(int RESULTAT) {
    if (RESULTAT < 0) { número_d_error = -RESULTAT; return -1; }
    return RESULTAT;
}
int crear_arxiu(const char *arxiu_introducció_nom, int crear_Configuració, ...) {
    mode_t 허가 = 0;
    if (crear_Configuració & O_CREAT) {
        __builtin_va_list argument;
        __builtin_va_start(argument, crear_Configuració);
        허가 = __builtin_va_arg(argument, mode_t);
        __builtin_va_end(argument);
    }
    return 호출결과(jkoros_syscall(30, (int)arxiu_introducció_nom, crear_Configuració, 허가, 0, 0));
}
int Crear_arxiu(const char *arxiu_introducció_nom, mode_t 허가) { return crear_arxiu(arxiu_introducció_nom, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t tancar_arxiu_dades(int 파일서술자, void *dades, size_t byte_COMPT) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)dades, byte_COMPT, 0, 0));
}
ssize_t escriure_arxiu_dades(int 파일서술자, const void *dades, size_t byte_COMPT) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)dades, byte_COMPT, 0, 0));
}
int Tanca_arxiu(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t cercar_arxiu(int 파일서술자, off_t DESPLAÇAMENT_VALOR, int Project_rel) {
    return 호출결과(jkoros_syscall(34, 파일서술자, DESPLAÇAMENT_VALOR, Project_rel, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int tancar_arxiu_estat(int 파일서술자, struct stat *Estat_VALOR) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)Estat_VALOR, 0, 0, 0)); }
int suprimir_arxiu_introducció_nom(const char *arxiu_introducció_nom) { return 호출결과(jkoros_syscall(38, (int)arxiu_introducció_nom, 0, 0, 0, 0)); }
int conjunt_arxiu_durada(int 파일서술자, off_t byte_COMPT) { return 호출결과(jkoros_syscall(39, 파일서술자, byte_COMPT, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Ordre, ...) {
    int VALOR = 0;
    if (Ordre == F_DUPFD || Ordre == F_DUPFD_CLOEXEC || Ordre == F_SETFD || Ordre == F_SETFL) {
        __builtin_va_list argument;
        __builtin_va_start(argument, Ordre); VALOR = __builtin_va_arg(argument, int); __builtin_va_end(argument);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Ordre, VALOR, 0, 0));
}

int open(const char *arxiu_introducció_nom, int crear_Configuració, ...) {
    mode_t 허가 = 0;
    if (crear_Configuració & O_CREAT) {
        __builtin_va_list argument;
        __builtin_va_start(argument, crear_Configuració);
        허가 = __builtin_va_arg(argument, mode_t);
        __builtin_va_end(argument);
    }
    return crear_arxiu(arxiu_introducció_nom, crear_Configuració, 허가);
}
int creat(const char *arxiu_introducció_nom, mode_t 허가) {
    return Crear_arxiu(arxiu_introducció_nom, 허가);
}
ssize_t read(int 파일서술자, void *dades, size_t byte_COMPT) {
    return tancar_arxiu_dades(파일서술자, dades, byte_COMPT);
}
ssize_t write(int 파일서술자, const void *dades, size_t byte_COMPT) {
    return escriure_arxiu_dades(파일서술자, dades, byte_COMPT);
}
int close(int 파일서술자) {
    return Tanca_arxiu(파일서술자);
}
off_t lseek(int 파일서술자, off_t DESPLAÇAMENT_VALOR, int Project_rel) {
    return cercar_arxiu(파일서술자, DESPLAÇAMENT_VALOR, Project_rel);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *arxiu_introducció_nom) {
    return suprimir_arxiu_introducció_nom(arxiu_introducció_nom);
}
int ftruncate(int 파일서술자, off_t byte_COMPT) {
    return conjunt_arxiu_durada(파일서술자, byte_COMPT);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *Estat_VALOR) {
    return tancar_arxiu_estat(파일서술자, Estat_VALOR);
}
int fcntl(int 파일서술자, int Ordre, ...) {
    int VALOR = 0;
    if (Ordre == F_DUPFD || Ordre == F_DUPFD_CLOEXEC || Ordre == F_SETFD || Ordre == F_SETFL) {
        __builtin_va_list argument;
        __builtin_va_start(argument, Ordre); VALOR = __builtin_va_arg(argument, int); __builtin_va_end(argument);
    }
    return 파일서술자제어(파일서술자, Ordre, VALOR);
}
