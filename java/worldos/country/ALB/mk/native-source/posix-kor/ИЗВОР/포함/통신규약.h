#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int БИНД_адреса(int 파일서술자, const struct sockaddr *адреса, socklen_t адреса_должина);
ssize_t 자료전문보내기(int 파일서술자, const void *податоци, size_t бајт_COUNT, int Подесувања,
               const struct sockaddr *адреса, socklen_t адреса_должина);
ssize_t 자료전문받기(int 파일서술자, void *податоци, size_t бајт_COUNT, int Подесувања,
                 struct sockaddr *адреса, socklen_t *адреса_должина);
int 통신주소읽기(int 파일서술자, struct sockaddr *адреса, socklen_t *адреса_должина);
int измени_Мрежа_Параметри(int 파일서술자, int слој_VALUE_e65604ef, int Параметри_име, const void *VALUE, socklen_t VALUE_должина);
int разложи_Мрежа_адреса(int 주소체계, const char *низа_VALUE_6ca8363c, void *адреса);
const char *формат_Мрежа_адреса(int 주소체계, const void *адреса, char *низа_VALUE_6ca8363c, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Мрежа_цел_број(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t уред_редослед_цел_број(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
