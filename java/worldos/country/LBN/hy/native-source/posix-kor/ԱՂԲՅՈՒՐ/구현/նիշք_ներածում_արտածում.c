#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int չափ) {
    if (չափ < 0) { 오류번호 = -չափ; return -1; }
    return չափ;
}
int բացել_նիշք(const char *նիշք_մուտքագրում_անուն, int բացել_Կարգավորումներ, ...) {
    mode_t 허가 = 0;
    if (բացել_Կարգավորումներ & O_CREAT) {
        __builtin_va_list արգումենտ;
        __builtin_va_start(արգումենտ, բացել_Կարգավորումներ);
        허가 = __builtin_va_arg(արգումենտ, mode_t);
        __builtin_va_end(արգումենտ);
    }
    return 호출결과(jkoros_syscall(30, (int)նիշք_մուտքագրում_անուն, բացել_Կարգավորումներ, 허가, 0, 0));
}
int Կերտի_ր_նիշք(const char *նիշք_մուտքագրում_անուն, mode_t 허가) { return բացել_նիշք(նիշք_մուտքագրում_անուն, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *տվյալ, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)տվյալ, 바이트수, 0, 0));
}
ssize_t գրել_նիշք_տվյալ(int 파일서술자, const void *տվյալ, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)տվյալ, 바이트수, 0, 0));
}
int փակել_նիշք(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t որոնել_նիշք(int 파일서술자, off_t Տեղաշարժում_արժեք, int արձակել_արմատ) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Տեղաշարժում_արժեք, արձակել_արմատ, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *վիճակ_արժեք) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)վիճակ_արժեք, 0, 0, 0)); }
int հեռացնել_նիշք_մուտքագրում_անուն(const char *նիշք_մուտքագրում_անուն) { return 호출결과(jkoros_syscall(38, (int)նիշք_մուտքագրում_անուն, 0, 0, 0, 0)); }
int կազմ_նիշք_տեւողություն(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Հրահանգ, ...) {
    int արժեք = 0;
    if (Հրահանգ == F_DUPFD || Հրահանգ == F_DUPFD_CLOEXEC || Հրահանգ == F_SETFD || Հրահանգ == F_SETFL) {
        __builtin_va_list արգումենտ;
        __builtin_va_start(արգումենտ, Հրահանգ); արժեք = __builtin_va_arg(արգումենտ, int); __builtin_va_end(արգումենտ);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Հրահանգ, արժեք, 0, 0));
}

int open(const char *նիշք_մուտքագրում_անուն, int բացել_Կարգավորումներ, ...) {
    mode_t 허가 = 0;
    if (բացել_Կարգավորումներ & O_CREAT) {
        __builtin_va_list արգումենտ;
        __builtin_va_start(արգումենտ, բացել_Կարգավորումներ);
        허가 = __builtin_va_arg(արգումենտ, mode_t);
        __builtin_va_end(արգումենտ);
    }
    return բացել_նիշք(նիշք_մուտքագրում_անուն, բացել_Կարգավորումներ, 허가);
}
int creat(const char *նիշք_մուտքագրում_անուն, mode_t 허가) {
    return Կերտի_ր_նիշք(նիշք_մուտքագրում_անուն, 허가);
}
ssize_t read(int 파일서술자, void *տվյալ, size_t 바이트수) {
    return 파일자료읽기(파일서술자, տվյալ, 바이트수);
}
ssize_t write(int 파일서술자, const void *տվյալ, size_t 바이트수) {
    return գրել_նիշք_տվյալ(파일서술자, տվյալ, 바이트수);
}
int close(int 파일서술자) {
    return փակել_նիշք(파일서술자);
}
off_t lseek(int 파일서술자, off_t Տեղաշարժում_արժեք, int արձակել_արմատ) {
    return որոնել_նիշք(파일서술자, Տեղաշարժում_արժեք, արձակել_արմատ);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *նիշք_մուտքագրում_անուն) {
    return հեռացնել_նիշք_մուտքագրում_անուն(նիշք_մուտքագրում_անուն);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return կազմ_նիշք_տեւողություն(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *վիճակ_արժեք) {
    return 파일상태읽기(파일서술자, վիճակ_արժեք);
}
int fcntl(int 파일서술자, int Հրահանգ, ...) {
    int արժեք = 0;
    if (Հրահանգ == F_DUPFD || Հրահանգ == F_DUPFD_CLOEXEC || Հրահանգ == F_SETFD || Հրահանգ == F_SETFL) {
        __builtin_va_list արգումենտ;
        __builtin_va_start(արգումենտ, Հրահանգ); արժեք = __builtin_va_arg(արգումենտ, int); __builtin_va_end(արգումենտ);
    }
    return 파일서술자제어(파일서술자, Հրահանգ, արժեք);
}
