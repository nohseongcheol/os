#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Create_účastník(int 주소체계, int 통신종류, int 규약번호);
int BIND_adresa(int 파일서술자, const struct sockaddr *adresa, socklen_t adresa_dĺžka);
ssize_t odoslať_datagram_údaje(int 파일서술자, const void *údaje, size_t Byte_COUNT, int Nastavenia,
               const struct sockaddr *adresa, socklen_t adresa_dĺžka);
ssize_t dostať_datagram_údaje(int 파일서술자, void *údaje, size_t Byte_COUNT, int Nastavenia,
                 struct sockaddr *adresa, socklen_t *adresa_dĺžka);
int 통신주소읽기(int 파일서술자, struct sockaddr *adresa, socklen_t *adresa_dĺžka);
int zmeniť_sieť_Nastavenia(int 파일서술자, int vrstva_VALUE, int Nastavenia_názov, const void *VALUE, socklen_t VALUE_dĺžka);
int analyzovať_sieťová_identifikácia(int 주소체계, const char *reťazec_VALUE, void *adresa);
const char *formát_sieťová_identifikácia(int 주소체계, const void *adresa, char *reťazec_VALUE, socklen_t kapacita_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t sieť_celé_číslo(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t telefón_poradie_celé_číslo(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
