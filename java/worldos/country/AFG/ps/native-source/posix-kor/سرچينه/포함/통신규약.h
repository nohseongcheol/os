#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int اړه_لري_پته(int 파일서술자, const struct sockaddr *پته, socklen_t پته_اوږدوالى);
ssize_t 자료전문보내기(int 파일서술자, const void *اومتوک, size_t 바이트수, int امستنې,
               const struct sockaddr *پته, socklen_t پته_اوږدوالى);
ssize_t 자료전문받기(int 파일서술자, void *اومتوک, size_t 바이트수, int امستنې,
                 struct sockaddr *پته, socklen_t *پته_اوږدوالى);
int 통신주소읽기(int 파일서술자, struct sockaddr *پته, socklen_t *پته_اوږدوالى);
int 통신설정바꾸기(int 파일서술자, int لهر_ارزښت, int 설정이름, const void *ارزښت, socklen_t ارزښت_اوږدوالى);
int تجزیه_جال_پته(int 주소체계, const char *مزى_ارزښت_6ca8363c, void *پته);
const char *بڼه_جال_پته(int 주소체계, const void *پته, char *مزى_ارزښت_6ca8363c, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t ارزښت);
uint32_t جال_صحيح_عدد(uint32_t ارزښت);
uint16_t 장치차례짧은수(uint16_t ارزښت);
uint32_t وزله_اڼن_اوډون_صحيح_عدد(uint32_t ارزښت);
#ifdef __cplusplus
}
#endif
#endif
