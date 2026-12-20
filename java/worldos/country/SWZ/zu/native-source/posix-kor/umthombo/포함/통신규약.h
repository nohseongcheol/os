#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int i_BIND_ikheli(int 파일서술자, const struct sockaddr *ikheli, socklen_t ikheli_ubude);
ssize_t 자료전문보내기(int 파일서술자, const void *imininingwane, size_t 바이트수, int Izinhlelo,
               const struct sockaddr *ikheli, socklen_t ikheli_ubude);
ssize_t 자료전문받기(int 파일서술자, void *imininingwane, size_t 바이트수, int Izinhlelo,
                 struct sockaddr *ikheli, socklen_t *ikheli_ubude);
int 통신주소읽기(int 파일서술자, struct sockaddr *ikheli, socklen_t *ikheli_ubude);
int guqula_iNethiwekhi_Amasethingi(int 파일서술자, int ugqinsi_inani, int Amasethingi_igama, const void *inani, socklen_t inani_ubude);
int zawula_iNethiwekhi_ikheli(int 주소체계, const char *uchunge_inani, void *ikheli);
const char *misa_iNethiwekhi_ikheli(int 주소체계, const void *ikheli, char *uchunge_inani, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t inani);
uint32_t iNethiwekhi_inamba(uint32_t inani);
uint16_t 장치차례짧은수(uint16_t inani);
uint32_t idivayisi_ukuhleleka_inamba(uint32_t inani);
#ifdef __cplusplus
}
#endif
#endif
