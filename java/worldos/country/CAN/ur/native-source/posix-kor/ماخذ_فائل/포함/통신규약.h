#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int باندھیں_پتہ(int 파일서술자, const struct sockaddr *پتہ, socklen_t پتہ_لمبا_ئی);
ssize_t 자료전문보내기(int 파일서술자, const void *کوائف, size_t 바이트수, int ترتیبات,
               const struct sockaddr *پتہ, socklen_t پتہ_لمبا_ئی);
ssize_t 자료전문받기(int 파일서술자, void *کوائف, size_t 바이트수, int ترتیبات,
                 struct sockaddr *پتہ, socklen_t *پتہ_لمبا_ئی);
int 통신주소읽기(int 파일서술자, struct sockaddr *پتہ, socklen_t *پتہ_لمبا_ئی);
int تبدیل_کریں_نیٹ_ورک_سیٹنگز(int 파일서술자, int پرت_قدر, int سیٹنگز_نام, const void *قدر, socklen_t قدر_لمبا_ئی);
int پارس_نیٹ_ورک_پتہ(int 주소체계, const char *سلک_قدر, void *پتہ);
const char *وضع_نیٹ_ورک_پتہ(int 주소체계, const void *پتہ, char *سلک_قدر, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t قدر);
uint32_t نیٹ_ورک_سالم_عدد(uint32_t قدر);
uint16_t 장치차례짧은수(uint16_t قدر);
uint32_t آلہ_ترتیم_سالم_عدد(uint32_t قدر);
#ifdef __cplusplus
}
#endif
#endif
