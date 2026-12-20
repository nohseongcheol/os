#include <통신규약.h>
#include <errno.h>
#include "호출경계.h"

int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호) {
    return 호출결과(jkoros_syscall(41, 주소체계, 통신종류, 규약번호, 0, 0));
}
int බඳින්න_යොමුව(int 파일서술자, const struct sockaddr *යොමුව, socklen_t යොමුව_දිග) {
    return 호출결과(jkoros_syscall(42, 파일서술자, (int)යොමුව, යොමුව_දිග, 0, 0));
}
ssize_t 자료전문보내기(int 파일서술자, const void *දත්ත, size_t 바이트수, int සැකසුම්,
               const struct sockaddr *යොමුව, socklen_t යොමුව_දිග) {
    int 요청[2] = {(int)යොමුව, යොමුව_දිග};
    return 호출결과(jkoros_syscall(43, 파일서술자, (int)දත්ත, 바이트수, සැකසුම්, (int)요청));
}
ssize_t 자료전문받기(int 파일서술자, void *දත්ත, size_t 바이트수, int සැකසුම්,
                 struct sockaddr *යොමුව, socklen_t *යොමුව_දිග) {
    int 요청[2] = {(int)යොමුව, (int)යොමුව_දිග};
    return 호출결과(jkoros_syscall(44, 파일서술자, (int)දත්ත, 바이트수, සැකසුම්, (int)요청));
}
int 통신주소읽기(int 파일서술자, struct sockaddr *යොමුව, socklen_t *යොමුව_දිග) {
    return 호출결과(jkoros_syscall(45, 파일서술자, (int)යොමුව, (int)යොමුව_දිග, 0, 0));
}
int වෙනස්_කරන්න_ජාලය_පසුතල(int 파일서술자, int ස්තරය_අගය, int පසුතල_නම, const void *අගය, socklen_t අගය_දිග) {
    if (ස්තරය_අගය != SOL_SOCKET || පසුතල_නම != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!අගය) { errno = EFAULT; return -1; }
    if (අගය_දිග != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *කල = අගය;
    if (කල->tv_sec < 0 || කල->tv_sec > 2 || කල->tv_usec < 0 || කල->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int මිලිතත්පර = කල->tv_sec * 1000 + (කල->tv_usec + 999) / 1000;
    return 호출결과(jkoros_syscall(46, 파일서술자, මිලිතත්පර, 0, 0, 0));
}
uint16_t 망차례짧은수(uint16_t අගය) { return (අගය << 8) | (අගය >> 8); }
uint16_t 장치차례짧은수(uint16_t අගය) { return 망차례짧은수(අගය); }
uint32_t ජාලය_පූර්ණාංකය(uint32_t අගය) {
    return (අගය << 24) | ((අගය << 8) & 0xff0000U) | ((අගය >> 8) & 0xff00U) | (අගය >> 24);
}
uint32_t ජංගම_අනුපිළිවෙළ_පූර්ණාංකය(uint32_t අගය) { return ජාලය_පූර්ණාංකය(අගය); }
int විශ්ලේෂණය_කරන්න_ජාලය_යොමුව(int 주소체계, const char *අනුලකුණු_වැල_අගය, void *යොමුව) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!අනුලකුණු_වැල_අගය || !යොමුව) { errno = EFAULT; return -1; }
    unsigned char 임시[4];
    for (int විවරය_පිවිසුම = 0; විවරය_පිවිසුම < 4; විවරය_පිවිසුම++) {
        int අගය = 0, 자릿수 = 0;
        const char *ක්_රියාත්මක_කරන්න_2 = අනුලකුණු_වැල_අගය;
        while (*අනුලකුණු_වැල_අගය >= '0' && *අනුලකුණු_වැල_අගය <= '9') {
            if (++자릿수 > 3) return 0;
            අගය = අගය * 10 + *අනුලකුණු_වැල_අගය++ - '0';
        }
        if (!자릿수 || අගය > 255 || (자릿수 > 1 && *ක්_රියාත්මක_කරන්න_2 == '0')) return 0;
        임시[විවරය_පිවිසුම] = අගය;
        if (විවරය_පිවිසුම < 3) { if (*අනුලකුණු_වැල_අගය++ != '.') return 0; }
        else if (*අනුලකුණු_වැල_අගය) return 0;
    }
    for (int විවරය_පිවිසුම = 0; විවරය_පිවිසුම < 4; විවරය_පිවිසුම++) ((unsigned char *)යොමුව)[විවරය_පිවිසුම] = 임시[විවරය_පිවිසුම];
    return 1;
}
const char *හැඩතලය_ජාලය_යොමුව(int 주소체계, const void *යොමුව, char *අනුලකුණු_වැල_අගය, socklen_t 용량) {
    if (주소체계 != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!යොමුව || !අනුලකුණු_වැල_අගය) { errno = EFAULT; return 0; }
    const unsigned char *අංක = යොමුව;
    char 임시[16]; unsigned int දිග_අගය = 0;
    for (int විවරය_පිවිසුම = 0; විවරය_පිවිසුම < 4; විවරය_පිවිසුම++) {
        unsigned int අගය = අංක[විවරය_පිවිසුම];
        if (අගය >= 100) 임시[දිග_අගය++] = '0' + අගය / 100;
        if (අගය >= 10) 임시[දිග_අගය++] = '0' + අගය / 10 % 10;
        임시[දිග_අගය++] = '0' + අගය % 10;
        if (විවරය_පිවිසුම < 3) 임시[දිග_අගය++] = '.';
    }
    임시[දිග_අගය++] = 0;
    if (용량 < දිග_අගය) { errno = ENOSPC; return 0; }
    for (unsigned int විවරය_පිවිසුම = 0; විවරය_පිවිසුම < දිග_අගය; විවරය_පිවිසුම++) අනුලකුණු_වැල_අගය[විවරය_පිවිසුම] = 임시[විවරය_පිවිසුම];
    return අනුලකුණු_වැල_අගය;
}

