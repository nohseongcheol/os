#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int үлчәм) {
    if (үлчәм < 0) { 오류번호 = -үлчәм; return -1; }
    return үлчәм;
}
int ачу_файл(const char *файл_кертү_исем, int ачу_Параметрлар, ...) {
    mode_t 허가 = 0;
    if (ачу_Параметрлар & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, ачу_Параметрлар);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)файл_кертү_исем, ачу_Параметрлар, 허가, 0, 0));
}
int Төзү_файл(const char *файл_кертү_исем, mode_t 허가) { return ачу_файл(файл_кертү_исем, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *мәгълүмат, size_t байт_COUNT) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)мәгълүмат, байт_COUNT, 0, 0));
}
ssize_t язу_файл_мәгълүмат(int 파일서술자, const void *мәгълүмат, size_t байт_COUNT) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)мәгълүмат, байт_COUNT, 0, 0));
}
int чик_файл(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t эзләү_файл(int 파일서술자, off_t OFFSET_VALUE, int экранга_җибәрү_тамыр) {
    return 호출결과(jkoros_syscall(34, 파일서술자, OFFSET_VALUE, экранга_җибәрү_тамыр, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *халәт_VALUE) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)халәт_VALUE, 0, 0, 0)); }
int бетерү_файл_кертү_исем(const char *файл_кертү_исем) { return 호출결과(jkoros_syscall(38, (int)файл_кертү_исем, 0, 0, 0, 0)); }
int җыелма_файл_озынлык(int 파일서술자, off_t байт_COUNT) { return 호출결과(jkoros_syscall(39, 파일서술자, байт_COUNT, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int команда, ...) {
    int VALUE = 0;
    if (команда == F_DUPFD || команда == F_DUPFD_CLOEXEC || команда == F_SETFD || команда == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, команда); VALUE = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, команда, VALUE, 0, 0));
}

int open(const char *файл_кертү_исем, int ачу_Параметрлар, ...) {
    mode_t 허가 = 0;
    if (ачу_Параметрлар & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, ачу_Параметрлар);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return ачу_файл(файл_кертү_исем, ачу_Параметрлар, 허가);
}
int creat(const char *файл_кертү_исем, mode_t 허가) {
    return Төзү_файл(файл_кертү_исем, 허가);
}
ssize_t read(int 파일서술자, void *мәгълүмат, size_t байт_COUNT) {
    return 파일자료읽기(파일서술자, мәгълүмат, байт_COUNT);
}
ssize_t write(int 파일서술자, const void *мәгълүмат, size_t байт_COUNT) {
    return язу_файл_мәгълүмат(파일서술자, мәгълүмат, байт_COUNT);
}
int close(int 파일서술자) {
    return чик_файл(파일서술자);
}
off_t lseek(int 파일서술자, off_t OFFSET_VALUE, int экранга_җибәрү_тамыр) {
    return эзләү_файл(파일서술자, OFFSET_VALUE, экранга_җибәрү_тамыр);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *файл_кертү_исем) {
    return бетерү_файл_кертү_исем(файл_кертү_исем);
}
int ftruncate(int 파일서술자, off_t байт_COUNT) {
    return җыелма_файл_озынлык(파일서술자, байт_COUNT);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *халәт_VALUE) {
    return 파일상태읽기(파일서술자, халәт_VALUE);
}
int fcntl(int 파일서술자, int команда, ...) {
    int VALUE = 0;
    if (команда == F_DUPFD || команда == F_DUPFD_CLOEXEC || команда == F_SETFD || команда == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, команда); VALUE = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, команда, VALUE);
}
