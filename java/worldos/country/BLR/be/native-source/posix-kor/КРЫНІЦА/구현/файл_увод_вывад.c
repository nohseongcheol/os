#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int рэзультат) {
    if (рэзультат < 0) { 오류번호 = -рэзультат; return -1; }
    return рэзультат;
}
int адкрыць_файл(const char *файл_увядзенне_імя, int адкрыць_Налады, ...) {
    mode_t 허가 = 0;
    if (адкрыць_Налады & O_CREAT) {
        __builtin_va_list Аргументы;
        __builtin_va_start(Аргументы, адкрыць_Налады);
        허가 = __builtin_va_arg(Аргументы, mode_t);
        __builtin_va_end(Аргументы);
    }
    return 호출결과(jkoros_syscall(30, (int)файл_увядзенне_імя, адкрыць_Налады, 허가, 0, 0));
}
int стварыць_файл(const char *файл_увядзенне_імя, mode_t 허가) { return адкрыць_файл(файл_увядзенне_імя, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *дадзеныя, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)дадзеныя, 바이트수, 0, 0));
}
ssize_t напісаць_файл_дадзеныя(int 파일서술자, const void *дадзеныя, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)дадзеныя, 바이트수, 0, 0));
}
int закрыць_файл(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t шукаць_файл(int 파일서술자, off_t Зрух_значэнне, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Зрух_значэнне, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *стан_значэнне) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)стан_значэнне, 0, 0, 0)); }
int выдаліць_файл_увядзенне_імя(const char *файл_увядзенне_імя) { return 호출결과(jkoros_syscall(38, (int)файл_увядзенне_імя, 0, 0, 0, 0)); }
int набор_файл_даўжыня(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Загад, ...) {
    int значэнне = 0;
    if (Загад == F_DUPFD || Загад == F_DUPFD_CLOEXEC || Загад == F_SETFD || Загад == F_SETFL) {
        __builtin_va_list Аргументы;
        __builtin_va_start(Аргументы, Загад); значэнне = __builtin_va_arg(Аргументы, int); __builtin_va_end(Аргументы);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Загад, значэнне, 0, 0));
}

int open(const char *файл_увядзенне_імя, int адкрыць_Налады, ...) {
    mode_t 허가 = 0;
    if (адкрыць_Налады & O_CREAT) {
        __builtin_va_list Аргументы;
        __builtin_va_start(Аргументы, адкрыць_Налады);
        허가 = __builtin_va_arg(Аргументы, mode_t);
        __builtin_va_end(Аргументы);
    }
    return адкрыць_файл(файл_увядзенне_імя, адкрыць_Налады, 허가);
}
int creat(const char *файл_увядзенне_імя, mode_t 허가) {
    return стварыць_файл(файл_увядзенне_імя, 허가);
}
ssize_t read(int 파일서술자, void *дадзеныя, size_t 바이트수) {
    return 파일자료읽기(파일서술자, дадзеныя, 바이트수);
}
ssize_t write(int 파일서술자, const void *дадзеныя, size_t 바이트수) {
    return напісаць_файл_дадзеныя(파일서술자, дадзеныя, 바이트수);
}
int close(int 파일서술자) {
    return закрыць_файл(파일서술자);
}
off_t lseek(int 파일서술자, off_t Зрух_значэнне, int 기준) {
    return шукаць_файл(파일서술자, Зрух_значэнне, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *файл_увядзенне_імя) {
    return выдаліць_файл_увядзенне_імя(файл_увядзенне_імя);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return набор_файл_даўжыня(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *стан_значэнне) {
    return 파일상태읽기(파일서술자, стан_значэнне);
}
int fcntl(int 파일서술자, int Загад, ...) {
    int значэнне = 0;
    if (Загад == F_DUPFD || Загад == F_DUPFD_CLOEXEC || Загад == F_SETFD || Загад == F_SETFL) {
        __builtin_va_list Аргументы;
        __builtin_va_start(Аргументы, Загад); значэнне = __builtin_va_arg(Аргументы, int); __builtin_va_end(Аргументы);
    }
    return 파일서술자제어(파일서술자, Загад, значэнне);
}
