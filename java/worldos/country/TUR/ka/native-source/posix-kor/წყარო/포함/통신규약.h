#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int მიბმა_მისამართი(int 파일서술자, const struct sockaddr *მისამართი, socklen_t მისამართი_სიგრძე);
ssize_t 자료전문보내기(int 파일서술자, const void *მონაცემები, size_t 바이트수, int პარამეტრები,
               const struct sockaddr *მისამართი, socklen_t მისამართი_სიგრძე);
ssize_t 자료전문받기(int 파일서술자, void *მონაცემები, size_t 바이트수, int პარამეტრები,
                 struct sockaddr *მისამართი, socklen_t *მისამართი_სიგრძე);
int 통신주소읽기(int 파일서술자, struct sockaddr *მისამართი, socklen_t *მისამართი_სიგრძე);
int შეცვლა_ქსელი_პარამეტრები(int 파일서술자, int შრე_მნიშვნელობა, int პარამეტრები_სახელი, const void *მნიშვნელობა, socklen_t მნიშვნელობა_სიგრძე);
int ანალიზი_ქსელი_მისამართი(int 주소체계, const char *სტრიქონი_მნიშვნელობა, void *მისამართი);
const char *ფორმატი_ქსელი_მისამართი(int 주소체계, const void *მისამართი, char *სტრიქონი_მნიშვნელობა, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t მნიშვნელობა);
uint32_t ქსელი_მთელი_რიცხვი(uint32_t მნიშვნელობა);
uint16_t 장치차례짧은수(uint16_t მნიშვნელობა);
uint32_t მობილური_დახარისხების_თანმიმდევრობა_მთელი_რიცხვი(uint32_t მნიშვნელობა);
#ifdef __cplusplus
}
#endif
#endif
