#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int åpne_deltaker(int 주소체계, int 통신종류, int sak_nummer);
int BIND_e_post(int 파일서술자, const struct sockaddr *e_post, socklen_t e_post_lengde);
ssize_t sende_datagram_data(int 파일서술자, const void *data, size_t byte_ANTALL, int Innstillinger,
               const struct sockaddr *e_post, socklen_t e_post_lengde);
ssize_t motta_datagram_data(int 파일서술자, void *data, size_t byte_ANTALL, int Innstillinger,
                 struct sockaddr *e_post, socklen_t *e_post_lengde);
int 통신주소읽기(int 파일서술자, struct sockaddr *e_post, socklen_t *e_post_lengde);
int endre_nettverk_Innstillinger(int 파일서술자, int lag_VERDI, int Innstillinger_navn, const void *VERDI, socklen_t VERDI_lengde);
int dele_opp_nettverks_ID(int 주소체계, const char *streng_VERDI, void *e_post);
const char *format_nettverks_ID(int 주소체계, const void *e_post, char *streng_VERDI, socklen_t kapasitet_VERDI);
uint16_t 망차례짧은수(uint16_t VERDI);
uint32_t nettverk_heltall(uint32_t VERDI);
uint16_t 장치차례짧은수(uint16_t VERDI);
uint32_t enhet_ordre_heltall(uint32_t VERDI);
#ifdef __cplusplus
}
#endif
#endif
