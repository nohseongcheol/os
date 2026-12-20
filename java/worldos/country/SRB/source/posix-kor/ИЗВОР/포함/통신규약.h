#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Направи_крајња_тачка(int 주소체계, int 통신종류, int 규약번호);
int повезати_адреса(int 파일서술자, const struct sockaddr *адреса, socklen_t адреса_дужина);
ssize_t 자료전문보내기(int 파일서술자, const void *подаци, size_t 바이트수, int Поставке,
               const struct sockaddr *адреса, socklen_t адреса_дужина);
ssize_t 자료전문받기(int 파일서술자, void *подаци, size_t 바이트수, int Поставке,
                 struct sockaddr *адреса, socklen_t *адреса_дужина);
int 통신주소읽기(int 파일서술자, struct sockaddr *адреса, socklen_t *адреса_дужина);
int промијенити_Мрежа_Поставке(int 파일서술자, int слој_вриједност, int Поставке_име, const void *вриједност, socklen_t вриједност_дужина);
int рашчланити_Мрежа_адреса(int 주소체계, const char *ниска_вриједност, void *адреса);
const char *формат_Мрежа_адреса(int 주소체계, const void *адреса, char *ниска_вриједност, socklen_t капацитет_вриједност);
uint16_t 망차례짧은수(uint16_t вриједност);
uint32_t Мрежа_цијели_број(uint32_t вриједност);
uint16_t 장치차례짧은수(uint16_t вриједност);
uint32_t уређај_поредати_цијели_број(uint32_t вриједност);
#ifdef __cplusplus
}
#endif
#endif
