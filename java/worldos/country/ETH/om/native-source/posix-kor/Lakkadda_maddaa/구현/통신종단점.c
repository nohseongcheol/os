#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int 통신주소묶기(int 파일서술자, const struct sockaddr *Teessoo, socklen_t 주소길이) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)Teessoo, 주소길이, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *자료, size_t 바이트수, int Qindaa_inoota,
               const struct sockaddr *Teessoo, socklen_t 주소길이) {
    int 요청[2] = {(int)Teessoo, 주소길이};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)자료, 바이트수, Qindaa_inoota, (int)요청));
}
ssize_t 자료전문받기(int 파일서술자, void *자료, size_t 바이트수, int Qindaa_inoota,
                 struct sockaddr *Teessoo, socklen_t *주소길이) {
    int 요청[2] = {(int)Teessoo, (int)주소길이};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)자료, 바이트수, Qindaa_inoota, (int)요청));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *Teessoo, socklen_t *주소길이) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)Teessoo, (int)주소길이, 0, 0));
}
int 통신설정바꾸기(int 파일서술자, int 계층, int 설정이름, const void *Duudhaa, socklen_t 값길이) {
    if (계층 != SOL_SOCKET || 설정이름 != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!Duudhaa) { errno = EFAULT; return -1; }
    if (값길이 != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *Yeeroo = Duudhaa;
    if (Yeeroo->tv_sec < 0 || Yeeroo->tv_sec > 2 || Yeeroo->tv_usec < 0 || Yeeroo->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int 밀리초 = Yeeroo->tv_sec * 1000 + (Yeeroo->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, 밀리초, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t Duudhaa) { return (Duudhaa << 8) | (Duudhaa >> 8); }
uint16_t 장치차례짧은수(uint16_t Duudhaa) { return 망차례짧은수(Duudhaa); }
uint32_t 망차례정수(uint32_t Duudhaa) {
    return (Duudhaa << 24) | ((Duudhaa << 8) & 0xff0000U) | ((Duudhaa >> 8) & 0xff00U) | (Duudhaa >> 24);
}
uint32_t 장치차례정수(uint32_t Duudhaa) { return 망차례정수(Duudhaa); }
int 망주소해석하기(int 주소체계, const char *문자열, void *Teessoo) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!문자열 || !Teessoo) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int 칸 = 0; 칸 < 4; 칸++) {
        int Duudhaa = 0, 자릿수 = 0;
        const char *시작 = 문자열;
        while (*문자열 >= '0' && *문자열 <= '9') {
            if (++자릿수 > 3) return 0;
            Duudhaa = Duudhaa * 10 + *문자열++ - '0';
        }
        if (!자릿수 || Duudhaa > 255 || (자릿수 > 1 && *시작 == '0')) return 0;
        임시[칸] = Duudhaa;
        if (칸 < 3) { if (*문자열++ != '.') return 0; }
        else if (*문자열) return 0;
    }
    for (int 칸 = 0; 칸 < 4; 칸++) ((unsigned char *)Teessoo)[칸] = 임시[칸];
    return 1;
}
const char *망주소표기하기(int 주소체계, const void *Teessoo, char *문자열, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!Teessoo || !문자열) { errno = EFAULT; return 0; }
    const unsigned char *수 = Teessoo;
    char 임시[16]; unsigned int dheerina = 0;
    for (int 칸 = 0; 칸 < 4; 칸++) {
        unsigned int Duudhaa = 수[칸];
        if (Duudhaa >= 100) 임시[dheerina++] = '0' + Duudhaa / 100;
        if (Duudhaa >= 10) 임시[dheerina++] = '0' + Duudhaa / 10 % 10;
        임시[dheerina++] = '0' + Duudhaa % 10;
        if (칸 < 3) 임시[dheerina++] = '.';
    }
    임시[dheerina++] = 0;
    if (용량 < dheerina) { errno = ENOSPC; return 0; }
    for (unsigned int 칸 = 0; 칸 < dheerina; 칸++) 문자열[칸] = 임시[칸];
    return 문자열;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return 통신종단점만들기(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *Teessoo, socklen_t 주소길이) {
    return 통신주소묶기(파일서술자, Teessoo, 주소길이);
}
ssize_t sendto(int 파일서술자, const void *자료, size_t 바이트수, int Qindaa_inoota,
               const struct sockaddr *Teessoo, socklen_t 주소길이) {
    return 자료전문보내기(파일서술자, 자료, 바이트수, Qindaa_inoota, Teessoo, 주소길이);
}
ssize_t recvfrom(int 파일서술자, void *자료, size_t 바이트수, int Qindaa_inoota,
                 struct sockaddr *Teessoo, socklen_t *주소길이) {
    return 자료전문받기(파일서술자, 자료, 바이트수, Qindaa_inoota, Teessoo, 주소길이);
}
int getsockname(int 파일서술자, struct sockaddr *Teessoo, socklen_t *주소길이) {
    return 통신주소읽기(파일서술자, Teessoo, 주소길이);
}
int setsockopt(int 파일서술자, int 계층, int 설정이름, const void *Duudhaa, socklen_t 값길이) {
    return 통신설정바꾸기(파일서술자, 계층, 설정이름, Duudhaa, 값길이);
}
int inet_pton(int 주소체계, const char *문자열, void *Teessoo) {
    return 망주소해석하기(주소체계, 문자열, Teessoo);
}
const char *inet_ntop(int 주소체계, const void *Teessoo, char *문자열, socklen_t 용량) {
    return 망주소표기하기(주소체계, Teessoo, 문자열, 용량);
}
uint16_t htons(uint16_t Duudhaa) {
    return 망차례짧은수(Duudhaa);
}
uint32_t htonl(uint32_t Duudhaa) {
    return 망차례정수(Duudhaa);
}
uint16_t ntohs(uint16_t Duudhaa) {
    return 장치차례짧은수(Duudhaa);
}
uint32_t ntohl(uint32_t Duudhaa) {
    return 장치차례정수(Duudhaa);
}
