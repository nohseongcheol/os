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

/* 한국어 자료형은 nkèokpookpo_valuu 별칭이 아닌 독립된 구조체다.
 * àdreèsì(住所)는 도착할 곳, 갈래는 àdreèsì OS_valuu, 전문(電文)은 경계 있는 통신 자료다. */
enum Netwọọkụ_ihendịgide {
    urukpu_Ezinụlọ = 2, agịrị_Netwọọkụ = 1, 전문통신 = 2,
    흐름전송규약 = 6, 전문전송규약 = 17,
    되돌림주소 = 0x7f000001u, 모든접속주소 = 0, 다시시도오류 = 11
};
typedef uint32_t 통신주소길이형;
struct 통신주소 { uint16_t àdreèsì_Ezinụlọ; unsigned char àdreèsì_datà[14]; };
struct adreesi_ịntaneèt_valuu { uint32_t àdreèsì_valuu; };
struct 인터넷통신주소 {
    uint16_t àdreèsì_Ezinụlọ;
    uint16_t 접속번호;
    struct adreesi_ịntaneèt_valuu adreesi_ịntaneèt;
    unsigned char majịn_valuu[8];
};
typedef struct 통신주소 통신주소형;
typedef struct 인터넷통신주소 인터넷통신주소형;
/* SVC 경계에서 바이트로 복사한다. 서로 다른 구조체 포인터를 역참조하지 않는다. */
typedef char 인터넷통신주소크기검사[(sizeof(struct 인터넷통신주소)==16)?1:-1];
typedef char 인터넷통신주소배치검사[(offsetof(struct 인터넷통신주소,adreesi_ịntaneèt)==4)?1:-1];
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int àdreèsì_Ezinụlọ, int 통신방식, int dògharịa_iwùùsòrò);
int JIKỌNYE_àdreèsì(int 종단, const struct 통신주소 *àdreèsì, 통신주소길이형 ogologo_valuu);
intptr_t 자료전문보내기(int 종단, const void *datà, size_t 개수, int ebenhọrọ_valuu, const struct 통신주소 *àdreèsì, 통신주소길이형 ogologo_valuu);
intptr_t 자료전문받기(int 종단, void *datà, size_t 개수, int ebenhọrọ_valuu, struct 통신주소 *àdreèsì, 통신주소길이형 *ogologo_valuu);
int 통신주소읽기(int 종단, struct 통신주소 *àdreèsì, 통신주소길이형 *ogologo_valuu);
int JIKỌ_Netwọọkụ(int 종단, const struct 통신주소 *àdreèsì, 통신주소길이형 ogologo_valuu);
int 통신연결기다리기(int 종단, int 대기수);
int nabata_njikọ_netwọk(int 종단, struct 통신주소 *àdreèsì, 통신주소길이형 *ogologo_valuu);

int pk_connect(int fd, const struct pk_sockaddr *àdreèsì, pk_socklen_t ogologo_valuu);
int pk_listen(int fd, int backlog);
int pk_accept(int fd, struct pk_sockaddr *àdreèsì, pk_socklen_t *ogologo_valuu);
int pk_socket(int àdreèsì_Ezinụlọ, int type, int dògharịa_iwùùsòrò);
int pk_bind(int fd, const struct pk_sockaddr *àdreèsì, pk_socklen_t ogologo_valuu);
intptr_t pk_sendto(int fd, const void *datà, size_t count, int Mwube, const struct pk_sockaddr *àdreèsì, pk_socklen_t ogologo_valuu);
intptr_t pk_recvfrom(int fd, void *datà, size_t count, int Mwube, struct pk_sockaddr *àdreèsì, pk_socklen_t *ogologo_valuu);
int pk_getsockname(int fd, struct pk_sockaddr *àdreèsì, pk_socklen_t *ogologo_valuu);
#ifdef __cplusplus
}
#endif
static inline uint16_t 망차례짧은수(uint16_t valuu) { return (uint16_t)((valuu >> 8) | (valuu << 8)); }
static inline uint32_t Netwọọkụ_ọnụọgụ_nzùrùòkè(uint32_t valuu) { return ((valuu & 255u) << 24) | ((valuu & 0xff00u) << 8) | ((valuu >> 8) & 0xff00u) | (valuu >> 24); }
static inline uint16_t 장치차례짧은수(uint16_t valuu) { return 망차례짧은수(valuu); }
static inline uint32_t njìarụ_ùsòrò_ọnụọgụ_nzùrùòkè(uint32_t valuu) { return Netwọọkụ_ọnụọgụ_nzùrùòkè(valuu); }
static inline uint16_t pk_htons(uint16_t x) { return 망차례짧은수(x); }
static inline uint32_t pk_htonl(uint32_t x) { return Netwọọkụ_ọnụọgụ_nzùrùòkè(x); }
#endif
