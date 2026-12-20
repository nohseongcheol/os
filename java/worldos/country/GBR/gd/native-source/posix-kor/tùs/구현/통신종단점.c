#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_faid) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)ADDRESS, ADDRESS_faid, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *dàta, size_t baidht_COUNT, int roghainnean,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_faid) {
    int 요청[2] = {(int)ADDRESS, ADDRESS_faid};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)dàta, baidht_COUNT, roghainnean, (int)요청));
}
ssize_t 자료전문받기(int 파일서술자, void *dàta, size_t baidht_COUNT, int roghainnean,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_faid) {
    int 요청[2] = {(int)ADDRESS, (int)ADDRESS_faid};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)dàta, baidht_COUNT, roghainnean, (int)요청));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_faid) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)ADDRESS, (int)ADDRESS_faid, 0, 0));
}
int atharraich_lìonra_roghainnean(int 파일서술자, int breath_VALUE, int roghainnean_ainm, const void *VALUE, socklen_t VALUE_faid) {
    if (breath_VALUE != SOL_SOCKET || roghainnean_ainm != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!VALUE) { errno = EFAULT; return -1; }
    if (VALUE_faid != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *TIME_VALUE = VALUE;
    if (TIME_VALUE->tv_sec < 0 || TIME_VALUE->tv_sec > 2 || TIME_VALUE->tv_usec < 0 || TIME_VALUE->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int mhili_diog = TIME_VALUE->tv_sec * 1000 + (TIME_VALUE->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, mhili_diog, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t VALUE) { return (VALUE << 8) | (VALUE >> 8); }
uint16_t 장치차례짧은수(uint16_t VALUE) { return 망차례짧은수(VALUE); }
uint32_t lìonra_àireamh_shlàn(uint32_t VALUE) {
    return (VALUE << 24) | ((VALUE << 8) & 0xff0000U) | ((VALUE >> 8) & 0xff00U) | (VALUE >> 24);
}
uint32_t uidheam_òrdugh_àireamh_shlàn(uint32_t VALUE) { return lìonra_àireamh_shlàn(VALUE); }
int 망주소해석하기(int 주소체계, const char *sreang_VALUE, void *ADDRESS) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!sreang_VALUE || !ADDRESS) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int slot_cur_a_steach = 0; slot_cur_a_steach < 4; slot_cur_a_steach++) {
        int VALUE = 0, 자릿수 = 0;
        const char *ruith = sreang_VALUE;
        while (*sreang_VALUE >= '0' && *sreang_VALUE <= '9') {
            if (++자릿수 > 3) return 0;
            VALUE = VALUE * 10 + *sreang_VALUE++ - '0';
        }
        if (!자릿수 || VALUE > 255 || (자릿수 > 1 && *ruith == '0')) return 0;
        임시[slot_cur_a_steach] = VALUE;
        if (slot_cur_a_steach < 3) { if (*sreang_VALUE++ != '.') return 0; }
        else if (*sreang_VALUE) return 0;
    }
    for (int slot_cur_a_steach = 0; slot_cur_a_steach < 4; slot_cur_a_steach++) ((unsigned char *)ADDRESS)[slot_cur_a_steach] = 임시[slot_cur_a_steach];
    return 1;
}
const char *fòrmat_lìonra_ADDRESS(int 주소체계, const void *ADDRESS, char *sreang_VALUE, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!ADDRESS || !sreang_VALUE) { errno = EFAULT; return 0; }
    const unsigned char *수 = ADDRESS;
    char 임시[16]; unsigned int faid_VALUE = 0;
    for (int slot_cur_a_steach = 0; slot_cur_a_steach < 4; slot_cur_a_steach++) {
        unsigned int VALUE = 수[slot_cur_a_steach];
        if (VALUE >= 100) 임시[faid_VALUE++] = '0' + VALUE / 100;
        if (VALUE >= 10) 임시[faid_VALUE++] = '0' + VALUE / 10 % 10;
        임시[faid_VALUE++] = '0' + VALUE % 10;
        if (slot_cur_a_steach < 3) 임시[faid_VALUE++] = '.';
    }
    임시[faid_VALUE++] = 0;
    if (용량 < faid_VALUE) { errno = ENOSPC; return 0; }
    for (unsigned int slot_cur_a_steach = 0; slot_cur_a_steach < faid_VALUE; slot_cur_a_steach++) sreang_VALUE[slot_cur_a_steach] = 임시[slot_cur_a_steach];
    return sreang_VALUE;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return 통신종단점만들기(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_faid) {
    return BIND_ADDRESS(파일서술자, ADDRESS, ADDRESS_faid);
}
ssize_t sendto(int 파일서술자, const void *dàta, size_t baidht_COUNT, int roghainnean,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_faid) {
    return 자료전문보내기(파일서술자, dàta, baidht_COUNT, roghainnean, ADDRESS, ADDRESS_faid);
}
ssize_t recvfrom(int 파일서술자, void *dàta, size_t baidht_COUNT, int roghainnean,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_faid) {
    return 자료전문받기(파일서술자, dàta, baidht_COUNT, roghainnean, ADDRESS, ADDRESS_faid);
}
int getsockname(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_faid) {
    return 통신주소읽기(파일서술자, ADDRESS, ADDRESS_faid);
}
int setsockopt(int 파일서술자, int breath_VALUE, int roghainnean_ainm, const void *VALUE, socklen_t VALUE_faid) {
    return atharraich_lìonra_roghainnean(파일서술자, breath_VALUE, roghainnean_ainm, VALUE, VALUE_faid);
}
int inet_pton(int 주소체계, const char *sreang_VALUE, void *ADDRESS) {
    return 망주소해석하기(주소체계, sreang_VALUE, ADDRESS);
}
const char *inet_ntop(int 주소체계, const void *ADDRESS, char *sreang_VALUE, socklen_t 용량) {
    return fòrmat_lìonra_ADDRESS(주소체계, ADDRESS, sreang_VALUE, 용량);
}
uint16_t htons(uint16_t VALUE) {
    return 망차례짧은수(VALUE);
}
uint32_t htonl(uint32_t VALUE) {
    return lìonra_àireamh_shlàn(VALUE);
}
uint16_t ntohs(uint16_t VALUE) {
    return 장치차례짧은수(VALUE);
}
uint32_t ntohl(uint32_t VALUE) {
    return uidheam_òrdugh_àireamh_shlàn(VALUE);
}
