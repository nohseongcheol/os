#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_faid);
ssize_t 자료전문보내기(int 파일서술자, const void *dàta, size_t baidht_COUNT, int roghainnean,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_faid);
ssize_t 자료전문받기(int 파일서술자, void *dàta, size_t baidht_COUNT, int roghainnean,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_faid);
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_faid);
int atharraich_lìonra_roghainnean(int 파일서술자, int breath_VALUE, int roghainnean_ainm, const void *VALUE, socklen_t VALUE_faid);
int 망주소해석하기(int 주소체계, const char *sreang_VALUE, void *ADDRESS);
const char *fòrmat_lìonra_ADDRESS(int 주소체계, const void *ADDRESS, char *sreang_VALUE, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t lìonra_àireamh_shlàn(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t uidheam_òrdugh_àireamh_shlàn(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
