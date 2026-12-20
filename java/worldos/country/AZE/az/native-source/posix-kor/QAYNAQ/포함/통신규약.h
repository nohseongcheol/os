#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_ünvan(int 파일서술자, const struct sockaddr *ünvan, socklen_t ünvan_uzunluq);
ssize_t 자료전문보내기(int 파일서술자, const void *verilənlər, size_t bayt_COUNT, int Sazlama,
               const struct sockaddr *ünvan, socklen_t ünvan_uzunluq);
ssize_t 자료전문받기(int 파일서술자, void *verilənlər, size_t bayt_COUNT, int Sazlama,
                 struct sockaddr *ünvan, socklen_t *ünvan_uzunluq);
int 통신주소읽기(int 파일서술자, struct sockaddr *ünvan, socklen_t *ünvan_uzunluq);
int dəyişdirmək_Şəbəkə_Parametrlər(int 파일서술자, int lay_VALUE, int Parametrlər_ad, const void *VALUE, socklen_t VALUE_uzunluq);
int parselləmək_Şəbəkə_ünvan(int 주소체계, const char *sətir_VALUE, void *ünvan);
const char *format_Şəbəkə_ünvan(int 주소체계, const void *ünvan, char *sətir_VALUE, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Şəbəkə_tam_ədəd(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t cihaz_ardıcıllıq_tam_ədəd(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
