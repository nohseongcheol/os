#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int tlama_atrese(int 파일서술자, const struct sockaddr *atrese, socklen_t atrese_botelele);
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t 바이트수, int Dipeakanyo,
               const struct sockaddr *atrese, socklen_t atrese_botelele);
ssize_t 자료전문받기(int 파일서술자, void *data, size_t 바이트수, int Dipeakanyo,
                 struct sockaddr *atrese, socklen_t *atrese_botelele);
int 통신주소읽기(int 파일서술자, struct sockaddr *atrese, socklen_t *atrese_botelele);
int fetoša_Netweke_Dipeakanyo(int 파일서술자, int llaga_boleng, int Dipeakanyo_leina, const void *boleng, socklen_t boleng_botelele);
int ripaganya_Netweke_atrese(int 주소체계, const char *molokoloko_boleng, void *atrese);
const char *fomete_Netweke_atrese(int 주소체계, const void *atrese, char *molokoloko_boleng, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t boleng);
uint32_t Netweke_palotlalo(uint32_t boleng);
uint16_t 장치차례짧은수(uint16_t boleng);
uint32_t sedirišwa_thulaganyo_palotlalo(uint32_t boleng);
#ifdef __cplusplus
}
#endif
#endif
