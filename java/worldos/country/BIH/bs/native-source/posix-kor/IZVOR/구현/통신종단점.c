#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int Create_završna_tačka(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int BIND_adresa(int 파일서술자, const struct sockaddr *adresa, socklen_t adresa_dužina) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)adresa, adresa_dužina, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *podaci, size_t bajt_COUNT, int Postavke,
               const struct sockaddr *adresa, socklen_t adresa_dužina) {
    int HTTP_zahtjev[2] = {(int)adresa, adresa_dužina};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)podaci, bajt_COUNT, Postavke, (int)HTTP_zahtjev));
}
ssize_t 자료전문받기(int 파일서술자, void *podaci, size_t bajt_COUNT, int Postavke,
                 struct sockaddr *adresa, socklen_t *adresa_dužina) {
    int HTTP_zahtjev[2] = {(int)adresa, (int)adresa_dužina};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)podaci, bajt_COUNT, Postavke, (int)HTTP_zahtjev));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *adresa, socklen_t *adresa_dužina) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)adresa, (int)adresa_dužina, 0, 0));
}
int promijeniti_Mreža_Postavke(int 파일서술자, int sloj_VALUE, int Postavke_naziv, const void *VALUE, socklen_t VALUE_dužina) {
    if (sloj_VALUE != SOL_SOCKET || Postavke_naziv != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!VALUE) { errno = EFAULT; return -1; }
    if (VALUE_dužina != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *TIME_VALUE = VALUE;
    if (TIME_VALUE->tv_sec < 0 || TIME_VALUE->tv_sec > 2 || TIME_VALUE->tv_usec < 0 || TIME_VALUE->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int milisekunda = TIME_VALUE->tv_sec * 1000 + (TIME_VALUE->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, milisekunda, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t VALUE) { return (VALUE << 8) | (VALUE >> 8); }
uint16_t 장치차례짧은수(uint16_t VALUE) { return 망차례짧은수(VALUE); }
uint32_t Mreža_cijeli_broj(uint32_t VALUE) {
    return (VALUE << 24) | ((VALUE << 8) & 0xff0000U) | ((VALUE >> 8) & 0xff00U) | (VALUE >> 24);
}
uint32_t uređaj_redoslijed_cijeli_broj(uint32_t VALUE) { return Mreža_cijeli_broj(VALUE); }
int raščlanjivati_Mreža_adresa(int 주소체계, const char *string_VALUE, void *adresa) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!string_VALUE || !adresa) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int prostor_za_unos_unos = 0; prostor_za_unos_unos < 4; prostor_za_unos_unos++) {
        int VALUE = 0, 자릿수 = 0;
        const char *Pokreni = string_VALUE;
        while (*string_VALUE >= '0' && *string_VALUE <= '9') {
            if (++자릿수 > 3) return 0;
            VALUE = VALUE * 10 + *string_VALUE++ - '0';
        }
        if (!자릿수 || VALUE > 255 || (자릿수 > 1 && *Pokreni == '0')) return 0;
        임시[prostor_za_unos_unos] = VALUE;
        if (prostor_za_unos_unos < 3) { if (*string_VALUE++ != '.') return 0; }
        else if (*string_VALUE) return 0;
    }
    for (int prostor_za_unos_unos = 0; prostor_za_unos_unos < 4; prostor_za_unos_unos++) ((unsigned char *)adresa)[prostor_za_unos_unos] = 임시[prostor_za_unos_unos];
    return 1;
}
const char *format_Mreža_adresa(int 주소체계, const void *adresa, char *string_VALUE, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!adresa || !string_VALUE) { errno = EFAULT; return 0; }
    const unsigned char *수 = adresa;
    char 임시[16]; unsigned int dužina_VALUE = 0;
    for (int prostor_za_unos_unos = 0; prostor_za_unos_unos < 4; prostor_za_unos_unos++) {
        unsigned int VALUE = 수[prostor_za_unos_unos];
        if (VALUE >= 100) 임시[dužina_VALUE++] = '0' + VALUE / 100;
        if (VALUE >= 10) 임시[dužina_VALUE++] = '0' + VALUE / 10 % 10;
        임시[dužina_VALUE++] = '0' + VALUE % 10;
        if (prostor_za_unos_unos < 3) 임시[dužina_VALUE++] = '.';
    }
    임시[dužina_VALUE++] = 0;
    if (용량 < dužina_VALUE) { errno = ENOSPC; return 0; }
    for (unsigned int prostor_za_unos_unos = 0; prostor_za_unos_unos < dužina_VALUE; prostor_za_unos_unos++) string_VALUE[prostor_za_unos_unos] = 임시[prostor_za_unos_unos];
    return string_VALUE;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return Create_završna_tačka(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *adresa, socklen_t adresa_dužina) {
    return BIND_adresa(파일서술자, adresa, adresa_dužina);
}
ssize_t sendto(int 파일서술자, const void *podaci, size_t bajt_COUNT, int Postavke,
               const struct sockaddr *adresa, socklen_t adresa_dužina) {
    return 자료전문보내기(파일서술자, podaci, bajt_COUNT, Postavke, adresa, adresa_dužina);
}
ssize_t recvfrom(int 파일서술자, void *podaci, size_t bajt_COUNT, int Postavke,
                 struct sockaddr *adresa, socklen_t *adresa_dužina) {
    return 자료전문받기(파일서술자, podaci, bajt_COUNT, Postavke, adresa, adresa_dužina);
}
int getsockname(int 파일서술자, struct sockaddr *adresa, socklen_t *adresa_dužina) {
    return 통신주소읽기(파일서술자, adresa, adresa_dužina);
}
int setsockopt(int 파일서술자, int sloj_VALUE, int Postavke_naziv, const void *VALUE, socklen_t VALUE_dužina) {
    return promijeniti_Mreža_Postavke(파일서술자, sloj_VALUE, Postavke_naziv, VALUE, VALUE_dužina);
}
int inet_pton(int 주소체계, const char *string_VALUE, void *adresa) {
    return raščlanjivati_Mreža_adresa(주소체계, string_VALUE, adresa);
}
const char *inet_ntop(int 주소체계, const void *adresa, char *string_VALUE, socklen_t 용량) {
    return format_Mreža_adresa(주소체계, adresa, string_VALUE, 용량);
}
uint16_t htons(uint16_t VALUE) {
    return 망차례짧은수(VALUE);
}
uint32_t htonl(uint32_t VALUE) {
    return Mreža_cijeli_broj(VALUE);
}
uint16_t ntohs(uint16_t VALUE) {
    return 장치차례짧은수(VALUE);
}
uint32_t ntohl(uint32_t VALUE) {
    return uređaj_redoslijed_cijeli_broj(VALUE);
}
