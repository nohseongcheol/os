#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_tul);
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t byte_COUNT, int Settings,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_tul);
ssize_t 자료전문받기(int 파일서술자, void *data, size_t byte_COUNT, int Settings,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_tul);
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_tul);
int bidel_netwerk_Settings(int 파일서술자, int saff_VALUE, int Settings_isem, const void *VALUE, socklen_t VALUE_tul);
int analizza_netwerk_ADDRESS(int 주소체계, const char *string_VALUE, void *ADDRESS);
const char *format_netwerk_ADDRESS(int 주소체계, const void *ADDRESS, char *string_VALUE, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t netwerk_numru_sħiħ(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t mowbajl_ordni_numru_sħiħ(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
