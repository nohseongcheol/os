#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Create_završna_tačka(int 주소체계, int 통신종류, int 규약번호);
int BIND_adresa(int 파일서술자, const struct sockaddr *adresa, socklen_t adresa_dužina);
ssize_t 자료전문보내기(int 파일서술자, const void *podaci, size_t bajt_COUNT, int Postavke,
               const struct sockaddr *adresa, socklen_t adresa_dužina);
ssize_t 자료전문받기(int 파일서술자, void *podaci, size_t bajt_COUNT, int Postavke,
                 struct sockaddr *adresa, socklen_t *adresa_dužina);
int 통신주소읽기(int 파일서술자, struct sockaddr *adresa, socklen_t *adresa_dužina);
int promijeniti_Mreža_Postavke(int 파일서술자, int sloj_VALUE, int Postavke_naziv, const void *VALUE, socklen_t VALUE_dužina);
int raščlanjivati_Mreža_adresa(int 주소체계, const char *string_VALUE, void *adresa);
const char *format_Mreža_adresa(int 주소체계, const void *adresa, char *string_VALUE, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Mreža_cijeli_broj(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t uređaj_redoslijed_cijeli_broj(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
