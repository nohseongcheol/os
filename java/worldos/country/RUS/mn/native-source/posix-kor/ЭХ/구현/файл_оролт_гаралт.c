#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int дүн) {
    if (дүн < 0) { 오류번호 = -дүн; return -1; }
    return дүн;
}
int нээх_файл(const char *файл_оролт_нэр, int нээх_Тохиргоо, ...) {
    mode_t 허가 = 0;
    if (нээх_Тохиргоо & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, нээх_Тохиргоо);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)файл_оролт_нэр, нээх_Тохиргоо, 허가, 0, 0));
}
int үүсгэх_файл(const char *файл_оролт_нэр, mode_t 허가) { return нээх_файл(файл_оролт_нэр, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *өгөгдөл, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)өгөгдөл, 바이트수, 0, 0));
}
ssize_t бичих_файл_өгөгдөл(int 파일서술자, const void *өгөгдөл, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)өгөгдөл, 바이트수, 0, 0));
}
int хаах_файл(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t хайх_файл(int 파일서술자, off_t Оффсет_утга, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Оффсет_утга, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *төлөв_утга) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)төлөв_утга, 0, 0, 0)); }
int арилгах_файл_оролт_нэр(const char *файл_оролт_нэр) { return 호출결과(jkoros_syscall(38, (int)файл_оролт_нэр, 0, 0, 0, 0)); }
int багц_файл_урт(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Тушаал, ...) {
    int утга = 0;
    if (Тушаал == F_DUPFD || Тушаал == F_DUPFD_CLOEXEC || Тушаал == F_SETFD || Тушаал == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Тушаал); утга = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Тушаал, утга, 0, 0));
}

int open(const char *файл_оролт_нэр, int нээх_Тохиргоо, ...) {
    mode_t 허가 = 0;
    if (нээх_Тохиргоо & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, нээх_Тохиргоо);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return нээх_файл(файл_оролт_нэр, нээх_Тохиргоо, 허가);
}
int creat(const char *файл_оролт_нэр, mode_t 허가) {
    return үүсгэх_файл(файл_оролт_нэр, 허가);
}
ssize_t read(int 파일서술자, void *өгөгдөл, size_t 바이트수) {
    return 파일자료읽기(파일서술자, өгөгдөл, 바이트수);
}
ssize_t write(int 파일서술자, const void *өгөгдөл, size_t 바이트수) {
    return бичих_файл_өгөгдөл(파일서술자, өгөгдөл, 바이트수);
}
int close(int 파일서술자) {
    return хаах_файл(파일서술자);
}
off_t lseek(int 파일서술자, off_t Оффсет_утга, int 기준) {
    return хайх_файл(파일서술자, Оффсет_утга, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *файл_оролт_нэр) {
    return арилгах_файл_оролт_нэр(файл_оролт_нэр);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return багц_файл_урт(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *төлөв_утга) {
    return 파일상태읽기(파일서술자, төлөв_утга);
}
int fcntl(int 파일서술자, int Тушаал, ...) {
    int утга = 0;
    if (Тушаал == F_DUPFD || Тушаал == F_DUPFD_CLOEXEC || Тушаал == F_SETFD || Тушаал == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, Тушаал); утга = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, Тушаал, утга);
}
