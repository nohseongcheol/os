#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_dëkkuwaay(int 파일서술자, const struct sockaddr *dëkkuwaay, socklen_t dëkkuwaay_diir);
ssize_t 자료전문보내기(int 파일서술자, const void *mbir, size_t 바이트수, int Jekkal_yi,
               const struct sockaddr *dëkkuwaay, socklen_t dëkkuwaay_diir);
ssize_t 자료전문받기(int 파일서술자, void *mbir, size_t 바이트수, int Jekkal_yi,
                 struct sockaddr *dëkkuwaay, socklen_t *dëkkuwaay_diir);
int 통신주소읽기(int 파일서술자, struct sockaddr *dëkkuwaay, socklen_t *dëkkuwaay_diir);
int soppi_mbaal_Jekkal_yi(int 파일서술자, int déggoob_wet_xëyma, int Jekkal_yi_tur, const void *xëyma, socklen_t xëyma_diir);
int Segg_mbaal_dëkkuwaay(int 주소체계, const char *araf_yu_bennoo_xëyma, void *dëkkuwaay);
const char *dayo_mbaal_dëkkuwaay(int 주소체계, const void *dëkkuwaay, char *araf_yu_bennoo_xëyma, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t xëyma);
uint32_t mbaal_lëmm(uint32_t xëyma);
uint16_t 장치차례짧은수(uint16_t xëyma);
uint32_t toftal_toftale_lëmm(uint32_t xëyma);
#ifdef __cplusplus
}
#endif
#endif
