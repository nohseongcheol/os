#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int stofna_endastöð(int 주소체계, int 통신종류, int mál_númer);
int BIND_slóð(int 파일서술자, const struct sockaddr *slóð, socklen_t slóð_lengd_6e50507f);
ssize_t 자료전문보내기(int 파일서술자, const void *gögn, size_t bæti_COUNT, int Stillingar,
               const struct sockaddr *slóð, socklen_t slóð_lengd_6e50507f);
ssize_t 자료전문받기(int 파일서술자, void *gögn, size_t bæti_COUNT, int Stillingar,
                 struct sockaddr *slóð, socklen_t *slóð_lengd_6e50507f);
int 통신주소읽기(int 파일서술자, struct sockaddr *slóð, socklen_t *slóð_lengd_6e50507f);
int breyta_Net_Stillingar(int 파일서술자, int lag_VALUE, int Stillingar_heiti, const void *VALUE, socklen_t VALUE_lengd);
int þátta_Net_slóð(int 주소체계, const char *strengur_VALUE, void *slóð);
const char *snið_Net_slóð(int 주소체계, const void *slóð, char *strengur_VALUE, socklen_t afkastageta_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Net_heiltala(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t tæki_röð_heiltala(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