int socket(int 주소체계, int 통신종류, int 규약번호) {
    return 통신종단점만들기(주소체계, 통신종류, 규약번호);
}
int bind(int 파일서술자, const struct sockaddr *යොමුව, socklen_t යොමුව_දිග) {
    return බඳින්න_යොමුව(파일서술자, යොමුව, යොමුව_දිග);
}
ssize_t sendto(int 파일서술자, const void *දත්ත, size_t 바이트수, int සැකසුම්,
               const struct sockaddr *යොමුව, socklen_t යොමුව_දිග) {
    return 자료전문보내기(파일서술자, දත්ත, 바이트수, සැකසුම්, යොමුව, යොමුව_දිග);
}
ssize_t recvfrom(int 파일서술자, void *දත්ත, size_t 바이트수, int සැකසුම්,
                 struct sockaddr *යොමුව, socklen_t *යොමුව_දිග) {
    return 자료전문받기(파일서술자, දත්ත, 바이트수, සැකසුම්, යොමුව, යොමුව_දිග);
}
int getsockname(int 파일서술자, struct sockaddr *යොමුව, socklen_t *යොමුව_දිග) {
    return 통신주소읽기(파일서술자, යොමුව, යොමුව_දිග);
}
int setsockopt(int 파일서술자, int ස්තරය_අගය, int පසුතල_නම, const void *අගය, socklen_t අගය_දිග) {
    return වෙනස්_කරන්න_ජාලය_පසුතල(파일서술자, ස්තරය_අගය, පසුතල_නම, අගය, අගය_දිග);
}
int inet_pton(int 주소체계, const char *අනුලකුණු_වැල_අගය, void *යොමුව) {
    return විශ්ලේෂණය_කරන්න_ජාලය_යොමුව(주소체계, අනුලකුණු_වැල_අගය, යොමුව);
}
const char *inet_ntop(int 주소체계, const void *යොමුව, char *අනුලකුණු_වැල_අගය, socklen_t 용량) {
    return හැඩතලය_ජාලය_යොමුව(주소체계, යොමුව, අනුලකුණු_වැල_අගය, 용량);
}
uint16_t htons(uint16_t අගය) {
    return 망차례짧은수(අගය);
}
uint32_t htonl(uint32_t අගය) {
    return ජාලය_පූර්ණාංකය(අගය);
}
uint16_t ntohs(uint16_t අගය) {
    return 장치차례짧은수(අගය);
}
uint32_t ntohl(uint32_t අගය) {
    return ජංගම_අනුපිළිවෙළ_පූර්ණාංකය(අගය);
}
