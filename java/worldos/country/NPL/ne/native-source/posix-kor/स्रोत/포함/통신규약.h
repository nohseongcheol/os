#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int बाँध्नु_ठेगाना(int 파일서술자, const struct sockaddr *ठेगाना, socklen_t ठेगाना_लम्बाइ);
ssize_t 자료전문보내기(int 파일서술자, const void *लगत, size_t 바이트수, int सेटिङ,
               const struct sockaddr *ठेगाना, socklen_t ठेगाना_लम्बाइ);
ssize_t 자료전문받기(int 파일서술자, void *लगत, size_t 바이트수, int सेटिङ,
                 struct sockaddr *ठेगाना, socklen_t *ठेगाना_लम्बाइ);
int 통신주소읽기(int 파일서술자, struct sockaddr *ठेगाना, socklen_t *ठेगाना_लम्बाइ);
int परिवर्तन_सञ्जाल_सेटिङहरू(int 파일서술자, int तह_मान, int सेटिङहरू_नाम, const void *मान, socklen_t मान_लम्बाइ);
int पदच्छेद_गर्नुहोस्_सञ्जाल_ठेगाना(int 주소체계, const char *स्ट्रिङ_मान, void *ठेगाना);
const char *ढाँचा_सञ्जाल_ठेगाना(int 주소체계, const void *ठेगाना, char *स्ट्रिङ_मान, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t मान);
uint32_t सञ्जाल_पूर्ण_सङ्ख्या(uint32_t मान);
uint16_t 장치차례짧은수(uint16_t मान);
uint32_t मोबाइल_अर्डर_पूर्ण_सङ्ख्या(uint32_t मान);
#ifdef __cplusplus
}
#endif
#endif
