#ifndef JKOROS_ARM64_NETWORK_H
#define JKOROS_ARM64_NETWORK_H
#include "파일규약.h"
/* 표준 ABI는 기존 실행파일·екстерни_вриједност 코드와 연결할 때만 사용한다. */
#define AF_INET 2
#define SOCK_STREAM 1
#define SOCK_DGRAM 2
#define IPPROTO_UDP 17
#define IPPROTO_TCP 6
#define INADDR_LOOPBACK 0x7f000001u
typedef uint32_t pk_socklen_t;
struct pk_sockaddr { uint16_t sa_family; unsigned char sa_data[14]; };
struct pk_in_addr { uint32_t s_addr; };
struct pk_sockaddr_in { uint16_t sin_family, sin_port; struct pk_in_addr sin_addr; unsigned char sin_zero[8]; };

/* 한국어 자료형은 макро_вриједност 별칭이 아닌 독립된 구조체다.
 * адреса(住所)는 도착할 곳, 갈래는 адреса оперативни_систем_вриједност, 전문(電文)은 경계 있는 комуникација 자료다. */
enum Мрежа_константа {
    облак_Породица = 2, ток_Мрежа = 1, 전문통신 = 2,
    ток_протокол_преноса = 6, 전문전송규약 = 17,
    되돌림주소 = 0x7f000001u, 모든접속주소 = 0, 다시시도오류 = 11
};
typedef uint32_t 통신주소길이형;
struct 통신주소 { uint16_t адреса_Породица; unsigned char адреса_подаци[14]; };
struct интернетска_адреса_вриједност { uint32_t адреса_вриједност; };
struct 인터넷통신주소 {
    uint16_t адреса_Породица;
    uint16_t број_порта;
    struct интернетска_адреса_вриједност интернетска_адреса;
    unsigned char Маргина_вриједност[8];
};
typedef struct 통신주소 통신주소형;
typedef struct 인터넷통신주소 인터넷통신주소형;
/* SVC 경계에서 바이트로 복사한다. 서로 다른 구조체 포인터를 역참조하지 않는다. */
typedef char 인터넷통신주소크기검사[(sizeof(struct 인터넷통신주소)==16)?1:-1];
typedef char 인터넷통신주소배치검사[(offsetof(struct 인터넷통신주소,интернетска_адреса)==4)?1:-1];
#ifdef __cplusplus
extern "C" {
#endif
int Направи_крајња_тачка(int адреса_Породица, int 통신방식, int пренос_протокол);
int повезати_адреса(int крајња_тачка, const struct 통신주소 *адреса, 통신주소길이형 дужина_вриједност);
intptr_t 자료전문보내기(int крајња_тачка, const void *подаци, size_t 개수, int избор_вриједност, const struct 통신주소 *адреса, 통신주소길이형 дужина_вриједност);
intptr_t 자료전문받기(int крајња_тачка, void *подаци, size_t 개수, int избор_вриједност, struct 통신주소 *адреса, 통신주소길이형 *дужина_вриједност);
int 통신주소읽기(int крајња_тачка, struct 통신주소 *адреса, 통신주소길이형 *дужина_вриједност);
int ПОВЕЖИ_Мрежа(int крајња_тачка, const struct 통신주소 *адреса, 통신주소길이형 дужина_вриједност);
int 통신연결기다리기(int крајња_тачка, int 대기수);
int прихвати_мрежна_веза(int крајња_тачка, struct 통신주소 *адреса, 통신주소길이형 *дужина_вриједност);

int pk_connect(int fd, const struct pk_sockaddr *адреса, pk_socklen_t дужина_вриједност);
int pk_listen(int fd, int backlog);
int pk_accept(int fd, struct pk_sockaddr *адреса, pk_socklen_t *дужина_вриједност);
int pk_socket(int адреса_Породица, int type, int пренос_протокол);
int pk_bind(int fd, const struct pk_sockaddr *адреса, pk_socklen_t дужина_вриједност);
intptr_t pk_sendto(int fd, const void *подаци, size_t count, int Поставке, const struct pk_sockaddr *адреса, pk_socklen_t дужина_вриједност);
intptr_t pk_recvfrom(int fd, void *подаци, size_t count, int Поставке, struct pk_sockaddr *адреса, pk_socklen_t *дужина_вриједност);
int pk_getsockname(int fd, struct pk_sockaddr *адреса, pk_socklen_t *дужина_вриједност);
#ifdef __cplusplus
}
#endif
static inline uint16_t 망차례짧은수(uint16_t вриједност) { return (uint16_t)((вриједност >> 8) | (вриједност << 8)); }
static inline uint32_t Мрежа_цијели_број(uint32_t вриједност) { return ((вриједност & 255u) << 24) | ((вриједност & 0xff00u) << 8) | ((вриједност >> 8) & 0xff00u) | (вриједност >> 24); }
static inline uint16_t 장치차례짧은수(uint16_t вриједност) { return 망차례짧은수(вриједност); }
static inline uint32_t уређај_поредати_цијели_број(uint32_t вриједност) { return Мрежа_цијели_број(вриједност); }
static inline uint16_t pk_htons(uint16_t x) { return 망차례짧은수(x); }
static inline uint32_t pk_htonl(uint32_t x) { return Мрежа_цијели_број(x); }
#endif
