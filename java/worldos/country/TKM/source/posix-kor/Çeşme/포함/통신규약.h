#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_salgy(int 파일서술자, const struct sockaddr *salgy, socklen_t salgy_dowamlylyk);
ssize_t 자료전문보내기(int 파일서술자, const void *maglumat, size_t 바이트수, int Düzümler,
               const struct sockaddr *salgy, socklen_t salgy_dowamlylyk);
ssize_t 자료전문받기(int 파일서술자, void *maglumat, size_t 바이트수, int Düzümler,
                 struct sockaddr *salgy, socklen_t *salgy_dowamlylyk);
int 통신주소읽기(int 파일서술자, struct sockaddr *salgy, socklen_t *salgy_dowamlylyk);
int üýtget_Tor_Sazlamalar(int 파일서술자, int dereje_baha, int Sazlamalar_at, const void *baha, socklen_t baha_dowamlylyk);
int seljer_Tor_salgy(int 주소체계, const char *setir_baha_6ca8363c, void *salgy);
const char *format_Tor_salgy(int 주소체계, const void *salgy, char *setir_baha_6ca8363c, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t baha);
uint32_t Tor_bitin(uint32_t baha);
uint16_t 장치차례짧은수(uint16_t baha);
uint32_t enjam_tertip_bitin(uint32_t baha);
#ifdef __cplusplus
}
#endif
#endif
