#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int натиҷа) {
    if (натиҷа < 0) { 오류번호 = -натиҷа; return -1; }
    return натиҷа;
}
int кушодан_файл(const char *файл_ворида_ном, int кушодан_Танзимот, ...) {
    mode_t 허가 = 0;
    if (кушодан_Танзимот & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, кушодан_Танзимот);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)файл_ворида_ном, кушодан_Танзимот, 허가, 0, 0));
}
int эҷод_кардан_файл(const char *файл_ворида_ном, mode_t 허가) { return кушодан_файл(файл_ворида_ном, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *иттилоот, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)иттилоот, 바이트수, 0, 0));
}
ssize_t навиштан_файл_иттилоот(int 파일서술자, const void *иттилоот, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)иттилоот, 바이트수, 0, 0));
}
int пӯшидан_файл(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t ҷустан_файл(int 파일서술자, off_t Интиқолшавӣ_қимат, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Интиқолшавӣ_қимат, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *вазъият_қимат) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)вазъият_қимат, 0, 0, 0)); }
int тоза_кардан_файл_ворида_ном(const char *файл_ворида_ном) { return 호출결과(jkoros_syscall(38, (int)файл_ворида_ном, 0, 0, 0, 0)); }
int маҷмуъ_файл_дарозӣ(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int фармон, ...) {
    int қимат = 0;
    if (фармон == F_DUPFD || фармон == F_DUPFD_CLOEXEC || фармон == F_SETFD || фармон == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, фармон); қимат = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, фармон, қимат, 0, 0));
}

int open(const char *файл_ворида_ном, int кушодан_Танзимот, ...) {
    mode_t 허가 = 0;
    if (кушодан_Танзимот & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, кушодан_Танзимот);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return кушодан_файл(файл_ворида_ном, кушодан_Танзимот, 허가);
}
int creat(const char *файл_ворида_ном, mode_t 허가) {
    return эҷод_кардан_файл(файл_ворида_ном, 허가);
}
ssize_t read(int 파일서술자, void *иттилоот, size_t 바이트수) {
    return 파일자료읽기(파일서술자, иттилоот, 바이트수);
}
ssize_t write(int 파일서술자, const void *иттилоот, size_t 바이트수) {
    return навиштан_файл_иттилоот(파일서술자, иттилоот, 바이트수);
}
int close(int 파일서술자) {
    return пӯшидан_файл(파일서술자);
}
off_t lseek(int 파일서술자, off_t Интиқолшавӣ_қимат, int 기준) {
    return ҷустан_файл(파일서술자, Интиқолшавӣ_қимат, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *файл_ворида_ном) {
    return тоза_кардан_файл_ворида_ном(файл_ворида_ном);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return маҷмуъ_файл_дарозӣ(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *вазъият_қимат) {
    return 파일상태읽기(파일서술자, вазъият_қимат);
}
int fcntl(int 파일서술자, int фармон, ...) {
    int қимат = 0;
    if (фармон == F_DUPFD || фармон == F_DUPFD_CLOEXEC || фармон == F_SETFD || фармон == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, фармон); қимат = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, фармон, қимат);
}
