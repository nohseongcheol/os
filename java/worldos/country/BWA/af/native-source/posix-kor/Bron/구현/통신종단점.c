#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int BIND_adres(int 파일서술자, const struct sockaddr *adres, socklen_t adres_lengte) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)adres, adres_lengte, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t greep_COUNT, int Instellings,
               const struct sockaddr *adres, socklen_t adres_lengte) {
    int 요청[2] = {(int)adres, adres_lengte};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)data, greep_COUNT, Instellings, (int)요청));
}
ssize_t 자료전문받기(int 파일서술자, void *data, size_t greep_COUNT, int Instellings,
                 struct sockaddr *adres, socklen_t *adres_lengte) {
    int 요청[2] = {(int)adres, (int)adres_lengte};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)data, greep_COUNT, Instellings, (int)요청));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *adres, socklen_t *adres_lengte) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)adres, (int)adres_lengte, 0, 0));
}
int verander_Netwerk_Instellings(int 파일서술자, int laag_VALUE, int Instellings_naam, const void *VALUE, socklen_t VALUE_lengte) {
    if (laag_VALUE != SOL_SOCKET || Instellings_naam != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!VALUE) { errno = EFAULT; return -1; }
    if (VALUE_lengte != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *tyd_VALUE = VALUE;
    if (tyd_VALUE->tv_sec < 0 || tyd_VALUE->tv_sec > 2 || tyd_VALUE->tv_usec < 0 || tyd_VALUE->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int millisekonde = tyd_VALUE->tv_sec * 1000 + (tyd_VALUE->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, millisekonde, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t VALUE) { return (VALUE << 8) | (VALUE >> 8); }
uint16_t 장치차례짧은수(uint16_t VALUE) { return 망차례짧은수(VALUE); }
uint32_t Netwerk_heelgetal(uint32_t VALUE) {
    return (VALUE << 24) | ((VALUE << 8) & 0xff0000U) | ((VALUE >> 8) & 0xff00U) | (VALUE >> 24);
}
uint32_t mobiel_volgorde_heelgetal(uint32_t VALUE) { return Netwerk_heelgetal(VALUE); }
int ontleed_Netwerk_adres(int 주소체계, const char *string_VALUE, void *adres) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!string_VALUE || !adres) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int gleuf_inskrywing = 0; gleuf_inskrywing < 4; gleuf_inskrywing++) {
        int VALUE = 0, 자릿수 = 0;
        const char *Loop = string_VALUE;
        while (*string_VALUE >= '0' && *string_VALUE <= '9') {
            if (++자릿수 > 3) return 0;
            VALUE = VALUE * 10 + *string_VALUE++ - '0';
        }
        if (!자릿수 || VALUE > 255 || (자릿수 > 1 && *Loop == '0')) return 0;
        임시[gleuf_inskrywing] = VALUE;
        if (gleuf_inskrywing < 3) { if (*string_VALUE++ != '.') return 0; }
        else if (*string_VALUE) return 0;
    }
    for (int gleuf_inskrywing = 0; gleuf_inskrywing < 4; gleuf_inskrywing++) ((unsigned char *)adres)[gleuf_inskrywing] = 임시[gleuf_inskrywing];
    return 1;
}
const char *formaat_Netwerk_adres(int 주소체계, const void *adres, char *string_VALUE, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!adres || !string_VALUE) { errno = EFAULT; return 0; }
    const unsigned char *aantal = adres;
    char 임시[16]; unsigned int lengte_VALUE = 0;
    for (int gleuf_inskrywing = 0; gleuf_inskrywing < 4; gleuf_inskrywing++) {
        unsigned int VALUE = aantal[gleuf_inskrywing];
        if (VALUE >= 100) 임시[lengte_VALUE++] = '0' + VALUE / 100;
        if (VALUE >= 10) 임시[lengte_VALUE++] = '0' + VALUE / 10 % 10;
        임시[lengte_VALUE++] = '0' + VALUE % 10;
        if (gleuf_inskrywing < 3) 임시[lengte_VALUE++] = '.';
    }
    임시[lengte_VALUE++] = 0;
    if (용량 < lengte_VALUE) { errno = ENOSPC; return 0; }
    for (unsigned int gleuf_inskrywing = 0; gleuf_inskrywing < lengte_VALUE; gleuf_inskrywing++) string_VALUE[gleuf_inskrywing] = 임시[gleuf_inskrywing];
    return string_VALUE;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return 통신종단점만들기(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *adres, socklen_t adres_lengte) {
    return BIND_adres(파일서술자, adres, adres_lengte);
}
ssize_t sendto(int 파일서술자, const void *data, size_t greep_COUNT, int Instellings,
               const struct sockaddr *adres, socklen_t adres_lengte) {
    return 자료전문보내기(파일서술자, data, greep_COUNT, Instellings, adres, adres_lengte);
}
ssize_t recvfrom(int 파일서술자, void *data, size_t greep_COUNT, int Instellings,
                 struct sockaddr *adres, socklen_t *adres_lengte) {
    return 자료전문받기(파일서술자, data, greep_COUNT, Instellings, adres, adres_lengte);
}
int getsockname(int 파일서술자, struct sockaddr *adres, socklen_t *adres_lengte) {
    return 통신주소읽기(파일서술자, adres, adres_lengte);
}
int setsockopt(int 파일서술자, int laag_VALUE, int Instellings_naam, const void *VALUE, socklen_t VALUE_lengte) {
    return verander_Netwerk_Instellings(파일서술자, laag_VALUE, Instellings_naam, VALUE, VALUE_lengte);
}
int inet_pton(int 주소체계, const char *string_VALUE, void *adres) {
    return ontleed_Netwerk_adres(주소체계, string_VALUE, adres);
}
const char *inet_ntop(int 주소체계, const void *adres, char *string_VALUE, socklen_t 용량) {
    return formaat_Netwerk_adres(주소체계, adres, string_VALUE, 용량);
}
uint16_t htons(uint16_t VALUE) {
    return 망차례짧은수(VALUE);
}
uint32_t htonl(uint32_t VALUE) {
    return Netwerk_heelgetal(VALUE);
}
uint16_t ntohs(uint16_t VALUE) {
    return 장치차례짧은수(VALUE);
}
uint32_t ntohl(uint32_t VALUE) {
    return mobiel_volgorde_heelgetal(VALUE);
}
