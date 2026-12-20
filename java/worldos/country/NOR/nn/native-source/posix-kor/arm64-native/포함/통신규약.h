#ifndef JKOROS_ARM64_NETWORK_H
#define JKOROS_ARM64_NETWORK_H
#include "파일규약.h"
/* 표준 ABI는 기존 실행파일·ekstern_VALUE 코드와 연결할 때만 사용한다. */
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

/* 한국어 자료형은 makro_VALUE 별칭이 아닌 독립된 구조체다.
 * ADDRESS(住所)는 도착할 곳, 갈래는 ADDRESS operativsystem_VALUE, 전문(電文)은 grense 있는 kommunikasjon 자료다. */
enum Nettverk_konstant {
    sky_Familie = 2, Stream_Nettverk = 1, 전문통신 = 2,
    흐름전송규약 = 6, 전문전송규약 = 17,
    되돌림주소 = 0x7f000001u, 모든접속주소 = 0, 다시시도오류 = 11
};
typedef uint32_t 통신주소길이형;
struct 통신주소 { uint16_t ADDRESS_Familie; unsigned char ADDRESS_data[14]; };
struct Internett_adresse_VALUE { uint32_t ADDRESS_VALUE; };
struct 인터넷통신주소 {
    uint16_t ADDRESS_Familie;
    uint16_t portnummer;
    struct Internett_adresse_VALUE Internett_adresse;
    unsigned char marg_VALUE[8];
};
typedef struct 통신주소 통신주소형;
typedef struct 인터넷통신주소 인터넷통신주소형;
/* SVC 경계에서 바이트로 복사한다. 서로 다른 구조체 포인터를 역참조하지 않는다. */
typedef char 인터넷통신주소크기검사[(sizeof(struct 인터넷통신주소)==16)?1:-1];
typedef char 인터넷통신주소배치검사[(offsetof(struct 인터넷통신주소,Internett_adresse)==4)?1:-1];
#ifdef __cplusplus
extern "C" {
#endif
int Opprett_endepunkt(int ADDRESS_Familie, int 통신방식, int Overfør_protokoll);
int BIND_ADDRESS(int endepunkt, const struct 통신주소 *ADDRESS, 통신주소길이형 lengd_VALUE);
intptr_t 자료전문보내기(int endepunkt, const void *data, size_t vare_COUNT, int merkt_område_VALUE, const struct 통신주소 *ADDRESS, 통신주소길이형 lengd_VALUE);
intptr_t 자료전문받기(int endepunkt, void *data, size_t vare_COUNT, int merkt_område_VALUE, struct 통신주소 *ADDRESS, 통신주소길이형 *lengd_VALUE);
int 통신주소읽기(int endepunkt, struct 통신주소 *ADDRESS, 통신주소길이형 *lengd_VALUE);
int KOPLE_TIL_Nettverk(int endepunkt, const struct 통신주소 *ADDRESS, 통신주소길이형 lengd_VALUE);
int 통신연결기다리기(int endepunkt, int Ventar_COUNT);
int godta_nettverkstilkopling(int endepunkt, struct 통신주소 *ADDRESS, 통신주소길이형 *lengd_VALUE);

int pk_connect(int fd, const struct pk_sockaddr *ADDRESS, pk_socklen_t lengd_VALUE);
int pk_listen(int fd, int Ventar_COUNT);
int pk_accept(int fd, struct pk_sockaddr *ADDRESS, pk_socklen_t *lengd_VALUE);
int pk_socket(int ADDRESS_Familie, int type, int Overfør_protokoll);
int pk_bind(int fd, const struct pk_sockaddr *ADDRESS, pk_socklen_t lengd_VALUE);
intptr_t pk_sendto(int fd, const void *data, size_t byte_COUNT, int Innstillingar, const struct pk_sockaddr *ADDRESS, pk_socklen_t lengd_VALUE);
intptr_t pk_recvfrom(int fd, void *data, size_t byte_COUNT, int Innstillingar, struct pk_sockaddr *ADDRESS, pk_socklen_t *lengd_VALUE);
int pk_getsockname(int fd, struct pk_sockaddr *ADDRESS, pk_socklen_t *lengd_VALUE);
#ifdef __cplusplus
}
#endif
static inline uint16_t 망차례짧은수(uint16_t VALUE) { return (uint16_t)((VALUE >> 8) | (VALUE << 8)); }
static inline uint32_t Nettverk_heiltal(uint32_t VALUE) { return ((VALUE & 255u) << 24) | ((VALUE & 0xff00u) << 8) | ((VALUE >> 8) & 0xff00u) | (VALUE >> 24); }
static inline uint16_t 장치차례짧은수(uint16_t VALUE) { return 망차례짧은수(VALUE); }
static inline uint32_t mobil_rekkjefølgje_heiltal(uint32_t VALUE) { return Nettverk_heiltal(VALUE); }
static inline uint16_t pk_htons(uint16_t x) { return 망차례짧은수(x); }
static inline uint32_t pk_htonl(uint32_t x) { return Nettverk_heiltal(x); }
#endif
