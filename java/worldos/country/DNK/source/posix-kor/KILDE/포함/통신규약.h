#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int åbne_slutpunkt(int 주소체계, int 통신종류, int job_tal);
int BIND_mail(int 파일서술자, const struct sockaddr *mail, socklen_t mail_varighed);
ssize_t maile_datagram_data(int 파일서술자, const void *data, size_t byte_TÆL, int Indstillinger,
               const struct sockaddr *mail, socklen_t mail_varighed);
ssize_t modtage_datagram_data(int 파일서술자, void *data, size_t byte_TÆL, int Indstillinger,
                 struct sockaddr *mail, socklen_t *mail_varighed);
int 통신주소읽기(int 파일서술자, struct sockaddr *mail, socklen_t *mail_varighed);
int ændre_netværk_Indstillinger(int 파일서술자, int lag_VÆRDI, int Indstillinger_navn, const void *VÆRDI, socklen_t VÆRDI_varighed);
int opdele_tekst_netværks_id(int 주소체계, const char *streng_VÆRDI, void *mail);
const char *format_netværks_id(int 주소체계, const void *mail, char *streng_VÆRDI, socklen_t kapacitet_VÆRDI);
uint16_t 망차례짧은수(uint16_t VÆRDI);
uint32_t netværk_heltal(uint32_t VÆRDI);
uint16_t 장치차례짧은수(uint16_t VÆRDI);
uint32_t enhed_ordre_heltal(uint32_t VÆRDI);
#ifdef __cplusplus
}
#endif
#endif
