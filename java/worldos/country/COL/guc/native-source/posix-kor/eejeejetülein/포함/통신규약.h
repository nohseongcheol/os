#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int alaasajaa_ejepüsee(int 파일서술자, const struct sockaddr *ejepüsee, socklen_t ejepüsee_akaliaa);
ssize_t 자료전문보내기(int 파일서술자, const void *atijaaya, size_t 바이트수, int Apansajaa,
               const struct sockaddr *ejepüsee, socklen_t ejepüsee_akaliaa);
ssize_t 자료전문받기(int 파일서술자, void *atijaaya, size_t 바이트수, int Apansajaa,
                 struct sockaddr *ejepüsee, socklen_t *ejepüsee_akaliaa);
int 통신주소읽기(int 파일서술자, struct sockaddr *ejepüsee, socklen_t *ejepüsee_akaliaa);
int 통신설정바꾸기(int 파일서술자, int ayaleriaa_ajutuu, int 설정이름, const void *ajutuu, socklen_t ajutuu_akaliaa);
int akatajaa_kusu_ejepüsee(int 주소체계, const char *kaleena_ajutuu, void *ejepüsee);
const char *akua_ipaa_kusu_ejepüsee(int 주소체계, const void *ejepüsee, char *kaleena_ajutuu, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t ajutuu);
uint32_t kusu_waneepiasü(uint32_t ajutuu);
uint16_t 장치차례짧은수(uint16_t ajutuu);
uint32_t serulaalü_anaajiaakua_ipa_waneepiasü(uint32_t ajutuu);
#ifdef __cplusplus
}
#endif
#endif
