#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Ustvari_končna_točka(int 주소체계, int 통신종류, int 규약번호);
int BIND_naslov(int 파일서술자, const struct sockaddr *naslov, socklen_t 주소길이);
ssize_t poslati_datagram_podatki(int 파일서술자, const void *podatki, size_t bajt_COUNT, int Nastavitve,
               const struct sockaddr *naslov, socklen_t 주소길이);
ssize_t sprejeti_sprejemati_prejeti_prejemati_datagram_podatki(int 파일서술자, void *podatki, size_t bajt_COUNT, int Nastavitve,
                 struct sockaddr *naslov, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *naslov, socklen_t *주소길이);
int spremeniti_mreža_Nastavitve(int 파일서술자, int sloj_VALUE, int Nastavitve_ime, const void *VALUE, socklen_t 값길이);
int razčlenjevati_omrežni_identifikator(int 주소체계, const char *niz_VALUE, void *naslov);
const char *oblika_omrežni_identifikator(int 주소체계, const void *naslov, char *niz_VALUE, socklen_t zmogljivost_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t mreža_celo_število(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t naprava_naročilo_celo_število(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
