#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int 열기(const char *경로, int 방식, ...) {
    if ((방식 & O_CREAT)
#ifdef O_TMPFILE
        || (방식 & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list 인수;
        va_start(인수, 방식);
        mode_t 설정 = va_arg(인수, mode_t);
        va_end(인수);
        return (open)(경로, 방식, 설정);
    }
    return (open)(경로, 방식);
}

static inline ssize_t 읽기(int 자료파일, void *자료, size_t 크기) {
    return (read)(자료파일, 자료, 크기);
}

static inline ssize_t 쓰기(int 자료파일, const void *자료, size_t 크기) {
    return (write)(자료파일, 자료, 크기);
}

static inline int 닫기(int 자료파일) {
    return (close)(자료파일);
}

static inline off_t 위치옮기기(int 자료파일, off_t 위치, int 방식) {
    return (lseek)(자료파일, 위치, 방식);
}

static inline int 기록맞추기(int 자료파일) {
    return (fsync)(자료파일);
}

static inline int 지우기(const char *경로) {
    return (unlink)(경로);
}

static inline int 연결하기(int 자료파일, const struct sockaddr *주소, socklen_t 크기) {
    return (connect)(자료파일, 주소, 크기);
}
