#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_tul) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)ADDRESS, ADDRESS_tul, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t byte_COUNT, int Settings,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_tul) {
    int 요청[2] = {(int)ADDRESS, ADDRESS_tul};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)data, byte_COUNT, Settings, (int)요청));
}
ssize_t 자료전문받기(int 파일서술자, void *data, size_t byte_COUNT, int Settings,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_tul) {
    int 요청[2] = {(int)ADDRESS, (int)ADDRESS_tul};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)data, byte_COUNT, Settings, (int)요청));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_tul) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)ADDRESS, (int)ADDRESS_tul, 0, 0));
}
int bidel_netwerk_Settings(int 파일서술자, int saff_VALUE, int Settings_isem, const void *VALUE, socklen_t VALUE_tul) {
    if (saff_VALUE != SOL_SOCKET || Settings_isem != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!VALUE) { errno = EFAULT; return -1; }
    if (VALUE_tul != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *TIME_VALUE = VALUE;
    if (TIME_VALUE->tv_sec < 0 || TIME_VALUE->tv_sec > 2 || TIME_VALUE->tv_usec < 0 || TIME_VALUE->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int millisekonda = TIME_VALUE->tv_sec * 1000 + (TIME_VALUE->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, millisekonda, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t VALUE) { return (VALUE << 8) | (VALUE >> 8); }
uint16_t 장치차례짧은수(uint16_t VALUE) { return 망차례짧은수(VALUE); }
uint32_t netwerk_numru_sħiħ(uint32_t VALUE) {
    return (VALUE << 24) | ((VALUE << 8) & 0xff0000U) | ((VALUE >> 8) & 0xff00U) | (VALUE >> 24);
}
uint32_t mowbajl_ordni_numru_sħiħ(uint32_t VALUE) { return netwerk_numru_sħiħ(VALUE); }
int analizza_netwerk_ADDRESS(int 주소체계, const char *string_VALUE, void *ADDRESS) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!string_VALUE || !ADDRESS) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int slott_entrata = 0; slott_entrata < 4; slott_entrata++) {
        int VALUE = 0, 자릿수 = 0;
        const char *serje = string_VALUE;
        while (*string_VALUE >= '0' && *string_VALUE <= '9') {
            if (++자릿수 > 3) return 0;
            VALUE = VALUE * 10 + *string_VALUE++ - '0';
        }
        if (!자릿수 || VALUE > 255 || (자릿수 > 1 && *serje == '0')) return 0;
        임시[slott_entrata] = VALUE;
        if (slott_entrata < 3) { if (*string_VALUE++ != '.') return 0; }
        else if (*string_VALUE) return 0;
    }
    for (int slott_entrata = 0; slott_entrata < 4; slott_entrata++) ((unsigned char *)ADDRESS)[slott_entrata] = 임시[slott_entrata];
    return 1;
}
const char *format_netwerk_ADDRESS(int 주소체계, const void *ADDRESS, char *string_VALUE, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!ADDRESS || !string_VALUE) { errno = EFAULT; return 0; }
    const unsigned char *수 = ADDRESS;
    char 임시[16]; unsigned int tul_VALUE = 0;
    for (int slott_entrata = 0; slott_entrata < 4; slott_entrata++) {
        unsigned int VALUE = 수[slott_entrata];
        if (VALUE >= 100) 임시[tul_VALUE++] = '0' + VALUE / 100;
        if (VALUE >= 10) 임시[tul_VALUE++] = '0' + VALUE / 10 % 10;
        임시[tul_VALUE++] = '0' + VALUE % 10;
        if (slott_entrata < 3) 임시[tul_VALUE++] = '.';
    }
    임시[tul_VALUE++] = 0;
    if (용량 < tul_VALUE) { errno = ENOSPC; return 0; }
    for (unsigned int slott_entrata = 0; slott_entrata < tul_VALUE; slott_entrata++) string_VALUE[slott_entrata] = 임시[slott_entrata];
    return string_VALUE;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return 통신종단점만들기(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_tul) {
    return BIND_ADDRESS(파일서술자, ADDRESS, ADDRESS_tul);
}
ssize_t sendto(int 파일서술자, const void *data, size_t byte_COUNT, int Settings,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_tul) {
    return 자료전문보내기(파일서술자, data, byte_COUNT, Settings, ADDRESS, ADDRESS_tul);
}
ssize_t recvfrom(int 파일서술자, void *data, size_t byte_COUNT, int Settings,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_tul) {
    return 자료전문받기(파일서술자, data, byte_COUNT, Settings, ADDRESS, ADDRESS_tul);
}
int getsockname(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_tul) {
    return 통신주소읽기(파일서술자, ADDRESS, ADDRESS_tul);
}
int setsockopt(int 파일서술자, int saff_VALUE, int Settings_isem, const void *VALUE, socklen_t VALUE_tul) {
    return bidel_netwerk_Settings(파일서술자, saff_VALUE, Settings_isem, VALUE, VALUE_tul);
}
int inet_pton(int 주소체계, const char *string_VALUE, void *ADDRESS) {
    return analizza_netwerk_ADDRESS(주소체계, string_VALUE, ADDRESS);
}
const char *inet_ntop(int 주소체계, const void *ADDRESS, char *string_VALUE, socklen_t 용량) {
    return format_netwerk_ADDRESS(주소체계, ADDRESS, string_VALUE, 용량);
}
uint16_t htons(uint16_t VALUE) {
    return 망차례짧은수(VALUE);
}
uint32_t htonl(uint32_t VALUE) {
    return netwerk_numru_sħiħ(VALUE);
}
uint16_t ntohs(uint16_t VALUE) {
    return 장치차례짧은수(VALUE);
}
uint32_t ntohl(uint32_t VALUE) {
    return mowbajl_ordni_numru_sħiħ(VALUE);
}
