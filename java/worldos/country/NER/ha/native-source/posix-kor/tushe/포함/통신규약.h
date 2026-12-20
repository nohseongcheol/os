#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_imel(int 파일서술자, const struct sockaddr *imel, socklen_t imel_Tsawo);
ssize_t 자료전문보내기(int 파일서술자, const void *Tarin_bayani, size_t 바이트수, int Saituna,
               const struct sockaddr *imel, socklen_t imel_Tsawo);
ssize_t 자료전문받기(int 파일서술자, void *Tarin_bayani, size_t 바이트수, int Saituna,
                 struct sockaddr *imel, socklen_t *imel_Tsawo);
int 통신주소읽기(int 파일서술자, struct sockaddr *imel, socklen_t *imel_Tsawo);
int Canza_Hanyar_sadarwa_Saituna(int 파일서술자, int Tsarkiya_Daraja, int Saituna_Suna, const void *Daraja, socklen_t Daraja_Tsawo);
int Daddatse_Hanyar_sadarwa_imel(int 주소체계, const char *Zare_Daraja, void *imel);
const char *zubi_Hanyar_sadarwa_imel(int 주소체계, const void *imel, char *Zare_Daraja, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t Daraja);
uint32_t Hanyar_sadarwa_Lamba_mara(uint32_t Daraja);
uint16_t 장치차례짧은수(uint16_t Daraja);
uint32_t na_ura_Hanyar_jejjerawa_Lamba_mara(uint32_t Daraja);
#ifdef __cplusplus
}
#endif
#endif
