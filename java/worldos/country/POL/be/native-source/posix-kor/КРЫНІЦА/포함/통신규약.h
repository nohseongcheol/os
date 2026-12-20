#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int прывязаць_адрас(int 파일서술자, const struct sockaddr *адрас, socklen_t адрас_даўжыня);
ssize_t 자료전문보내기(int 파일서술자, const void *дадзеныя, size_t 바이트수, int Усталёўкі,
               const struct sockaddr *адрас, socklen_t адрас_даўжыня);
ssize_t 자료전문받기(int 파일서술자, void *дадзеныя, size_t 바이트수, int Усталёўкі,
                 struct sockaddr *адрас, socklen_t *адрас_даўжыня);
int 통신주소읽기(int 파일서술자, struct sockaddr *адрас, socklen_t *адрас_даўжыня);
int змяніць_Сетка_Налады(int 파일서술자, int слой_значэнне, int Налады_імя, const void *значэнне, socklen_t значэнне_даўжыня);
int 망주소해석하기(int 주소체계, const char *радок_значэнне, void *адрас);
const char *фармат_Сетка_адрас(int 주소체계, const void *адрас, char *радок_значэнне, socklen_t ёмістасць);
uint16_t 망차례짧은수(uint16_t значэнне);
uint32_t Сетка_цэлы_лік(uint32_t значэнне);
uint16_t 장치차례짧은수(uint16_t значэнне);
uint32_t прылада_парадак_цэлы_лік(uint32_t значэнне);
#ifdef __cplusplus
}
#endif
#endif
