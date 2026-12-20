#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int ٻڌو_پتو(int 파일서술자, const struct sockaddr *پتو, socklen_t پتو_لمبائي);
ssize_t 자료전문보내기(int 파일서술자, const void *ڪوائف, size_t 바이트수, int سيٽنگون,
               const struct sockaddr *پتو, socklen_t پتو_لمبائي);
ssize_t 자료전문받기(int 파일서술자, void *ڪوائف, size_t 바이트수, int سيٽنگون,
                 struct sockaddr *پتو, socklen_t *پتو_لمبائي);
int 통신주소읽기(int 파일서술자, struct sockaddr *پتو, socklen_t *پتو_لمبائي);
int تبديل_ڪريو_نيٽ_ورڪ_سيٽنگون(int 파일서술자, int پرت_قدر, int سيٽنگون_نالو, const void *قدر, socklen_t قدر_لمبائي);
int 망주소해석하기(int 주소체계, const char *اسٽرنگ_قدر, void *پتو);
const char *وضع_نيٽ_ورڪ_پتو(int 주소체계, const void *پتو, char *اسٽرنگ_قدر, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t قدر);
uint32_t نيٽ_ورڪ_عدد_صحيح(uint32_t قدر);
uint16_t 장치차례짧은수(uint16_t قدر);
uint32_t آلو_ترتيب_عدد_صحيح(uint32_t قدر);
#ifdef __cplusplus
}
#endif
#endif
