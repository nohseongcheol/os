#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int بنھنا_پتا(int 파일서술자, const struct sockaddr *پتا, socklen_t پتا_لمبائی);
ssize_t 자료전문보내기(int 파일서술자, const void *کوائف, size_t 바이트수, int سیٹنگاں,
               const struct sockaddr *پتا, socklen_t پتا_لمبائی);
ssize_t 자료전문받기(int 파일서술자, void *کوائف, size_t 바이트수, int سیٹنگاں,
                 struct sockaddr *پتا, socklen_t *پتا_لمبائی);
int 통신주소읽기(int 파일서술자, struct sockaddr *پتا, socklen_t *پتا_لمبائی);
int تبدیل_کرو_نیٹ_ورک_سیٹنگاں(int 파일서술자, int پرت_قدر, int سیٹنگاں_ناں, const void *قدر, socklen_t قدر_لمبائی);
int 망주소해석하기(int 주소체계, const char *سٹرنگ_قدر, void *پتا);
const char *وضع_نیٹ_ورک_پتا(int 주소체계, const void *پتا, char *سٹرنگ_قدر, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t قدر);
uint32_t نیٹ_ورک_عدد(uint32_t قدر);
uint16_t 장치차례짧은수(uint16_t قدر);
uint32_t آلہ_ترتیب_عدد(uint32_t قدر);
#ifdef __cplusplus
}
#endif
#endif
