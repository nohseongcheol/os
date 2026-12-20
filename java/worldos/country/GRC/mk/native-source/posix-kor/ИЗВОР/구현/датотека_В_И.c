#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int мерка) {
    if (мерка < 0) { 오류번호 = -мерка; return -1; }
    return мерка;
}
int отвори_датотека(const char *датотека_внес_име, int отвори_Параметри, ...) {
    mode_t 허가 = 0;
    if (отвори_Параметри & O_CREAT) {
        __builtin_va_list Аргументи;
        __builtin_va_start(Аргументи, отвори_Параметри);
        허가 = __builtin_va_arg(Аргументи, mode_t);
        __builtin_va_end(Аргументи);
    }
    return 호출결과(jkoros_syscall(30, (int)датотека_внес_име, отвори_Параметри, 허가, 0, 0));
}
int Create_датотека(const char *датотека_внес_име, mode_t 허가) { return отвори_датотека(датотека_внес_име, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *податоци, size_t бајт_COUNT) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)податоци, бајт_COUNT, 0, 0));
}
ssize_t запиши_датотека_податоци(int 파일서술자, const void *податоци, size_t бајт_COUNT) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)податоци, бајт_COUNT, 0, 0));
}
int затвори_датотека(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t пребарај_датотека(int 파일서술자, off_t OFFSET_VALUE, int Project_корен) {
    return 호출결과(jkoros_syscall(34, 파일서술자, OFFSET_VALUE, Project_корен, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *статус_VALUE) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)статус_VALUE, 0, 0, 0)); }
int отстрани_датотека_внес_име(const char *датотека_внес_име) { return 호출결과(jkoros_syscall(38, (int)датотека_внес_име, 0, 0, 0, 0)); }
int збир_датотека_должина(int 파일서술자, off_t бајт_COUNT) { return 호출결과(jkoros_syscall(39, 파일서술자, бајт_COUNT, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Команда, ...) {
    int VALUE = 0;
    if (Команда == F_DUPFD || Команда == F_DUPFD_CLOEXEC || Команда == F_SETFD || Команда == F_SETFL) {
        __builtin_va_list Аргументи;
        __builtin_va_start(Аргументи, Команда); VALUE = __builtin_va_arg(Аргументи, int); __builtin_va_end(Аргументи);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Команда, VALUE, 0, 0));
}

int open(const char *датотека_внес_име, int отвори_Параметри, ...) {
    mode_t 허가 = 0;
    if (отвори_Параметри & O_CREAT) {
        __builtin_va_list Аргументи;
        __builtin_va_start(Аргументи, отвори_Параметри);
        허가 = __builtin_va_arg(Аргументи, mode_t);
        __builtin_va_end(Аргументи);
    }
    return отвори_датотека(датотека_внес_име, отвори_Параметри, 허가);
}
int creat(const char *датотека_внес_име, mode_t 허가) {
    return Create_датотека(датотека_внес_име, 허가);
}
ssize_t read(int 파일서술자, void *податоци, size_t бајт_COUNT) {
    return 파일자료읽기(파일서술자, податоци, бајт_COUNT);
}
ssize_t write(int 파일서술자, const void *податоци, size_t бајт_COUNT) {
    return запиши_датотека_податоци(파일서술자, податоци, бајт_COUNT);
}
int close(int 파일서술자) {
    return затвори_датотека(파일서술자);
}
off_t lseek(int 파일서술자, off_t OFFSET_VALUE, int Project_корен) {
    return пребарај_датотека(파일서술자, OFFSET_VALUE, Project_корен);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *датотека_внес_име) {
    return отстрани_датотека_внес_име(датотека_внес_име);
}
int ftruncate(int 파일서술자, off_t бајт_COUNT) {
    return збир_датотека_должина(파일서술자, бајт_COUNT);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *статус_VALUE) {
    return 파일상태읽기(파일서술자, статус_VALUE);
}
int fcntl(int 파일서술자, int Команда, ...) {
    int VALUE = 0;
    if (Команда == F_DUPFD || Команда == F_DUPFD_CLOEXEC || Команда == F_SETFD || Команда == F_SETFL) {
        __builtin_va_list Аргументи;
        __builtin_va_start(Аргументи, Команда); VALUE = __builtin_va_arg(Аргументи, int); __builtin_va_end(Аргументи);
    }
    return 파일서술자제어(파일서술자, Команда, VALUE);
}
