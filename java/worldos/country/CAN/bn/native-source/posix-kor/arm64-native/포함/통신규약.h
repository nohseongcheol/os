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

/* বাংলা 자료형은 ম্যাক্রো_মান 별칭이 아닌 독립된 구조체다.
 * ইমেইল(住所)는 도착할 곳, 갈래는 ইমেইল অপারেটিং_সিস্টেম_মান, 전문(電文)은 সীমানা 있는 যোগাযোগ 자료다. */
enum নেটওয়ার্ক_ধ্রুবক {
    ক্লাউড_পরিবার = 2, প্রবাহ_নেটওয়ার্ক = 1, 전문통신 = 2,
    흐름전송규약 = 6, 전문전송규약 = 17,
    되돌림주소 = 0x7f000001u, 모든접속주소 = 0, 다시시도오류 = 11
};
typedef uint32_t 통신주소길이형;
struct 통신주소 { uint16_t ইমেইল_পরিবার; unsigned char ইমেইল_ডাটা[14]; };
struct ইন্টারনেট_ঠিকানা_মান { uint32_t ইমেইল_মান; };
struct 인터넷통신주소 {
    uint16_t ইমেইল_পরিবার;
    uint16_t পোর্ট_নম্বর;
    struct ইন্টারনেট_ঠিকানা_মান ইন্টারনেট_ঠিকানা;
    unsigned char মার্জিন_মান[8];
};
typedef struct 통신주소 통신주소형;
typedef struct 인터넷통신주소 인터넷통신주소형;
/* SVC 경계에서 바이트로 복사한다. 서로 다른 구조체 포인터를 역참조하지 않는다. */
typedef char 인터넷통신주소크기검사[(sizeof(struct 인터넷통신주소)==16)?1:-1];
typedef char 인터넷통신주소배치검사[(offsetof(struct 인터넷통신주소,ইন্টারনেট_ঠিকানা)==4)?1:-1];
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int ইমেইল_পরিবার, int 통신방식, int স্থানান্তর_প্রটোকল);
int বন্ধন_করা_ইমেইল(int 종단, const struct 통신주소 *ইমেইল, 통신주소길이형 দৈর্ঘ্য_মান);
intptr_t 자료전문보내기(int 종단, const void *ডাটা, size_t 개수, int বাছাই_মান, const struct 통신주소 *ইমেইল, 통신주소길이형 দৈর্ঘ্য_মান);
intptr_t 자료전문받기(int 종단, void *ডাটা, size_t 개수, int বাছাই_মান, struct 통신주소 *ইমেইল, 통신주소길이형 *দৈর্ঘ্য_মান);
int 통신주소읽기(int 종단, struct 통신주소 *ইমেইল, 통신주소길이형 *দৈর্ঘ্য_মান);
int সংযোগ_নেটওয়ার্ক(int 종단, const struct 통신주소 *ইমেইল, 통신주소길이형 দৈর্ঘ্য_মান);
int 통신연결기다리기(int 종단, int 대기수);
int স্বীকার_করুন_নেটওয়ার্ক_সংযোগ(int 종단, struct 통신주소 *ইমেইল, 통신주소길이형 *দৈর্ঘ্য_মান);

int pk_connect(int fd, const struct pk_sockaddr *ইমেইল, pk_socklen_t দৈর্ঘ্য_মান);
int pk_listen(int fd, int backlog);
int pk_accept(int fd, struct pk_sockaddr *ইমেইল, pk_socklen_t *দৈর্ঘ্য_মান);
int pk_socket(int ইমেইল_পরিবার, int type, int স্থানান্তর_প্রটোকল);
int pk_bind(int fd, const struct pk_sockaddr *ইমেইল, pk_socklen_t দৈর্ঘ্য_মান);
intptr_t pk_sendto(int fd, const void *ডাটা, size_t count, int সেটিংস, const struct pk_sockaddr *ইমেইল, pk_socklen_t দৈর্ঘ্য_মান);
intptr_t pk_recvfrom(int fd, void *ডাটা, size_t count, int সেটিংস, struct pk_sockaddr *ইমেইল, pk_socklen_t *দৈর্ঘ্য_মান);
int pk_getsockname(int fd, struct pk_sockaddr *ইমেইল, pk_socklen_t *দৈর্ঘ্য_মান);
#ifdef __cplusplus
}
#endif
static inline uint16_t 망차례짧은수(uint16_t মান) { return (uint16_t)((মান >> 8) | (মান << 8)); }
static inline uint32_t নেটওয়ার্ক_পূর্ণসংখ্যা(uint32_t মান) { return ((মান & 255u) << 24) | ((মান & 0xff00u) << 8) | ((মান >> 8) & 0xff00u) | (মান >> 24); }
static inline uint16_t 장치차례짧은수(uint16_t মান) { return 망차례짧은수(মান); }
static inline uint32_t ডিভাইস_ক্রম_পূর্ণসংখ্যা(uint32_t মান) { return নেটওয়ার্ক_পূর্ণসংখ্যা(মান); }
static inline uint16_t pk_htons(uint16_t x) { return 망차례짧은수(x); }
static inline uint32_t pk_htonl(uint32_t x) { return নেটওয়ার্ক_পূর্ণসংখ্যা(x); }
#endif
