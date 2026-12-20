#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_fad);
ssize_t 자료전문보내기(int 파일서술자, const void *sonraí, size_t beart_COUNT, int Socruithe,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_fad);
ssize_t 자료전문받기(int 파일서술자, void *sonraí, size_t beart_COUNT, int Socruithe,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_fad);
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_fad);
int athraigh_Líonra_Socruithe(int 파일서술자, int sraith_VALUE, int Socruithe_ainm, const void *VALUE, socklen_t VALUE_fad);
int parsáil_Líonra_ADDRESS(int 주소체계, const char *teaghrán_VALUE, void *ADDRESS);
const char *formáid_Líonra_ADDRESS(int 주소체계, const void *ADDRESS, char *teaghrán_VALUE, socklen_t acmhainn);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Líonra_slánuimhir(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t gléas_ord_slánuimhir(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
