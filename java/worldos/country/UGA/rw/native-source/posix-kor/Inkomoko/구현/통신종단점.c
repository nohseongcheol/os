#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int BIND_aderesi(int 파일서술자, const struct sockaddr *aderesi, socklen_t aderesi_uburebure) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)aderesi, aderesi_uburebure, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *amakurushingiro, size_t 바이트수, int Amagenamiterere,
               const struct sockaddr *aderesi, socklen_t aderesi_uburebure) {
    int 요청[2] = {(int)aderesi, aderesi_uburebure};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)amakurushingiro, 바이트수, Amagenamiterere, (int)요청));
}
ssize_t 자료전문받기(int 파일서술자, void *amakurushingiro, size_t 바이트수, int Amagenamiterere,
                 struct sockaddr *aderesi, socklen_t *aderesi_uburebure) {
    int 요청[2] = {(int)aderesi, (int)aderesi_uburebure};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)amakurushingiro, 바이트수, Amagenamiterere, (int)요청));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *aderesi, socklen_t *aderesi_uburebure) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)aderesi, (int)aderesi_uburebure, 0, 0));
}
int guhindura_Urusobemiyoboro_Amagenamiterere(int 파일서술자, int akugara_agaciro, int Amagenamiterere_izina, const void *agaciro, socklen_t agaciro_uburebure) {
    if (akugara_agaciro != SOL_SOCKET || Amagenamiterere_izina != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!agaciro) { errno = EFAULT; return -1; }
    if (agaciro_uburebure != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *igihe = agaciro;
    if (igihe->tv_sec < 0 || igihe->tv_sec > 2 || igihe->tv_usec < 0 || igihe->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int milisegonda = igihe->tv_sec * 1000 + (igihe->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, milisegonda, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t agaciro) { return (agaciro << 8) | (agaciro >> 8); }
uint16_t 장치차례짧은수(uint16_t agaciro) { return 망차례짧은수(agaciro); }
uint32_t Urusobemiyoboro_umubare_wuzuye(uint32_t agaciro) {
    return (agaciro << 24) | ((agaciro << 8) & 0xff0000U) | ((agaciro >> 8) & 0xff00U) | (agaciro >> 24);
}
uint32_t igendanwa_umujyo_umubare_wuzuye(uint32_t agaciro) { return Urusobemiyoboro_umubare_wuzuye(agaciro); }
int gusesengura_Urusobemiyoboro_aderesi(int 주소체계, const char *igicenteruro_agaciro, void *aderesi) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!igicenteruro_agaciro || !aderesi) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int umwanya_icyinjizwa = 0; umwanya_icyinjizwa < 4; umwanya_icyinjizwa++) {
        int agaciro = 0, 자릿수 = 0;
        const char *ihuriro = igicenteruro_agaciro;
        while (*igicenteruro_agaciro >= '0' && *igicenteruro_agaciro <= '9') {
            if (++자릿수 > 3) return 0;
            agaciro = agaciro * 10 + *igicenteruro_agaciro++ - '0';
        }
        if (!자릿수 || agaciro > 255 || (자릿수 > 1 && *ihuriro == '0')) return 0;
        임시[umwanya_icyinjizwa] = agaciro;
        if (umwanya_icyinjizwa < 3) { if (*igicenteruro_agaciro++ != '.') return 0; }
        else if (*igicenteruro_agaciro) return 0;
    }
    for (int umwanya_icyinjizwa = 0; umwanya_icyinjizwa < 4; umwanya_icyinjizwa++) ((unsigned char *)aderesi)[umwanya_icyinjizwa] = 임시[umwanya_icyinjizwa];
    return 1;
}
const char *imiterere_Urusobemiyoboro_aderesi(int 주소체계, const void *aderesi, char *igicenteruro_agaciro, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!aderesi || !igicenteruro_agaciro) { errno = EFAULT; return 0; }
    const unsigned char *수 = aderesi;
    char 임시[16]; unsigned int uburebure_agaciro = 0;
    for (int umwanya_icyinjizwa = 0; umwanya_icyinjizwa < 4; umwanya_icyinjizwa++) {
        unsigned int agaciro = 수[umwanya_icyinjizwa];
        if (agaciro >= 100) 임시[uburebure_agaciro++] = '0' + agaciro / 100;
        if (agaciro >= 10) 임시[uburebure_agaciro++] = '0' + agaciro / 10 % 10;
        임시[uburebure_agaciro++] = '0' + agaciro % 10;
        if (umwanya_icyinjizwa < 3) 임시[uburebure_agaciro++] = '.';
    }
    임시[uburebure_agaciro++] = 0;
    if (용량 < uburebure_agaciro) { errno = ENOSPC; return 0; }
    for (unsigned int umwanya_icyinjizwa = 0; umwanya_icyinjizwa < uburebure_agaciro; umwanya_icyinjizwa++) igicenteruro_agaciro[umwanya_icyinjizwa] = 임시[umwanya_icyinjizwa];
    return igicenteruro_agaciro;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return 통신종단점만들기(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *aderesi, socklen_t aderesi_uburebure) {
    return BIND_aderesi(파일서술자, aderesi, aderesi_uburebure);
}
ssize_t sendto(int 파일서술자, const void *amakurushingiro, size_t 바이트수, int Amagenamiterere,
               const struct sockaddr *aderesi, socklen_t aderesi_uburebure) {
    return 자료전문보내기(파일서술자, amakurushingiro, 바이트수, Amagenamiterere, aderesi, aderesi_uburebure);
}
ssize_t recvfrom(int 파일서술자, void *amakurushingiro, size_t 바이트수, int Amagenamiterere,
                 struct sockaddr *aderesi, socklen_t *aderesi_uburebure) {
    return 자료전문받기(파일서술자, amakurushingiro, 바이트수, Amagenamiterere, aderesi, aderesi_uburebure);
}
int getsockname(int 파일서술자, struct sockaddr *aderesi, socklen_t *aderesi_uburebure) {
    return 통신주소읽기(파일서술자, aderesi, aderesi_uburebure);
}
int setsockopt(int 파일서술자, int akugara_agaciro, int Amagenamiterere_izina, const void *agaciro, socklen_t agaciro_uburebure) {
    return guhindura_Urusobemiyoboro_Amagenamiterere(파일서술자, akugara_agaciro, Amagenamiterere_izina, agaciro, agaciro_uburebure);
}
int inet_pton(int 주소체계, const char *igicenteruro_agaciro, void *aderesi) {
    return gusesengura_Urusobemiyoboro_aderesi(주소체계, igicenteruro_agaciro, aderesi);
}
const char *inet_ntop(int 주소체계, const void *aderesi, char *igicenteruro_agaciro, socklen_t 용량) {
    return imiterere_Urusobemiyoboro_aderesi(주소체계, aderesi, igicenteruro_agaciro, 용량);
}
uint16_t htons(uint16_t agaciro) {
    return 망차례짧은수(agaciro);
}
uint32_t htonl(uint32_t agaciro) {
    return Urusobemiyoboro_umubare_wuzuye(agaciro);
}
uint16_t ntohs(uint16_t agaciro) {
    return 장치차례짧은수(agaciro);
}
uint32_t ntohl(uint32_t agaciro) {
    return igendanwa_umujyo_umubare_wuzuye(agaciro);
}
