#include <파일규약.h>
#include "호출경계.h"

int tõrke_number;
int 호출결과(int TULEMUS) {
    if (TULEMUS < 0) { tõrke_number = -TULEMUS; return -1; }
    return TULEMUS;
}
int avama_Fail(const char *Fail_kirje_nimetus, int avama_Sätted, ...) {
    mode_t 허가 = 0;
    if (avama_Sätted & O_CREAT) {
        __builtin_va_list Argumendid;
        __builtin_va_start(Argumendid, avama_Sätted);
        허가 = __builtin_va_arg(Argumendid, mode_t);
        __builtin_va_end(Argumendid);
    }
    return 호출결과(jkoros_syscall(30, (int)Fail_kirje_nimetus, avama_Sätted, 허가, 0, 0));
}
int avama_Fail_e47823fb(const char *Fail_kirje_nimetus, mode_t 허가) { return avama_Fail(Fail_kirje_nimetus, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *andmed, size_t bait_COUNT) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)andmed, bait_COUNT, 0, 0));
}
ssize_t kirjutamine_Fail_andmed(int 파일서술자, const void *andmed, size_t bait_COUNT) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)andmed, bait_COUNT, 0, 0));
}
int Sule_Fail(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t otsima_Fail(int 파일서술자, off_t nihe_VALUE, int Project_juur) {
    return 호출결과(jkoros_syscall(34, 파일서술자, nihe_VALUE, Project_juur, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *Olek_VALUE) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)Olek_VALUE, 0, 0, 0)); }
int eemaldama_Fail_kirje_nimetus(const char *Fail_kirje_nimetus) { return 호출결과(jkoros_syscall(38, (int)Fail_kirje_nimetus, 0, 0, 0, 0)); }
int 파일길이정하기(int 파일서술자, off_t bait_COUNT) { return 호출결과(jkoros_syscall(39, 파일서술자, bait_COUNT, 0, 0, 0)); }
int kinnitamine_failisalvestusruum(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Käsk, ...) {
    int VALUE = 0;
    if (Käsk == F_DUPFD || Käsk == F_DUPFD_CLOEXEC || Käsk == F_SETFD || Käsk == F_SETFL) {
        __builtin_va_list Argumendid;
        __builtin_va_start(Argumendid, Käsk); VALUE = __builtin_va_arg(Argumendid, int); __builtin_va_end(Argumendid);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Käsk, VALUE, 0, 0));
}

int open(const char *Fail_kirje_nimetus, int avama_Sätted, ...) {
    mode_t 허가 = 0;
    if (avama_Sätted & O_CREAT) {
        __builtin_va_list Argumendid;
        __builtin_va_start(Argumendid, avama_Sätted);
        허가 = __builtin_va_arg(Argumendid, mode_t);
        __builtin_va_end(Argumendid);
    }
    return avama_Fail(Fail_kirje_nimetus, avama_Sätted, 허가);
}
int creat(const char *Fail_kirje_nimetus, mode_t 허가) {
    return avama_Fail_e47823fb(Fail_kirje_nimetus, 허가);
}
ssize_t read(int 파일서술자, void *andmed, size_t bait_COUNT) {
    return 파일자료읽기(파일서술자, andmed, bait_COUNT);
}
ssize_t write(int 파일서술자, const void *andmed, size_t bait_COUNT) {
    return kirjutamine_Fail_andmed(파일서술자, andmed, bait_COUNT);
}
int close(int 파일서술자) {
    return Sule_Fail(파일서술자);
}
off_t lseek(int 파일서술자, off_t nihe_VALUE, int Project_juur) {
    return otsima_Fail(파일서술자, nihe_VALUE, Project_juur);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *Fail_kirje_nimetus) {
    return eemaldama_Fail_kirje_nimetus(Fail_kirje_nimetus);
}
int ftruncate(int 파일서술자, off_t bait_COUNT) {
    return 파일길이정하기(파일서술자, bait_COUNT);
}
int fsync(int 파일서술자) {
    return kinnitamine_failisalvestusruum(파일서술자);
}
int fstat(int 파일서술자, struct stat *Olek_VALUE) {
    return 파일상태읽기(파일서술자, Olek_VALUE);
}
int fcntl(int 파일서술자, int Käsk, ...) {
    int VALUE = 0;
    if (Käsk == F_DUPFD || Käsk == F_DUPFD_CLOEXEC || Käsk == F_SETFD || Käsk == F_SETFL) {
        __builtin_va_list Argumendid;
        __builtin_va_start(Argumendid, Käsk); VALUE = __builtin_va_arg(Argumendid, int); __builtin_va_end(Argumendid);
    }
    return 파일서술자제어(파일서술자, Käsk, VALUE);
}
