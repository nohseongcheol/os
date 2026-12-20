#ifndef 자체통신호출규약머리
#define 자체통신호출규약머리
#include "파일호출규약.h"
#include "이전통신자료.h"

/* 한국어 자료형은 매크로 별칭이 아닌 독립된 구조체다.
 * 주소(住所)는 도착할 곳, 갈래는 주소 체계, 전문(電文)은 경계 있는 통신 자료다. */
enum 통신상수 {
    인터넷주소갈래 = 2, 흐름통신 = 1, 전문통신 = 2,
    흐름전송규약 = 6, 전문전송규약 = 17,
    되돌림주소 = 0x7f000001u, 모든접속주소 = 0, 다시시도오류 = 11
};
typedef uint32_t 통신주소길이형;
struct 통신주소 { uint16_t 주소갈래; unsigned char 주소자료[14]; };
struct 인터넷주소값 { uint32_t 주소값; };
struct 인터넷통신주소 {
    uint16_t 주소갈래;
    uint16_t 접속번호;
    struct 인터넷주소값 인터넷주소;
    unsigned char 여백[8];
};
typedef struct 통신주소 통신주소형;
typedef struct 인터넷통신주소 인터넷통신주소형;
/* SVC 경계에서 바이트로 복사한다. 서로 다른 구조체 포인터를 역참조하지 않는다. */
typedef char 인터넷통신주소크기검사[(sizeof(struct 인터넷통신주소)==16)?1:-1];
typedef char 인터넷통신주소배치검사[(offsetof(struct 인터넷통신주소,인터넷주소)==4)?1:-1];
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소갈래, int 통신방식, int 전송규약);
int 통신주소묶기(int 종단, const struct 통신주소 *주소, 통신주소길이형 길이);
intptr_t 자료전문보내기(int 종단, const void *자료, size_t 개수, int 선택, const struct 통신주소 *주소, 통신주소길이형 길이);
intptr_t 자료전문받기(int 종단, void *자료, size_t 개수, int 선택, struct 통신주소 *주소, 통신주소길이형 *길이);
int 통신주소읽기(int 종단, struct 통신주소 *주소, 통신주소길이형 *길이);
int 통신연결하기(int 종단, const struct 통신주소 *주소, 통신주소길이형 길이);
int 통신연결기다리기(int 종단, int 대기수);
int 통신연결받기(int 종단, struct 통신주소 *주소, 통신주소길이형 *길이);

int 체계통신연결하기(int 파일서술자, const struct pk_sockaddr *주소, pk_socklen_t 주소길이) __asm__("pk_connect");
int pk_connect(int 파일서술자, const struct pk_sockaddr *주소, pk_socklen_t 주소길이);
int 체계통신연결기다리기(int 파일서술자, int 대기수) __asm__("pk_listen");
int pk_listen(int 파일서술자, int 대기수);
int 체계통신연결받기(int 파일서술자, struct pk_sockaddr *주소, pk_socklen_t *주소길이) __asm__("pk_accept");
int pk_accept(int 파일서술자, struct pk_sockaddr *주소, pk_socklen_t *주소길이);
int 체계통신끝점만들기(int 주소갈래, int 통신방식, int 전송규약) __asm__("pk_socket");
int pk_socket(int 주소갈래, int 통신방식, int 전송규약);
int 체계통신주소묶기(int 파일서술자, const struct pk_sockaddr *주소, pk_socklen_t 주소길이) __asm__("pk_bind");
int pk_bind(int 파일서술자, const struct pk_sockaddr *주소, pk_socklen_t 주소길이);
intptr_t 체계자료전문보내기(int 파일서술자, const void *자료, size_t 바이트수, int 선택설정, const struct pk_sockaddr *주소, pk_socklen_t 주소길이) __asm__("pk_sendto");
intptr_t pk_sendto(int 파일서술자, const void *자료, size_t 바이트수, int 선택설정, const struct pk_sockaddr *주소, pk_socklen_t 주소길이);
intptr_t 체계자료전문받기(int 파일서술자, void *자료, size_t 바이트수, int 선택설정, struct pk_sockaddr *주소, pk_socklen_t *주소길이) __asm__("pk_recvfrom");
intptr_t pk_recvfrom(int 파일서술자, void *자료, size_t 바이트수, int 선택설정, struct pk_sockaddr *주소, pk_socklen_t *주소길이);
int 체계통신주소읽기(int 파일서술자, struct pk_sockaddr *주소, pk_socklen_t *주소길이) __asm__("pk_getsockname");
int pk_getsockname(int 파일서술자, struct pk_sockaddr *주소, pk_socklen_t *주소길이);
#ifdef __cplusplus
}
#endif
static inline uint16_t 망차례짧은수(uint16_t 값) { return (uint16_t)((값 >> 8) | (값 << 8)); }
static inline uint32_t 망차례정수(uint32_t 값) { return ((값 & 255u) << 24) | ((값 & 0xff00u) << 8) | ((값 >> 8) & 0xff00u) | (값 >> 24); }
static inline uint16_t 장치차례짧은수(uint16_t 값) { return 망차례짧은수(값); }
static inline uint32_t 장치차례정수(uint32_t 값) { return 망차례정수(값); }
static inline uint16_t pk_htons(uint16_t 값) { return 망차례짧은수(값); }
static inline uint32_t pk_htonl(uint32_t 값) { return 망차례정수(값); }
#endif
