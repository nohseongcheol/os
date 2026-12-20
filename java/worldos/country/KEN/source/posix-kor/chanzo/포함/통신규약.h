#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int FUNGA_anwani(int 파일서술자, const struct sockaddr *anwani, socklen_t anwani_urefu);
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t 바이트수, int Mipangilio,
               const struct sockaddr *anwani, socklen_t anwani_urefu);
ssize_t 자료전문받기(int 파일서술자, void *data, size_t 바이트수, int Mipangilio,
                 struct sockaddr *anwani, socklen_t *anwani_urefu);
int 통신주소읽기(int 파일서술자, struct sockaddr *anwani, socklen_t *anwani_urefu);
int badilisha_Mtandao_Mipangilio(int 파일서술자, int tabaka_thamani, int Mipangilio_jina, const void *thamani, socklen_t thamani_urefu);
int changanua_Mtandao_anwani(int 주소체계, const char *tungo_thamani, void *anwani);
const char *umbiza_Mtandao_anwani(int 주소체계, const void *anwani, char *tungo_thamani, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t thamani);
uint32_t Mtandao_namba_kamili(uint32_t thamani);
uint16_t 장치차례짧은수(uint16_t thamani);
uint32_t kifaa_mpangilio_namba_kamili(uint32_t thamani);
#ifdef __cplusplus
}
#endif
#endif
