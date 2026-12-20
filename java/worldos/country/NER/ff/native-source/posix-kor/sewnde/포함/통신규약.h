#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int seŋondir_ñiiɓirde(int 파일서술자, const struct sockaddr *ñiiɓirde, socklen_t ñiiɓirde_njuuteendi);
ssize_t 자료전문보내기(int 파일서술자, const void *keɓe, size_t 바이트수, int Dartinde,
               const struct sockaddr *ñiiɓirde, socklen_t ñiiɓirde_njuuteendi);
ssize_t 자료전문받기(int 파일서술자, void *keɓe, size_t 바이트수, int Dartinde,
                 struct sockaddr *ñiiɓirde, socklen_t *ñiiɓirde_njuuteendi);
int 통신주소읽기(int 파일서술자, struct sockaddr *ñiiɓirde, socklen_t *ñiiɓirde_njuuteendi);
int 통신설정바꾸기(int 파일서술자, int tekkeendi_njaru, int 설정이름, const void *njaru, socklen_t njaru_njuuteendi);
int 망주소해석하기(int 주소체계, const char *ɓoggol_njaru, void *ñiiɓirde);
const char *formaa_laylaytol_ñiiɓirde(int 주소체계, const void *ñiiɓirde, char *ɓoggol_njaru, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t njaru);
uint32_t 망차례정수(uint32_t njaru);
uint16_t 장치차례짧은수(uint16_t njaru);
uint32_t 장치차례정수(uint32_t njaru);
#ifdef __cplusplus
}
#endif
#endif
