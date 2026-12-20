#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_aterese(int 파일서술자, const struct sockaddr *aterese, socklen_t aterese_boleele);
ssize_t 자료전문보내기(int 파일서술자, const void *tshedimosetso, size_t 바이트수, int Diseting,
               const struct sockaddr *aterese, socklen_t aterese_boleele);
ssize_t 자료전문받기(int 파일서술자, void *tshedimosetso, size_t 바이트수, int Diseting,
                 struct sockaddr *aterese, socklen_t *aterese_boleele);
int 통신주소읽기(int 파일서술자, struct sockaddr *aterese, socklen_t *aterese_boleele);
int fetola_Neteweke_Diseting(int 파일서술자, int boalo_Boleng, int Diseting_leina, const void *Boleng, socklen_t Boleng_boleele);
int go_lokolola_Neteweke_aterese(int 주소체계, const char *dikwalwa_Boleng, void *aterese);
const char *fometa_Neteweke_aterese(int 주소체계, const void *aterese, char *dikwalwa_Boleng, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t Boleng);
uint32_t Neteweke_Palotlalo(uint32_t Boleng);
uint16_t 장치차례짧은수(uint16_t Boleng);
uint32_t mobaele_thulaganyo_Palotlalo(uint32_t Boleng);
#ifdef __cplusplus
}
#endif
#endif
