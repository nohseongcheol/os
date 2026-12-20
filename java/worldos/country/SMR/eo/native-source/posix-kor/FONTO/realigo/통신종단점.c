#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int 통신주소묶기(int 파일서술자, const struct sockaddr *adreso, socklen_t 주소길이) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)adreso, 주소길이, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *datumo, size_t 바이트수, int Agordoj,
               const struct sockaddr *adreso, socklen_t 주소길이) {
    int 요청[2] = {(int)adreso, 주소길이};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)datumo, 바이트수, Agordoj, (int)요청));
}
ssize_t 자료전문받기(int 파일서술자, void *datumo, size_t 바이트수, int Agordoj,
                 struct sockaddr *adreso, socklen_t *주소길이) {
    int 요청[2] = {(int)adreso, (int)주소길이};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)datumo, 바이트수, Agordoj, (int)요청));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *adreso, socklen_t *주소길이) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)adreso, (int)주소길이, 0, 0));
}
int 통신설정바꾸기(int 파일서술자, int 계층, int 설정이름, const void *Valoro, socklen_t 값길이) {
    if (계층 != SOL_SOCKET || 설정이름 != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!Valoro) { errno = EFAULT; return -1; }
    if (값길이 != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *Horo = Valoro;
    if (Horo->tv_sec < 0 || Horo->tv_sec > 2 || Horo->tv_usec < 0 || Horo->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int milisekundo = Horo->tv_sec * 1000 + (Horo->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, milisekundo, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t Valoro) { return (Valoro << 8) | (Valoro >> 8); }
uint16_t 장치차례짧은수(uint16_t Valoro) { return 망차례짧은수(Valoro); }
uint32_t 망차례정수(uint32_t Valoro) {
    return (Valoro << 24) | ((Valoro << 8) & 0xff0000U) | ((Valoro >> 8) & 0xff00U) | (Valoro >> 24);
}
uint32_t 장치차례정수(uint32_t Valoro) { return 망차례정수(Valoro); }
int 망주소해석하기(int 주소체계, const char *signoĉeno, void *adreso) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!signoĉeno || !adreso) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int 칸 = 0; 칸 < 4; 칸++) {
        int Valoro = 0, 자릿수 = 0;
        const char *Ruli = signoĉeno;
        while (*signoĉeno >= '0' && *signoĉeno <= '9') {
            if (++자릿수 > 3) return 0;
            Valoro = Valoro * 10 + *signoĉeno++ - '0';
        }
        if (!자릿수 || Valoro > 255 || (자릿수 > 1 && *Ruli == '0')) return 0;
        임시[칸] = Valoro;
        if (칸 < 3) { if (*signoĉeno++ != '.') return 0; }
        else if (*signoĉeno) return 0;
    }
    for (int 칸 = 0; 칸 < 4; 칸++) ((unsigned char *)adreso)[칸] = 임시[칸];
    return 1;
}
const char *망주소표기하기(int 주소체계, const void *adreso, char *signoĉeno, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!adreso || !signoĉeno) { errno = EFAULT; return 0; }
    const unsigned char *nombro = adreso;
    char 임시[16]; unsigned int longo = 0;
    for (int 칸 = 0; 칸 < 4; 칸++) {
        unsigned int Valoro = nombro[칸];
        if (Valoro >= 100) 임시[longo++] = '0' + Valoro / 100;
        if (Valoro >= 10) 임시[longo++] = '0' + Valoro / 10 % 10;
        임시[longo++] = '0' + Valoro % 10;
        if (칸 < 3) 임시[longo++] = '.';
    }
    임시[longo++] = 0;
    if (용량 < longo) { errno = ENOSPC; return 0; }
    for (unsigned int 칸 = 0; 칸 < longo; 칸++) signoĉeno[칸] = 임시[칸];
    return signoĉeno;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return 통신종단점만들기(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *adreso, socklen_t 주소길이) {
    return 통신주소묶기(파일서술자, adreso, 주소길이);
}
ssize_t sendto(int 파일서술자, const void *datumo, size_t 바이트수, int Agordoj,
               const struct sockaddr *adreso, socklen_t 주소길이) {
    return 자료전문보내기(파일서술자, datumo, 바이트수, Agordoj, adreso, 주소길이);
}
ssize_t recvfrom(int 파일서술자, void *datumo, size_t 바이트수, int Agordoj,
                 struct sockaddr *adreso, socklen_t *주소길이) {
    return 자료전문받기(파일서술자, datumo, 바이트수, Agordoj, adreso, 주소길이);
}
int getsockname(int 파일서술자, struct sockaddr *adreso, socklen_t *주소길이) {
    return 통신주소읽기(파일서술자, adreso, 주소길이);
}
int setsockopt(int 파일서술자, int 계층, int 설정이름, const void *Valoro, socklen_t 값길이) {
    return 통신설정바꾸기(파일서술자, 계층, 설정이름, Valoro, 값길이);
}
int inet_pton(int 주소체계, const char *signoĉeno, void *adreso) {
    return 망주소해석하기(주소체계, signoĉeno, adreso);
}
const char *inet_ntop(int 주소체계, const void *adreso, char *signoĉeno, socklen_t 용량) {
    return 망주소표기하기(주소체계, adreso, signoĉeno, 용량);
}
uint16_t htons(uint16_t Valoro) {
    return 망차례짧은수(Valoro);
}
uint32_t htonl(uint32_t Valoro) {
    return 망차례정수(Valoro);
}
uint16_t ntohs(uint16_t Valoro) {
    return 장치차례짧은수(Valoro);
}
uint32_t ntohl(uint32_t Valoro) {
    return 장치차례정수(Valoro);
}
