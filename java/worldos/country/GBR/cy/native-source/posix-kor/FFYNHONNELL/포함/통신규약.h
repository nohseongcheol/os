#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_hyd);
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t beit_COUNT, int Gosodiadau,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_hyd);
ssize_t 자료전문받기(int 파일서술자, void *data, size_t beit_COUNT, int Gosodiadau,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_hyd);
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_hyd);
int newid_Rhwydwaith_Gosodiadau(int 파일서술자, int haen_VALUE, int Gosodiadau_enw, const void *VALUE, socklen_t VALUE_hyd);
int dosrannu_Rhwydwaith_ADDRESS(int 주소체계, const char *testun_VALUE, void *ADDRESS);
const char *fformat_Rhwydwaith_ADDRESS(int 주소체계, const void *ADDRESS, char *testun_VALUE, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Rhwydwaith_cyfanrif(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t dyfais_trefn_cyfanrif(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
