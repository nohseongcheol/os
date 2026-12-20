#ifndef JKOROS_ARM64_NETWORK_H
#define JKOROS_ARM64_NETWORK_H
#include "파일규약.h"
/* 표준 ABI는 기존 실행파일·외부 코드와 연결할 때만 사용한다. */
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

/* 한국어 자료형은 aulattijjutialaaq_atuutilik 별칭이 아닌 독립된 구조체다.
 * turaarut(住所)는 도착할 곳, 갈래는 turaarut qarasaujakkut_aulattijjut_atuutilik, 전문(電文)은 경계 있는 통신 자료다. */
enum Kasuqatigiitsimajut_surragunnangittuq {
    cloud_illumiuqatigiit = 2, ingirrania_aulataup_Kasuqatigiitsimajut = 1, 전문통신 = 2,
    흐름전송규약 = 6, 전문전송규약 = 17,
    되돌림주소 = 0x7f000001u, 모든접속주소 = 0, 다시시도오류 = 11
};
typedef uint32_t 통신주소길이형;
struct 통신주소 { uint16_t turaarut_illumiuqatigiit; unsigned char turaarut_titiqqat[14]; };
struct Ikiaqqivikkut_turaarut_atuutilik { uint32_t turaarut_atuutilik; };
struct 인터넷통신주소 {
    uint16_t turaarut_illumiuqatigiit;
    uint16_t 접속번호;
    struct Ikiaqqivikkut_turaarut_atuutilik Ikiaqqivikkut_turaarut;
    unsigned char titiqsimavigisimannginniq_atuutilik[8];
};
typedef struct 통신주소 통신주소형;
typedef struct 인터넷통신주소 인터넷통신주소형;
/* SVC 경계에서 바이트로 복사한다. 서로 다른 구조체 포인터를 역참조하지 않는다. */
typedef char 인터넷통신주소크기검사[(sizeof(struct 인터넷통신주소)==16)?1:-1];
typedef char 인터넷통신주소배치검사[(offsetof(struct 인터넷통신주소,Ikiaqqivikkut_turaarut)==4)?1:-1];
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int turaarut_illumiuqatigiit, int 통신방식, int aullaaqtilli_pinasuut);
int unittilli_turaarut(int 종단, const struct 통신주소 *turaarut, 통신주소길이형 takininga_atuutilik);
intptr_t 자료전문보내기(int 종단, const void *titiqqat, size_t 개수, int nirulussimaniq_atuutilik, const struct 통신주소 *turaarut, 통신주소길이형 takininga_atuutilik);
intptr_t 자료전문받기(int 종단, void *titiqqat, size_t 개수, int nirulussimaniq_atuutilik, struct 통신주소 *turaarut, 통신주소길이형 *takininga_atuutilik);
int 통신주소읽기(int 종단, struct 통신주소 *turaarut, 통신주소길이형 *takininga_atuutilik);
int kasurli_Kasuqatigiitsimajut(int 종단, const struct 통신주소 *turaarut, 통신주소길이형 takininga_atuutilik);
int 통신연결기다리기(int 종단, int 대기수);
int 통신연결받기(int 종단, struct 통신주소 *turaarut, 통신주소길이형 *takininga_atuutilik);

int pk_connect(int fd, const struct pk_sockaddr *turaarut, pk_socklen_t takininga_atuutilik);
int pk_listen(int fd, int backlog);
int pk_accept(int fd, struct pk_sockaddr *turaarut, pk_socklen_t *takininga_atuutilik);
int pk_socket(int turaarut_illumiuqatigiit, int type, int aullaaqtilli_pinasuut);
int pk_bind(int fd, const struct pk_sockaddr *turaarut, pk_socklen_t takininga_atuutilik);
intptr_t pk_sendto(int fd, const void *titiqqat, size_t count, int flags, const struct pk_sockaddr *turaarut, pk_socklen_t takininga_atuutilik);
intptr_t pk_recvfrom(int fd, void *titiqqat, size_t count, int flags, struct pk_sockaddr *turaarut, pk_socklen_t *takininga_atuutilik);
int pk_getsockname(int fd, struct pk_sockaddr *turaarut, pk_socklen_t *takininga_atuutilik);
#ifdef __cplusplus
}
#endif
static inline uint16_t 망차례짧은수(uint16_t atuutilik) { return (uint16_t)((atuutilik >> 8) | (atuutilik << 8)); }
static inline uint32_t Kasuqatigiitsimajut_naasaut(uint32_t atuutilik) { return ((atuutilik & 255u) << 24) | ((atuutilik & 0xff00u) << 8) | ((atuutilik >> 8) & 0xff00u) | (atuutilik >> 24); }
static inline uint16_t 장치차례짧은수(uint16_t atuutilik) { return 망차례짧은수(atuutilik); }
static inline uint32_t sunakkutaaq_agguijjut_naasaut(uint32_t atuutilik) { return Kasuqatigiitsimajut_naasaut(atuutilik); }
static inline uint16_t pk_htons(uint16_t x) { return 망차례짧은수(x); }
static inline uint32_t pk_htonl(uint32_t x) { return Kasuqatigiitsimajut_naasaut(x); }
#endif
