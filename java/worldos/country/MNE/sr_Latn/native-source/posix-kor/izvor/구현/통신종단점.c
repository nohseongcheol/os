#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int Create_učesnik(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int povezati_adresa(int 파일서술자, const struct sockaddr *adresa, socklen_t 주소길이) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)adresa, 주소길이, 0, 0));
}
ssize_t poslati_datagram_podaci(int 파일서술자, const void *podaci, size_t bajt_COUNT, int Postavke,
               const struct sockaddr *adresa, socklen_t 주소길이) {
    int zahtev[2] = {(int)adresa, 주소길이};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)podaci, bajt_COUNT, Postavke, (int)zahtev));
}
ssize_t primiti_datagram_podaci(int 파일서술자, void *podaci, size_t bajt_COUNT, int Postavke,
                 struct sockaddr *adresa, socklen_t *주소길이) {
    int zahtev[2] = {(int)adresa, (int)주소길이};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)podaci, bajt_COUNT, Postavke, (int)zahtev));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *adresa, socklen_t *주소길이) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)adresa, (int)주소길이, 0, 0));
}
int promeniti_Mreža_Postavke(int 파일서술자, int sloj_VALUE, int Postavke_ime, const void *VALUE, socklen_t 값길이) {
    if (sloj_VALUE != SOL_SOCKET || Postavke_ime != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!VALUE) { errno = EFAULT; return -1; }
    if (값길이 != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *TIME_VALUE = VALUE;
    if (TIME_VALUE->tv_sec < 0 || TIME_VALUE->tv_sec > 2 || TIME_VALUE->tv_usec < 0 || TIME_VALUE->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int milisekunda = TIME_VALUE->tv_sec * 1000 + (TIME_VALUE->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, milisekunda, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t VALUE) { return (VALUE << 8) | (VALUE >> 8); }
uint16_t 장치차례짧은수(uint16_t VALUE) { return 망차례짧은수(VALUE); }
uint32_t Mreža_ceo_broj(uint32_t VALUE) {
    return (VALUE << 24) | ((VALUE << 8) & 0xff0000U) | ((VALUE >> 8) & 0xff00U) | (VALUE >> 24);
}
uint32_t uređaj_poručiti_ceo_broj(uint32_t VALUE) { return Mreža_ceo_broj(VALUE); }
int raščlaniti_ID_mreže(int 주소체계, const char *niska_VALUE, void *adresa) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!niska_VALUE || !adresa) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int 칸 = 0; 칸 < 4; 칸++) {
        int VALUE = 0, 자릿수 = 0;
        const char *koristiti = niska_VALUE;
        while (*niska_VALUE >= '0' && *niska_VALUE <= '9') {
            if (++자릿수 > 3) return 0;
            VALUE = VALUE * 10 + *niska_VALUE++ - '0';
        }
        if (!자릿수 || VALUE > 255 || (자릿수 > 1 && *koristiti == '0')) return 0;
        임시[칸] = VALUE;
        if (칸 < 3) { if (*niska_VALUE++ != '.') return 0; }
        else if (*niska_VALUE) return 0;
    }
    for (int 칸 = 0; 칸 < 4; 칸++) ((unsigned char *)adresa)[칸] = 임시[칸];
    return 1;
}
const char *format_ID_mreže(int 주소체계, const void *adresa, char *niska_VALUE, socklen_t kapacitet_VALUE) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!adresa || !niska_VALUE) { errno = EFAULT; return 0; }
    const unsigned char *수 = adresa;
    char 임시[16]; unsigned int 길이 = 0;
    for (int 칸 = 0; 칸 < 4; 칸++) {
        unsigned int VALUE = 수[칸];
        if (VALUE >= 100) 임시[길이++] = '0' + VALUE / 100;
        if (VALUE >= 10) 임시[길이++] = '0' + VALUE / 10 % 10;
        임시[길이++] = '0' + VALUE % 10;
        if (칸 < 3) 임시[길이++] = '.';
    }
    임시[길이++] = 0;
    if (kapacitet_VALUE < 길이) { errno = ENOSPC; return 0; }
    for (unsigned int 칸 = 0; 칸 < 길이; 칸++) niska_VALUE[칸] = 임시[칸];
    return niska_VALUE;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return Create_učesnik(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *adresa, socklen_t 주소길이) {
    return povezati_adresa(파일서술자, adresa, 주소길이);
}
ssize_t sendto(int 파일서술자, const void *podaci, size_t bajt_COUNT, int Postavke,
               const struct sockaddr *adresa, socklen_t 주소길이) {
    return poslati_datagram_podaci(파일서술자, podaci, bajt_COUNT, Postavke, adresa, 주소길이);
}
ssize_t recvfrom(int 파일서술자, void *podaci, size_t bajt_COUNT, int Postavke,
                 struct sockaddr *adresa, socklen_t *주소길이) {
    return primiti_datagram_podaci(파일서술자, podaci, bajt_COUNT, Postavke, adresa, 주소길이);
}
int getsockname(int 파일서술자, struct sockaddr *adresa, socklen_t *주소길이) {
    return 통신주소읽기(파일서술자, adresa, 주소길이);
}
int setsockopt(int 파일서술자, int sloj_VALUE, int Postavke_ime, const void *VALUE, socklen_t 값길이) {
    return promeniti_Mreža_Postavke(파일서술자, sloj_VALUE, Postavke_ime, VALUE, 값길이);
}
int inet_pton(int 주소체계, const char *niska_VALUE, void *adresa) {
    return raščlaniti_ID_mreže(주소체계, niska_VALUE, adresa);
}
const char *inet_ntop(int 주소체계, const void *adresa, char *niska_VALUE, socklen_t kapacitet_VALUE) {
    return format_ID_mreže(주소체계, adresa, niska_VALUE, kapacitet_VALUE);
}
uint16_t htons(uint16_t VALUE) {
    return 망차례짧은수(VALUE);
}
uint32_t htonl(uint32_t VALUE) {
    return Mreža_ceo_broj(VALUE);
}
uint16_t ntohs(uint16_t VALUE) {
    return 장치차례짧은수(VALUE);
}
uint32_t ntohl(uint32_t VALUE) {
    return uređaj_poručiti_ceo_broj(VALUE);
}
