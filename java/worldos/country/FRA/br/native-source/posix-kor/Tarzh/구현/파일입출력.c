#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int disoc_h) {
    if (disoc_h < 0) { 오류번호 = -disoc_h; return -1; }
    return disoc_h;
}
int Digeriñ_ur_restr(const char *파일이름, int 열기설정, ...) {
    mode_t 허가 = 0;
    if (열기설정 & O_CREAT) {
        __builtin_va_list Arventennoù;
        __builtin_va_start(Arventennoù, 열기설정);
        허가 = __builtin_va_arg(Arventennoù, mode_t);
        __builtin_va_end(Arventennoù);
    }
    return 호출결과(jkoros_syscall(30, (int)파일이름, 열기설정, 허가, 0, 0));
}
int 파일만들기(const char *파일이름, mode_t 허가) { return Digeriñ_ur_restr(파일이름, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *자료, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)자료, 바이트수, 0, 0));
}
ssize_t 파일자료쓰기(int 파일서술자, const void *자료, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)자료, 바이트수, 0, 0));
}
int 파일닫기(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t 파일위치옮기기(int 파일서술자, off_t 변위, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, 변위, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *Stad) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)Stad, 0, 0, 0)); }
int 파일이름지우기(const char *파일이름) { return 호출결과(jkoros_syscall(38, (int)파일이름, 0, 0, 0, 0)); }
int 파일길이정하기(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Arc_had, ...) {
    int Talvoud = 0;
    if (Arc_had == F_DUPFD || Arc_had == F_DUPFD_CLOEXEC || Arc_had == F_SETFD || Arc_had == F_SETFL) {
        __builtin_va_list Arventennoù;
        __builtin_va_start(Arventennoù, Arc_had); Talvoud = __builtin_va_arg(Arventennoù, int); __builtin_va_end(Arventennoù);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Arc_had, Talvoud, 0, 0));
}

int open(const char *파일이름, int 열기설정, ...) {
    mode_t 허가 = 0;
    if (열기설정 & O_CREAT) {
        __builtin_va_list Arventennoù;
        __builtin_va_start(Arventennoù, 열기설정);
        허가 = __builtin_va_arg(Arventennoù, mode_t);
        __builtin_va_end(Arventennoù);
    }
    return Digeriñ_ur_restr(파일이름, 열기설정, 허가);
}
int creat(const char *파일이름, mode_t 허가) {
    return 파일만들기(파일이름, 허가);
}
ssize_t read(int 파일서술자, void *자료, size_t 바이트수) {
    return 파일자료읽기(파일서술자, 자료, 바이트수);
}
ssize_t write(int 파일서술자, const void *자료, size_t 바이트수) {
    return 파일자료쓰기(파일서술자, 자료, 바이트수);
}
int close(int 파일서술자) {
    return 파일닫기(파일서술자);
}
off_t lseek(int 파일서술자, off_t 변위, int 기준) {
    return 파일위치옮기기(파일서술자, 변위, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *파일이름) {
    return 파일이름지우기(파일이름);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return 파일길이정하기(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *Stad) {
    return 파일상태읽기(파일서술자, Stad);
}
int fcntl(int 파일서술자, int Arc_had, ...) {
    int Talvoud = 0;
    if (Arc_had == F_DUPFD || Arc_had == F_DUPFD_CLOEXEC || Arc_had == F_SETFD || Arc_had == F_SETFL) {
        __builtin_va_list Arventennoù;
        __builtin_va_start(Arventennoù, Arc_had); Talvoud = __builtin_va_arg(Arventennoù, int); __builtin_va_end(Arventennoù);
    }
    return 파일서술자제어(파일서술자, Arc_had, Talvoud);
}
