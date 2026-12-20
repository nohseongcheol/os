#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int نَتِیجَہ) {
    if (نَتِیجَہ < 0) { 오류번호 = -نَتِیجَہ; return -1; }
    return نَتِیجَہ;
}
int بنڑاؤ_فائل(const char *فائل_داخلہ_ناں, int بنڑاؤ_سیٹنگاں, ...) {
    mode_t 허가 = 0;
    if (بنڑاؤ_سیٹنگاں & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, بنڑاؤ_سیٹنگاں);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)فائل_داخلہ_ناں, بنڑاؤ_سیٹنگاں, 허가, 0, 0));
}
int بنڑاؤ_فائل_e47823fb(const char *فائل_داخلہ_ناں, mode_t 허가) { return بنڑاؤ_فائل(فائل_داخلہ_ناں, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *کوائف, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)کوائف, 바이트수, 0, 0));
}
ssize_t لکھو_فائل_کوائف(int 파일서술자, const void *کوائف, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)کوائف, 바이트수, 0, 0));
}
int بند_کرو_فائل(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t تلاش_کرو_فائل(int 파일서술자, off_t آف_سیٹ_قدر, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, آف_سیٹ_قدر, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *حالت_قدر) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)حالت_قدر, 0, 0, 0)); }
int ہٹاؤ_فائل_داخلہ_ناں(const char *فائل_داخلہ_ناں) { return 호출결과(jkoros_syscall(38, (int)فائل_داخلہ_ناں, 0, 0, 0, 0)); }
int سیٹ_فائل_لمبائی(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int حکم, ...) {
    int قدر = 0;
    if (حکم == F_DUPFD || حکم == F_DUPFD_CLOEXEC || حکم == F_SETFD || حکم == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, حکم); قدر = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, حکم, قدر, 0, 0));
}

int open(const char *فائل_داخلہ_ناں, int بنڑاؤ_سیٹنگاں, ...) {
    mode_t 허가 = 0;
    if (بنڑاؤ_سیٹنگاں & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, بنڑاؤ_سیٹنگاں);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return بنڑاؤ_فائل(فائل_داخلہ_ناں, بنڑاؤ_سیٹنگاں, 허가);
}
int creat(const char *فائل_داخلہ_ناں, mode_t 허가) {
    return بنڑاؤ_فائل_e47823fb(فائل_داخلہ_ناں, 허가);
}
ssize_t read(int 파일서술자, void *کوائف, size_t 바이트수) {
    return 파일자료읽기(파일서술자, کوائف, 바이트수);
}
ssize_t write(int 파일서술자, const void *کوائف, size_t 바이트수) {
    return لکھو_فائل_کوائف(파일서술자, کوائف, 바이트수);
}
int close(int 파일서술자) {
    return بند_کرو_فائل(파일서술자);
}
off_t lseek(int 파일서술자, off_t آف_سیٹ_قدر, int 기준) {
    return تلاش_کرو_فائل(파일서술자, آف_سیٹ_قدر, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *فائل_داخلہ_ناں) {
    return ہٹاؤ_فائل_داخلہ_ناں(فائل_داخلہ_ناں);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return سیٹ_فائل_لمبائی(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *حالت_قدر) {
    return 파일상태읽기(파일서술자, حالت_قدر);
}
int fcntl(int 파일서술자, int حکم, ...) {
    int قدر = 0;
    if (حکم == F_DUPFD || حکم == F_DUPFD_CLOEXEC || حکم == F_SETFD || حکم == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, حکم); قدر = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, حکم, قدر);
}
