#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Create_sudionik(int 주소체계, int 통신종류, int 규약번호);
int BIND_adresa(int 파일서술자, const struct sockaddr *adresa, socklen_t 주소길이);
ssize_t slati_datogram_podaci(int 파일서술자, const void *podaci, size_t bajt_COUNT, int Postavke,
               const struct sockaddr *adresa, socklen_t 주소길이);
ssize_t primiti_datogram_podaci(int 파일서술자, void *podaci, size_t bajt_COUNT, int Postavke,
                 struct sockaddr *adresa, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *adresa, socklen_t *주소길이);
int promijeniti_mreža_Postavke(int 파일서술자, int sloj_VALUE, int Postavke_naziv, const void *VALUE, socklen_t 값길이);
int rastavljati_mrežni_ID(int 주소체계, const char *niz_VALUE, void *adresa);
const char *oblik_mrežni_ID(int 주소체계, const void *adresa, char *niz_VALUE, socklen_t kapacitet_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t mreža_cijeli_broj(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t uređaj_narudžba_cijeli_broj(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
