#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int ئەنجام) {
    if (ئەنجام < 0) { 오류번호 = -ئەنجام; return -1; }
    return ئەنجام;
}
int کردنەوە_فایل(const char *فایل_تێنووسین_ناو, int کردنەوە_ڕێكبەندەكان, ...) {
    mode_t 허가 = 0;
    if (کردنەوە_ڕێكبەندەكان & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, کردنەوە_ڕێكبەندەكان);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)فایل_تێنووسین_ناو, کردنەوە_ڕێكبەندەكان, 허가, 0, 0));
}
int دروستکردن_فایل(const char *فایل_تێنووسین_ناو, mode_t 허가) { return کردنەوە_فایل(فایل_تێنووسین_ناو, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *دەیتا, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)دەیتا, 바이트수, 0, 0));
}
ssize_t ڕایت_کردن_فایل_دەیتا(int 파일서술자, const void *دەیتا, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)دەیتا, 바이트수, 0, 0));
}
int داخستن_فایل(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t گەڕان_فایل(int 파일서술자, off_t ئۆفسێت_نرخ, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, ئۆفسێت_نرخ, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *دۆخ_نرخ) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)دۆخ_نرخ, 0, 0, 0)); }
int لابردن_فایل_تێنووسین_ناو(const char *فایل_تێنووسین_ناو) { return 호출결과(jkoros_syscall(38, (int)فایل_تێنووسین_ناو, 0, 0, 0, 0)); }
int سێت_فایل_درێژی(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int فەرمان, ...) {
    int نرخ = 0;
    if (فەرمان == F_DUPFD || فەرمان == F_DUPFD_CLOEXEC || فەرمان == F_SETFD || فەرمان == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, فەرمان); نرخ = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, فەرمان, نرخ, 0, 0));
}

int open(const char *فایل_تێنووسین_ناو, int کردنەوە_ڕێكبەندەكان, ...) {
    mode_t 허가 = 0;
    if (کردنەوە_ڕێكبەندەكان & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, کردنەوە_ڕێكبەندەكان);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return کردنەوە_فایل(فایل_تێنووسین_ناو, کردنەوە_ڕێكبەندەكان, 허가);
}
int creat(const char *فایل_تێنووسین_ناو, mode_t 허가) {
    return دروستکردن_فایل(فایل_تێنووسین_ناو, 허가);
}
ssize_t read(int 파일서술자, void *دەیتا, size_t 바이트수) {
    return 파일자료읽기(파일서술자, دەیتا, 바이트수);
}
ssize_t write(int 파일서술자, const void *دەیتا, size_t 바이트수) {
    return ڕایت_کردن_فایل_دەیتا(파일서술자, دەیتا, 바이트수);
}
int close(int 파일서술자) {
    return داخستن_فایل(파일서술자);
}
off_t lseek(int 파일서술자, off_t ئۆفسێت_نرخ, int 기준) {
    return گەڕان_فایل(파일서술자, ئۆفسێت_نرخ, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *فایل_تێنووسین_ناو) {
    return لابردن_فایل_تێنووسین_ناو(فایل_تێنووسین_ناو);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return سێت_فایل_درێژی(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *دۆخ_نرخ) {
    return 파일상태읽기(파일서술자, دۆخ_نرخ);
}
int fcntl(int 파일서술자, int فەرمان, ...) {
    int نرخ = 0;
    if (فەرمان == F_DUPFD || فەرمان == F_DUPFD_CLOEXEC || فەرمان == F_SETFD || فەرمان == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, فەرمان); نرخ = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, فەرمان, نرخ);
}
