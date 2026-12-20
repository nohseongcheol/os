#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int পৰিমাপ) {
    if (পৰিমাপ < 0) { 오류번호 = -পৰিমাপ; return -1; }
    return পৰিমাপ;
}
int খোলক_ফাইল(const char *ফাইল_প্রবিষ্ট_নাম, int খোলক_ছেটিংছ, ...) {
    mode_t 허가 = 0;
    if (খোলক_ছেটিংছ & O_CREAT) {
        __builtin_va_list তৰ্কসমূহ;
        __builtin_va_start(তৰ্কসমূহ, খোলক_ছেটিংছ);
        허가 = __builtin_va_arg(তৰ্কসমূহ, mode_t);
        __builtin_va_end(তৰ্কসমূহ);
    }
    return 호출결과(jkoros_syscall(30, (int)ফাইল_প্রবিষ্ট_নাম, খোলক_ছেটিংছ, 허가, 0, 0));
}
int ক্ৰিয়েট_ফাইল(const char *ফাইল_প্রবিষ্ট_নাম, mode_t 허가) { return খোলক_ফাইল(ফাইল_প্রবিষ্ট_নাম, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *ডাটা, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)ডাটা, 바이트수, 0, 0));
}
ssize_t লিখক_ফাইল_ডাটা(int 파일서술자, const void *ডাটা, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)ডাটা, 바이트수, 0, 0));
}
int বন্ধ_কৰক_ফাইল(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t ছীক_ফাইল(int 파일서술자, off_t অফছেট_মান, int 기준) {
    return 호출결과(jkoros_syscall(34, 파일서술자, অফছেট_মান, 기준, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *অৱস্থা_মান) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)অৱস্থা_মান, 0, 0, 0)); }
int আঁতৰাওক_ফাইল_প্রবিষ্ট_নাম(const char *ফাইল_প্রবিষ্ট_নাম) { return 호출결과(jkoros_syscall(38, (int)ফাইল_প্রবিষ্ট_নাম, 0, 0, 0, 0)); }
int ছেট_ফাইল_দৈর্ঘ্য(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int কমান্ড, ...) {
    int মান = 0;
    if (কমান্ড == F_DUPFD || কমান্ড == F_DUPFD_CLOEXEC || কমান্ড == F_SETFD || কমান্ড == F_SETFL) {
        __builtin_va_list তৰ্কসমূহ;
        __builtin_va_start(তৰ্কসমূহ, কমান্ড); মান = __builtin_va_arg(তৰ্কসমূহ, int); __builtin_va_end(তৰ্কসমূহ);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, কমান্ড, মান, 0, 0));
}

int open(const char *ফাইল_প্রবিষ্ট_নাম, int খোলক_ছেটিংছ, ...) {
    mode_t 허가 = 0;
    if (খোলক_ছেটিংছ & O_CREAT) {
        __builtin_va_list তৰ্কসমূহ;
        __builtin_va_start(তৰ্কসমূহ, খোলক_ছেটিংছ);
        허가 = __builtin_va_arg(তৰ্কসমূহ, mode_t);
        __builtin_va_end(তৰ্কসমূহ);
    }
    return খোলক_ফাইল(ফাইল_প্রবিষ্ট_নাম, খোলক_ছেটিংছ, 허가);
}
int creat(const char *ফাইল_প্রবিষ্ট_নাম, mode_t 허가) {
    return ক্ৰিয়েট_ফাইল(ফাইল_প্রবিষ্ট_নাম, 허가);
}
ssize_t read(int 파일서술자, void *ডাটা, size_t 바이트수) {
    return 파일자료읽기(파일서술자, ডাটা, 바이트수);
}
ssize_t write(int 파일서술자, const void *ডাটা, size_t 바이트수) {
    return লিখক_ফাইল_ডাটা(파일서술자, ডাটা, 바이트수);
}
int close(int 파일서술자) {
    return বন্ধ_কৰক_ফাইল(파일서술자);
}
off_t lseek(int 파일서술자, off_t অফছেট_মান, int 기준) {
    return ছীক_ফাইল(파일서술자, অফছেট_মান, 기준);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *ফাইল_প্রবিষ্ট_নাম) {
    return আঁতৰাওক_ফাইল_প্রবিষ্ট_নাম(ফাইল_প্রবিষ্ট_নাম);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return ছেট_ফাইল_দৈর্ঘ্য(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *অৱস্থা_মান) {
    return 파일상태읽기(파일서술자, অৱস্থা_মান);
}
int fcntl(int 파일서술자, int কমান্ড, ...) {
    int মান = 0;
    if (কমান্ড == F_DUPFD || কমান্ড == F_DUPFD_CLOEXEC || কমান্ড == F_SETFD || কমান্ড == F_SETFL) {
        __builtin_va_list তৰ্কসমূহ;
        __builtin_va_start(তৰ্কসমূহ, কমান্ড); মান = __builtin_va_arg(তৰ্কসমূহ, int); __builtin_va_end(তৰ্কসমূহ);
    }
    return 파일서술자제어(파일서술자, কমান্ড, মান);
}
