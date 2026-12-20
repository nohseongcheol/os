#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int avama_osaleja(int 주소체계, int 통신종류, int kaasus_number);
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t 주소길이);
ssize_t saatma_datagramm_andmed(int 파일서술자, const void *andmed, size_t bait_COUNT, int Seaded,
               const struct sockaddr *ADDRESS, socklen_t 주소길이);
ssize_t saama_datagramm_andmed(int 파일서술자, void *andmed, size_t bait_COUNT, int Seaded,
                 struct sockaddr *ADDRESS, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *주소길이);
int muutma_võrk_Sätted(int 파일서술자, int kiht_VALUE, int Sätted_nimetus, const void *VALUE, socklen_t 값길이);
int sõeluma_võrgu_ID(int 주소체계, const char *string_VALUE, void *ADDRESS);
const char *vorming_võrgu_ID(int 주소체계, const void *ADDRESS, char *string_VALUE, socklen_t võimsus_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t võrk_täisarv(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t seade_tellimus_täisarv(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
