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

/* 한국어 자료형은 макрас_значэнне 별칭이 아닌 독립된 구조체다.
 * адрас(住所)는 도착할 곳, 갈래는 адрас аперацыйная_сістэма_значэнне, 전문(電文)은 мяжа 있는 Камунікацыі 자료다. */
enum Сетка_канстанта {
    воблака_Сям_я = 2, паток_Сетка = 1, 전문통신 = 2,
    흐름전송규약 = 6, 전문전송규약 = 17,
    되돌림주소 = 0x7f000001u, 모든접속주소 = 0, 다시시도오류 = 11
};
typedef uint32_t 통신주소길이형;
struct 통신주소 { uint16_t адрас_Сям_я; unsigned char адрас_дадзеныя[14]; };
struct інтэрнэт_адрас_значэнне { uint32_t адрас_значэнне; };
struct 인터넷통신주소 {
    uint16_t адрас_Сям_я;
    uint16_t нумар_порта;
    struct інтэрнэт_адрас_значэнне інтэрнэт_адрас;
    unsigned char поле_значэнне_624b45e9[8];
};
typedef struct 통신주소 통신주소형;
typedef struct 인터넷통신주소 인터넷통신주소형;
/* SVC 경계에서 바이트로 복사한다. 서로 다른 구조체 포인터를 역참조하지 않는다. */
typedef char 인터넷통신주소크기검사[(sizeof(struct 인터넷통신주소)==16)?1:-1];
typedef char 인터넷통신주소배치검사[(offsetof(struct 인터넷통신주소,інтэрнэт_адрас)==4)?1:-1];
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int адрас_Сям_я, int 통신방식, int перанос_пратакол);
int прывязаць_адрас(int 종단, const struct 통신주소 *адрас, 통신주소길이형 даўжыня_значэнне);
intptr_t 자료전문보내기(int 종단, const void *дадзеныя, size_t 개수, int вылучанае_значэнне, const struct 통신주소 *адрас, 통신주소길이형 даўжыня_значэнне);
intptr_t 자료전문받기(int 종단, void *дадзеныя, size_t 개수, int вылучанае_значэнне, struct 통신주소 *адрас, 통신주소길이형 *даўжыня_значэнне);
int 통신주소읽기(int 종단, struct 통신주소 *адрас, 통신주소길이형 *даўжыня_значэнне);
int злучаць_Сетка(int 종단, const struct 통신주소 *адрас, 통신주소길이형 даўжыня_значэнне);
int 통신연결기다리기(int 종단, int 대기수);
int прыняць_сеткавае_злучэнне(int 종단, struct 통신주소 *адрас, 통신주소길이형 *даўжыня_значэнне);

int pk_connect(int fd, const struct pk_sockaddr *адрас, pk_socklen_t даўжыня_значэнне);
int pk_listen(int fd, int backlog);
int pk_accept(int fd, struct pk_sockaddr *адрас, pk_socklen_t *даўжыня_значэнне);
int pk_socket(int адрас_Сям_я, int type, int перанос_пратакол);
int pk_bind(int fd, const struct pk_sockaddr *адрас, pk_socklen_t даўжыня_значэнне);
intptr_t pk_sendto(int fd, const void *дадзеныя, size_t count, int Усталёўкі, const struct pk_sockaddr *адрас, pk_socklen_t даўжыня_значэнне);
intptr_t pk_recvfrom(int fd, void *дадзеныя, size_t count, int Усталёўкі, struct pk_sockaddr *адрас, pk_socklen_t *даўжыня_значэнне);
int pk_getsockname(int fd, struct pk_sockaddr *адрас, pk_socklen_t *даўжыня_значэнне);
#ifdef __cplusplus
}
#endif
static inline uint16_t 망차례짧은수(uint16_t значэнне) { return (uint16_t)((значэнне >> 8) | (значэнне << 8)); }
static inline uint32_t Сетка_цэлы_лік(uint32_t значэнне) { return ((значэнне & 255u) << 24) | ((значэнне & 0xff00u) << 8) | ((значэнне >> 8) & 0xff00u) | (значэнне >> 24); }
static inline uint16_t 장치차례짧은수(uint16_t значэнне) { return 망차례짧은수(значэнне); }
static inline uint32_t прылада_парадак_цэлы_лік(uint32_t значэнне) { return Сетка_цэлы_лік(значэнне); }
static inline uint16_t pk_htons(uint16_t x) { return 망차례짧은수(x); }
static inline uint32_t pk_htonl(uint32_t x) { return Сетка_цэлы_лік(x); }
#endif
