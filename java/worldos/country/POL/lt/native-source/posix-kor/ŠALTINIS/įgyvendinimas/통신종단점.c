#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int kurti_dalyvis(int 주소체계, int 통신종류, int atvejis_numeris) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, atvejis_numeris, 0, 0));
}
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t 주소길이) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)ADDRESS, 주소길이, 0, 0));
}
ssize_t siųsti_paketų_kelio_schema_duomenys(int 파일서술자, const void *duomenys, size_t baitas_COUNT, int Nustatymai,
               const struct sockaddr *ADDRESS, socklen_t 주소길이) {
    int užklausa[2] = {(int)ADDRESS, 주소길이};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)duomenys, baitas_COUNT, Nustatymai, (int)užklausa));
}
ssize_t gauti_paketų_kelio_schema_duomenys(int 파일서술자, void *duomenys, size_t baitas_COUNT, int Nustatymai,
                 struct sockaddr *ADDRESS, socklen_t *주소길이) {
    int užklausa[2] = {(int)ADDRESS, (int)주소길이};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)duomenys, baitas_COUNT, Nustatymai, (int)užklausa));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *주소길이) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)ADDRESS, (int)주소길이, 0, 0));
}
int keisti_tinklas_Parametrai(int 파일서술자, int sluoksnis_VALUE, int Parametrai_pavadinimas, const void *VALUE, socklen_t 값길이) {
    if (sluoksnis_VALUE != SOL_SOCKET || Parametrai_pavadinimas != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!VALUE) { errno = EFAULT; return -1; }
    if (값길이 != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *TIME_VALUE = VALUE;
    if (TIME_VALUE->tv_sec < 0 || TIME_VALUE->tv_sec > 2 || TIME_VALUE->tv_usec < 0 || TIME_VALUE->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int milisekundė = TIME_VALUE->tv_sec * 1000 + (TIME_VALUE->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, milisekundė, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t VALUE) { return (VALUE << 8) | (VALUE >> 8); }
uint16_t 장치차례짧은수(uint16_t VALUE) { return 망차례짧은수(VALUE); }
uint32_t tinklas_sveikasis_skaičius(uint32_t VALUE) {
    return (VALUE << 24) | ((VALUE << 8) & 0xff0000U) | ((VALUE >> 8) & 0xff00U) | (VALUE >> 24);
}
uint32_t įrenginys_tvarka_sveikasis_skaičius(uint32_t VALUE) { return tinklas_sveikasis_skaičius(VALUE); }
int analizuoti_sintaksę_tinklo_identifikatorius(int 주소체계, const char *eilutė_VALUE, void *ADDRESS) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!eilutė_VALUE || !ADDRESS) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int 칸 = 0; 칸 < 4; 칸++) {
        int VALUE = 0, 자릿수 = 0;
        const char *Paleisti = eilutė_VALUE;
        while (*eilutė_VALUE >= '0' && *eilutė_VALUE <= '9') {
            if (++자릿수 > 3) return 0;
            VALUE = VALUE * 10 + *eilutė_VALUE++ - '0';
        }
        if (!자릿수 || VALUE > 255 || (자릿수 > 1 && *Paleisti == '0')) return 0;
        임시[칸] = VALUE;
        if (칸 < 3) { if (*eilutė_VALUE++ != '.') return 0; }
        else if (*eilutė_VALUE) return 0;
    }
    for (int 칸 = 0; 칸 < 4; 칸++) ((unsigned char *)ADDRESS)[칸] = 임시[칸];
    return 1;
}
const char *formatas_tinklo_identifikatorius(int 주소체계, const void *ADDRESS, char *eilutė_VALUE, socklen_t pajėgumas_VALUE) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!ADDRESS || !eilutė_VALUE) { errno = EFAULT; return 0; }
    const unsigned char *numeris = ADDRESS;
    char 임시[16]; unsigned int ilgis = 0;
    for (int 칸 = 0; 칸 < 4; 칸++) {
        unsigned int VALUE = numeris[칸];
        if (VALUE >= 100) 임시[ilgis++] = '0' + VALUE / 100;
        if (VALUE >= 10) 임시[ilgis++] = '0' + VALUE / 10 % 10;
        임시[ilgis++] = '0' + VALUE % 10;
        if (칸 < 3) 임시[ilgis++] = '.';
    }
    임시[ilgis++] = 0;
    if (pajėgumas_VALUE < ilgis) { errno = ENOSPC; return 0; }
    for (unsigned int 칸 = 0; 칸 < ilgis; 칸++) eilutė_VALUE[칸] = 임시[칸];
    return eilutė_VALUE;
}

int socket(int 주소체계, int 통신종류, int atvejis_numeris) {
    return kurti_dalyvis(주소체계, 통신종류, atvejis_numeris);
}
int bind(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t 주소길이) {
    return BIND_ADDRESS(파일서술자, ADDRESS, 주소길이);
}
ssize_t sendto(int 파일서술자, const void *duomenys, size_t baitas_COUNT, int Nustatymai,
               const struct sockaddr *ADDRESS, socklen_t 주소길이) {
    return siųsti_paketų_kelio_schema_duomenys(파일서술자, duomenys, baitas_COUNT, Nustatymai, ADDRESS, 주소길이);
}
ssize_t recvfrom(int 파일서술자, void *duomenys, size_t baitas_COUNT, int Nustatymai,
                 struct sockaddr *ADDRESS, socklen_t *주소길이) {
    return gauti_paketų_kelio_schema_duomenys(파일서술자, duomenys, baitas_COUNT, Nustatymai, ADDRESS, 주소길이);
}
int getsockname(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *주소길이) {
    return 통신주소읽기(파일서술자, ADDRESS, 주소길이);
}
int setsockopt(int 파일서술자, int sluoksnis_VALUE, int Parametrai_pavadinimas, const void *VALUE, socklen_t 값길이) {
    return keisti_tinklas_Parametrai(파일서술자, sluoksnis_VALUE, Parametrai_pavadinimas, VALUE, 값길이);
}
int inet_pton(int 주소체계, const char *eilutė_VALUE, void *ADDRESS) {
    return analizuoti_sintaksę_tinklo_identifikatorius(주소체계, eilutė_VALUE, ADDRESS);
}
const char *inet_ntop(int 주소체계, const void *ADDRESS, char *eilutė_VALUE, socklen_t pajėgumas_VALUE) {
    return formatas_tinklo_identifikatorius(주소체계, ADDRESS, eilutė_VALUE, pajėgumas_VALUE);
}
uint16_t htons(uint16_t VALUE) {
    return 망차례짧은수(VALUE);
}
uint32_t htonl(uint32_t VALUE) {
    return tinklas_sveikasis_skaičius(VALUE);
}
uint16_t ntohs(uint16_t VALUE) {
    return 장치차례짧은수(VALUE);
}
uint32_t ntohl(uint32_t VALUE) {
    return įrenginys_tvarka_sveikasis_skaičius(VALUE);
}
