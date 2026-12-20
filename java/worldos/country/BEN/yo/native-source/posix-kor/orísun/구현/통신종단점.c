#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int BIND_àdírẹ́ẹ̀sì(int 파일서술자, const struct sockaddr *àdírẹ́ẹ̀sì, socklen_t àdírẹ́ẹ̀sì_gígùn) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)àdírẹ́ẹ̀sì, àdírẹ́ẹ̀sì_gígùn, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *détà, size_t 바이트수, int Àwọn_ààtò,
               const struct sockaddr *àdírẹ́ẹ̀sì, socklen_t àdírẹ́ẹ̀sì_gígùn) {
    int 요청[2] = {(int)àdírẹ́ẹ̀sì, àdírẹ́ẹ̀sì_gígùn};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)détà, 바이트수, Àwọn_ààtò, (int)요청));
}
ssize_t 자료전문받기(int 파일서술자, void *détà, size_t 바이트수, int Àwọn_ààtò,
                 struct sockaddr *àdírẹ́ẹ̀sì, socklen_t *àdírẹ́ẹ̀sì_gígùn) {
    int 요청[2] = {(int)àdírẹ́ẹ̀sì, (int)àdírẹ́ẹ̀sì_gígùn};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)détà, 바이트수, Àwọn_ààtò, (int)요청));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *àdírẹ́ẹ̀sì, socklen_t *àdírẹ́ẹ̀sì_gígùn) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)àdírẹ́ẹ̀sì, (int)àdírẹ́ẹ̀sì_gígùn, 0, 0));
}
int ṣàyípadà_Alásopọ̀_Àwọn_ààtò(int 파일서술자, int ìpele_iye, int Àwọn_ààtò_orúkọ, const void *iye, socklen_t iye_gígùn) {
    if (ìpele_iye != SOL_SOCKET || Àwọn_ààtò_orúkọ != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!iye) { errno = EFAULT; return -1; }
    if (iye_gígùn != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *ìgbà = iye;
    if (ìgbà->tv_sec < 0 || ìgbà->tv_sec > 2 || ìgbà->tv_usec < 0 || ìgbà->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int 밀리초 = ìgbà->tv_sec * 1000 + (ìgbà->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, 밀리초, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t iye) { return (iye << 8) | (iye >> 8); }
uint16_t 장치차례짧은수(uint16_t iye) { return 망차례짧은수(iye); }
uint32_t Alásopọ̀_nọ́ńbà_odindi(uint32_t iye) {
    return (iye << 24) | ((iye << 8) & 0xff0000U) | ((iye >> 8) & 0xff00U) | (iye >> 24);
}
uint32_t ohun_èlò_ìtodátà_nọ́ńbà_odindi(uint32_t iye) { return Alásopọ̀_nọ́ńbà_odindi(iye); }
int ìpínsíwẹ́wẹ́_Alásopọ̀_àdírẹ́ẹ̀sì(int 주소체계, const char *fọ́nrán_iye, void *àdírẹ́ẹ̀sì) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!fọ́nrán_iye || !àdírẹ́ẹ̀sì) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int ààyè_ìfàyọkàsí_ìgbéwọlé = 0; ààyè_ìfàyọkàsí_ìgbéwọlé < 4; ààyè_ìfàyọkàsí_ìgbéwọlé++) {
        int iye = 0, 자릿수 = 0;
        const char *Rọ́ọ̀nù = fọ́nrán_iye;
        while (*fọ́nrán_iye >= '0' && *fọ́nrán_iye <= '9') {
            if (++자릿수 > 3) return 0;
            iye = iye * 10 + *fọ́nrán_iye++ - '0';
        }
        if (!자릿수 || iye > 255 || (자릿수 > 1 && *Rọ́ọ̀nù == '0')) return 0;
        임시[ààyè_ìfàyọkàsí_ìgbéwọlé] = iye;
        if (ààyè_ìfàyọkàsí_ìgbéwọlé < 3) { if (*fọ́nrán_iye++ != '.') return 0; }
        else if (*fọ́nrán_iye) return 0;
    }
    for (int ààyè_ìfàyọkàsí_ìgbéwọlé = 0; ààyè_ìfàyọkàsí_ìgbéwọlé < 4; ààyè_ìfàyọkàsí_ìgbéwọlé++) ((unsigned char *)àdírẹ́ẹ̀sì)[ààyè_ìfàyọkàsí_ìgbéwọlé] = 임시[ààyè_ìfàyọkàsí_ìgbéwọlé];
    return 1;
}
const char *ìgúnrégé_Alásopọ̀_àdírẹ́ẹ̀sì(int 주소체계, const void *àdírẹ́ẹ̀sì, char *fọ́nrán_iye, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!àdírẹ́ẹ̀sì || !fọ́nrán_iye) { errno = EFAULT; return 0; }
    const unsigned char *수 = àdírẹ́ẹ̀sì;
    char 임시[16]; unsigned int gígùn_iye = 0;
    for (int ààyè_ìfàyọkàsí_ìgbéwọlé = 0; ààyè_ìfàyọkàsí_ìgbéwọlé < 4; ààyè_ìfàyọkàsí_ìgbéwọlé++) {
        unsigned int iye = 수[ààyè_ìfàyọkàsí_ìgbéwọlé];
        if (iye >= 100) 임시[gígùn_iye++] = '0' + iye / 100;
        if (iye >= 10) 임시[gígùn_iye++] = '0' + iye / 10 % 10;
        임시[gígùn_iye++] = '0' + iye % 10;
        if (ààyè_ìfàyọkàsí_ìgbéwọlé < 3) 임시[gígùn_iye++] = '.';
    }
    임시[gígùn_iye++] = 0;
    if (용량 < gígùn_iye) { errno = ENOSPC; return 0; }
    for (unsigned int ààyè_ìfàyọkàsí_ìgbéwọlé = 0; ààyè_ìfàyọkàsí_ìgbéwọlé < gígùn_iye; ààyè_ìfàyọkàsí_ìgbéwọlé++) fọ́nrán_iye[ààyè_ìfàyọkàsí_ìgbéwọlé] = 임시[ààyè_ìfàyọkàsí_ìgbéwọlé];
    return fọ́nrán_iye;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return 통신종단점만들기(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *àdírẹ́ẹ̀sì, socklen_t àdírẹ́ẹ̀sì_gígùn) {
    return BIND_àdírẹ́ẹ̀sì(파일서술자, àdírẹ́ẹ̀sì, àdírẹ́ẹ̀sì_gígùn);
}
ssize_t sendto(int 파일서술자, const void *détà, size_t 바이트수, int Àwọn_ààtò,
               const struct sockaddr *àdírẹ́ẹ̀sì, socklen_t àdírẹ́ẹ̀sì_gígùn) {
    return 자료전문보내기(파일서술자, détà, 바이트수, Àwọn_ààtò, àdírẹ́ẹ̀sì, àdírẹ́ẹ̀sì_gígùn);
}
ssize_t recvfrom(int 파일서술자, void *détà, size_t 바이트수, int Àwọn_ààtò,
                 struct sockaddr *àdírẹ́ẹ̀sì, socklen_t *àdírẹ́ẹ̀sì_gígùn) {
    return 자료전문받기(파일서술자, détà, 바이트수, Àwọn_ààtò, àdírẹ́ẹ̀sì, àdírẹ́ẹ̀sì_gígùn);
}
int getsockname(int 파일서술자, struct sockaddr *àdírẹ́ẹ̀sì, socklen_t *àdírẹ́ẹ̀sì_gígùn) {
    return 통신주소읽기(파일서술자, àdírẹ́ẹ̀sì, àdírẹ́ẹ̀sì_gígùn);
}
int setsockopt(int 파일서술자, int ìpele_iye, int Àwọn_ààtò_orúkọ, const void *iye, socklen_t iye_gígùn) {
    return ṣàyípadà_Alásopọ̀_Àwọn_ààtò(파일서술자, ìpele_iye, Àwọn_ààtò_orúkọ, iye, iye_gígùn);
}
int inet_pton(int 주소체계, const char *fọ́nrán_iye, void *àdírẹ́ẹ̀sì) {
    return ìpínsíwẹ́wẹ́_Alásopọ̀_àdírẹ́ẹ̀sì(주소체계, fọ́nrán_iye, àdírẹ́ẹ̀sì);
}
const char *inet_ntop(int 주소체계, const void *àdírẹ́ẹ̀sì, char *fọ́nrán_iye, socklen_t 용량) {
    return ìgúnrégé_Alásopọ̀_àdírẹ́ẹ̀sì(주소체계, àdírẹ́ẹ̀sì, fọ́nrán_iye, 용량);
}
uint16_t htons(uint16_t iye) {
    return 망차례짧은수(iye);
}
uint32_t htonl(uint32_t iye) {
    return Alásopọ̀_nọ́ńbà_odindi(iye);
}
uint16_t ntohs(uint16_t iye) {
    return 장치차례짧은수(iye);
}
uint32_t ntohl(uint32_t iye) {
    return ohun_èlò_ìtodátà_nọ́ńbà_odindi(iye);
}
