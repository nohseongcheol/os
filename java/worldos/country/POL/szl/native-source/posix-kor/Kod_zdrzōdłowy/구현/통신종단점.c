#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int 통신주소묶기(int 파일서술자, const struct sockaddr *Adresa, socklen_t 주소길이) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)Adresa, 주소길이, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *자료, size_t 바이트수, int Sztelōnki,
               const struct sockaddr *Adresa, socklen_t 주소길이) {
    int 요청[2] = {(int)Adresa, 주소길이};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)자료, 바이트수, Sztelōnki, (int)요청));
}
ssize_t 자료전문받기(int 파일서술자, void *자료, size_t 바이트수, int Sztelōnki,
                 struct sockaddr *Adresa, socklen_t *주소길이) {
    int 요청[2] = {(int)Adresa, (int)주소길이};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)자료, 바이트수, Sztelōnki, (int)요청));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *Adresa, socklen_t *주소길이) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)Adresa, (int)주소길이, 0, 0));
}
int 통신설정바꾸기(int 파일서술자, int 계층, int 설정이름, const void *Werta, socklen_t 값길이) {
    if (계층 != SOL_SOCKET || 설정이름 != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!Werta) { errno = EFAULT; return -1; }
    if (값길이 != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *czas = Werta;
    if (czas->tv_sec < 0 || czas->tv_sec > 2 || czas->tv_usec < 0 || czas->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int milisekundy = czas->tv_sec * 1000 + (czas->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, milisekundy, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t Werta) { return (Werta << 8) | (Werta >> 8); }
uint16_t 장치차례짧은수(uint16_t Werta) { return 망차례짧은수(Werta); }
uint32_t 망차례정수(uint32_t Werta) {
    return (Werta << 24) | ((Werta << 8) & 0xff0000U) | ((Werta >> 8) & 0xff00U) | (Werta >> 24);
}
uint32_t 장치차례정수(uint32_t Werta) { return 망차례정수(Werta); }
int 망주소해석하기(int 주소체계, const char *문자열, void *Adresa) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!문자열 || !Adresa) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int 칸 = 0; 칸 < 4; 칸++) {
        int Werta = 0, 자릿수 = 0;
        const char *시작 = 문자열;
        while (*문자열 >= '0' && *문자열 <= '9') {
            if (++자릿수 > 3) return 0;
            Werta = Werta * 10 + *문자열++ - '0';
        }
        if (!자릿수 || Werta > 255 || (자릿수 > 1 && *시작 == '0')) return 0;
        임시[칸] = Werta;
        if (칸 < 3) { if (*문자열++ != '.') return 0; }
        else if (*문자열) return 0;
    }
    for (int 칸 = 0; 칸 < 4; 칸++) ((unsigned char *)Adresa)[칸] = 임시[칸];
    return 1;
}
const char *망주소표기하기(int 주소체계, const void *Adresa, char *문자열, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!Adresa || !문자열) { errno = EFAULT; return 0; }
    const unsigned char *ličba = Adresa;
    char 임시[16]; unsigned int dugość = 0;
    for (int 칸 = 0; 칸 < 4; 칸++) {
        unsigned int Werta = ličba[칸];
        if (Werta >= 100) 임시[dugość++] = '0' + Werta / 100;
        if (Werta >= 10) 임시[dugość++] = '0' + Werta / 10 % 10;
        임시[dugość++] = '0' + Werta % 10;
        if (칸 < 3) 임시[dugość++] = '.';
    }
    임시[dugość++] = 0;
    if (용량 < dugość) { errno = ENOSPC; return 0; }
    for (unsigned int 칸 = 0; 칸 < dugość; 칸++) 문자열[칸] = 임시[칸];
    return 문자열;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return 통신종단점만들기(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *Adresa, socklen_t 주소길이) {
    return 통신주소묶기(파일서술자, Adresa, 주소길이);
}
ssize_t sendto(int 파일서술자, const void *자료, size_t 바이트수, int Sztelōnki,
               const struct sockaddr *Adresa, socklen_t 주소길이) {
    return 자료전문보내기(파일서술자, 자료, 바이트수, Sztelōnki, Adresa, 주소길이);
}
ssize_t recvfrom(int 파일서술자, void *자료, size_t 바이트수, int Sztelōnki,
                 struct sockaddr *Adresa, socklen_t *주소길이) {
    return 자료전문받기(파일서술자, 자료, 바이트수, Sztelōnki, Adresa, 주소길이);
}
int getsockname(int 파일서술자, struct sockaddr *Adresa, socklen_t *주소길이) {
    return 통신주소읽기(파일서술자, Adresa, 주소길이);
}
int setsockopt(int 파일서술자, int 계층, int 설정이름, const void *Werta, socklen_t 값길이) {
    return 통신설정바꾸기(파일서술자, 계층, 설정이름, Werta, 값길이);
}
int inet_pton(int 주소체계, const char *문자열, void *Adresa) {
    return 망주소해석하기(주소체계, 문자열, Adresa);
}
const char *inet_ntop(int 주소체계, const void *Adresa, char *문자열, socklen_t 용량) {
    return 망주소표기하기(주소체계, Adresa, 문자열, 용량);
}
uint16_t htons(uint16_t Werta) {
    return 망차례짧은수(Werta);
}
uint32_t htonl(uint32_t Werta) {
    return 망차례정수(Werta);
}
uint16_t ntohs(uint16_t Werta) {
    return 장치차례짧은수(Werta);
}
uint32_t ntohl(uint32_t Werta) {
    return 장치차례정수(Werta);
}
