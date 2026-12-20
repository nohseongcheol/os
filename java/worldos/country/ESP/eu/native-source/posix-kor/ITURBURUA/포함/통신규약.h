#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int sortu_amaiera_puntu(int 주소체계, int 통신종류, int 규약번호);
int lotu_helbide(int 파일서술자, const struct sockaddr *helbide, socklen_t helbide_luzera);
ssize_t 자료전문보내기(int 파일서술자, const void *datuak, size_t byte_ZENBATU, int Ezarpenak,
               const struct sockaddr *helbide, socklen_t helbide_luzera);
ssize_t 자료전문받기(int 파일서술자, void *datuak, size_t byte_ZENBATU, int Ezarpenak,
                 struct sockaddr *helbide, socklen_t *helbide_luzera);
int 통신주소읽기(int 파일서술자, struct sockaddr *helbide, socklen_t *helbide_luzera);
int aldatu_sare_Ezarpenak(int 파일서술자, int maila_balio, int Ezarpenak_izen, const void *balio, socklen_t balio_luzera);
int analizatu_sare_helbide(int 주소체계, const char *kate_balio, void *helbide);
const char *formatu_sare_helbide(int 주소체계, const void *helbide, char *kate_balio, socklen_t ahalmen_balio);
uint16_t 망차례짧은수(uint16_t balio);
uint32_t sare_osoko_zenbaki(uint32_t balio);
uint16_t 장치차례짧은수(uint16_t balio);
uint32_t gailu_ordena_osoko_zenbaki(uint32_t balio);
#ifdef __cplusplus
}
#endif
#endif
