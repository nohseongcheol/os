#include <파일규약.h>
#include "호출경계.h"

int қате_нөмірі;
int 호출결과(int НӘТИЖЕ) {
    if (НӘТИЖЕ < 0) { қате_нөмірі = -НӘТИЖЕ; return -1; }
    return НӘТИЖЕ;
}
int ашу_файл(const char *файл_енгізу_аты, int ашу_Параметрлер, ...) {
    mode_t 허가 = 0;
    if (ашу_Параметрлер & O_CREAT) {
        __builtin_va_list Аргументтер;
        __builtin_va_start(Аргументтер, ашу_Параметрлер);
        허가 = __builtin_va_arg(Аргументтер, mode_t);
        __builtin_va_end(Аргументтер);
    }
    return 호출결과(jkoros_syscall(30, (int)файл_енгізу_аты, ашу_Параметрлер, 허가, 0, 0));
}
int жасау_файл(const char *файл_енгізу_аты, mode_t 허가) { return ашу_файл(файл_енгізу_аты, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *деректер, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)деректер, 바이트수, 0, 0));
}
ssize_t жазу_файл_деректер(int 파일서술자, const void *деректер, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)деректер, 바이트수, 0, 0));
}
int Жабу_файл(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t іздеу_файл(int 파일서술자, off_t жылжыту_мән_450fc799, int жоба_түбір) {
    return 호출결과(jkoros_syscall(34, 파일서술자, жылжыту_мән_450fc799, жоба_түбір, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *күй_мән) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)күй_мән, 0, 0, 0)); }
int жою_файл_енгізу_аты(const char *файл_енгізу_аты) { return 호출결과(jkoros_syscall(38, (int)файл_енгізу_аты, 0, 0, 0, 0)); }
int жинақ_файл_ұзындық(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int бекіту_файл_сақтау_орны(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Команда, ...) {
    int мән = 0;
    if (Команда == F_DUPFD || Команда == F_DUPFD_CLOEXEC || Команда == F_SETFD || Команда == F_SETFL) {
        __builtin_va_list Аргументтер;
        __builtin_va_start(Аргументтер, Команда); мән = __builtin_va_arg(Аргументтер, int); __builtin_va_end(Аргументтер);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Команда, мән, 0, 0));
}

int open(const char *файл_енгізу_аты, int ашу_Параметрлер, ...) {
    mode_t 허가 = 0;
    if (ашу_Параметрлер & O_CREAT) {
        __builtin_va_list Аргументтер;
        __builtin_va_start(Аргументтер, ашу_Параметрлер);
        허가 = __builtin_va_arg(Аргументтер, mode_t);
        __builtin_va_end(Аргументтер);
    }
    return ашу_файл(файл_енгізу_аты, ашу_Параметрлер, 허가);
}
int creat(const char *файл_енгізу_аты, mode_t 허가) {
    return жасау_файл(файл_енгізу_аты, 허가);
}
ssize_t read(int 파일서술자, void *деректер, size_t 바이트수) {
    return 파일자료읽기(파일서술자, деректер, 바이트수);
}
ssize_t write(int 파일서술자, const void *деректер, size_t 바이트수) {
    return жазу_файл_деректер(파일서술자, деректер, 바이트수);
}
int close(int 파일서술자) {
    return Жабу_файл(파일서술자);
}
off_t lseek(int 파일서술자, off_t жылжыту_мән_450fc799, int жоба_түбір) {
    return іздеу_файл(파일서술자, жылжыту_мән_450fc799, жоба_түбір);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *файл_енгізу_аты) {
    return жою_файл_енгізу_аты(файл_енгізу_аты);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return жинақ_файл_ұзындық(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return бекіту_файл_сақтау_орны(파일서술자);
}
int fstat(int 파일서술자, struct stat *күй_мән) {
    return 파일상태읽기(파일서술자, күй_мән);
}
int fcntl(int 파일서술자, int Команда, ...) {
    int мән = 0;
    if (Команда == F_DUPFD || Команда == F_DUPFD_CLOEXEC || Команда == F_SETFD || Команда == F_SETFL) {
        __builtin_va_list Аргументтер;
        __builtin_va_start(Аргументтер, Команда); мән = __builtin_va_arg(Аргументтер, int); __builtin_va_end(Аргументтер);
    }
    return 파일서술자제어(파일서술자, Команда, мән);
}
