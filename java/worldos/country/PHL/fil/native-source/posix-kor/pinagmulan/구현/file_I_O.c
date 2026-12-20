#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int sukat) {
    if (sukat < 0) { 오류번호 = -sukat; return -1; }
    return sukat;
}
int buksan_file(const char *file_pagpasok_pangalan, int buksan_Mga_Setting, ...) {
    mode_t 허가 = 0;
    if (buksan_Mga_Setting & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, buksan_Mga_Setting);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)file_pagpasok_pangalan, buksan_Mga_Setting, 허가, 0, 0));
}
int Create_file(const char *file_pagpasok_pangalan, mode_t 허가) { return buksan_file(file_pagpasok_pangalan, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t byte_COUNT) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)data, byte_COUNT, 0, 0));
}
ssize_t sumulat_file_data(int 파일서술자, const void *data, size_t byte_COUNT) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)data, byte_COUNT, 0, 0));
}
int isara_file(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t i_seek_file(int 파일서술자, off_t OFFSET_VALUE, int Project_root) {
    return 호출결과(jkoros_syscall(34, 파일서술자, OFFSET_VALUE, Project_root, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *katayuan_VALUE) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)katayuan_VALUE, 0, 0, 0)); }
int tanggalin_file_pagpasok_pangalan(const char *file_pagpasok_pangalan) { return 호출결과(jkoros_syscall(38, (int)file_pagpasok_pangalan, 0, 0, 0, 0)); }
int set_file_haba(int 파일서술자, off_t byte_COUNT) { return 호출결과(jkoros_syscall(39, 파일서술자, byte_COUNT, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int utos, ...) {
    int VALUE = 0;
    if (utos == F_DUPFD || utos == F_DUPFD_CLOEXEC || utos == F_SETFD || utos == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, utos); VALUE = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, utos, VALUE, 0, 0));
}

int open(const char *file_pagpasok_pangalan, int buksan_Mga_Setting, ...) {
    mode_t 허가 = 0;
    if (buksan_Mga_Setting & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, buksan_Mga_Setting);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return buksan_file(file_pagpasok_pangalan, buksan_Mga_Setting, 허가);
}
int creat(const char *file_pagpasok_pangalan, mode_t 허가) {
    return Create_file(file_pagpasok_pangalan, 허가);
}
ssize_t read(int 파일서술자, void *data, size_t byte_COUNT) {
    return 파일자료읽기(파일서술자, data, byte_COUNT);
}
ssize_t write(int 파일서술자, const void *data, size_t byte_COUNT) {
    return sumulat_file_data(파일서술자, data, byte_COUNT);
}
int close(int 파일서술자) {
    return isara_file(파일서술자);
}
off_t lseek(int 파일서술자, off_t OFFSET_VALUE, int Project_root) {
    return i_seek_file(파일서술자, OFFSET_VALUE, Project_root);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *file_pagpasok_pangalan) {
    return tanggalin_file_pagpasok_pangalan(file_pagpasok_pangalan);
}
int ftruncate(int 파일서술자, off_t byte_COUNT) {
    return set_file_haba(파일서술자, byte_COUNT);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *katayuan_VALUE) {
    return 파일상태읽기(파일서술자, katayuan_VALUE);
}
int fcntl(int 파일서술자, int utos, ...) {
    int VALUE = 0;
    if (utos == F_DUPFD || utos == F_DUPFD_CLOEXEC || utos == F_SETFD || utos == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, utos); VALUE = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, utos, VALUE);
}
