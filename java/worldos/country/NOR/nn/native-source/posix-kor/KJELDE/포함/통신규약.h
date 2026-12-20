#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Opprett_endepunkt(int 주소체계, int 통신종류, int 규약번호);
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_lengd);
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t byte_COUNT, int Innstillingar,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_lengd);
ssize_t 자료전문받기(int 파일서술자, void *data, size_t byte_COUNT, int Innstillingar,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_lengd);
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_lengd);
int endre_Nettverk_Innstillingar(int 파일서술자, int lag_VALUE, int Innstillingar_namn, const void *VALUE, socklen_t VALUE_lengd);
int dele_opp_Nettverk_ADDRESS(int 주소체계, const char *streng_VALUE, void *ADDRESS);
const char *format_Nettverk_ADDRESS(int 주소체계, const void *ADDRESS, char *streng_VALUE, socklen_t kapasitet);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Nettverk_heiltal(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t mobil_rekkjefølgje_heiltal(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
