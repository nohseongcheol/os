#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int बनाएँ_एंडपॉइंट(int 주소체계, int 통신종류, int 규약번호);
int बाइंड_करें_पता(int 파일서술자, const struct sockaddr *पता, socklen_t 주소길이);
ssize_t 자료전문보내기(int 파일서술자, const void *आँकड़े, size_t 바이트수, int विन्यास,
               const struct sockaddr *पता, socklen_t 주소길이);
ssize_t 자료전문받기(int 파일서술자, void *आँकड़े, size_t 바이트수, int विन्यास,
                 struct sockaddr *पता, socklen_t *주소길이);
int पढें_सॉकेट_पता(int 파일서술자, struct sockaddr *पता, socklen_t *주소길이);
int परिवर्तित_करें_नेटवर्क_सेटिंग(int 파일서술자, int लेयर_मान, int सेटिंग_नाम, const void *मान, socklen_t 값길이);
int पार्स_करें_नेटवर्क_पता(int 주소체계, const char *स्ट्रिंग_मान, void *पता);
const char *फॉर्मैट_नेटवर्क_पता(int 주소체계, const void *पता, char *स्ट्रिंग_मान, socklen_t क्षमता_मान);
uint16_t 망차례짧은수(uint16_t मान);
uint32_t नेटवर्क_पूर्णांक(uint32_t मान);
uint16_t 장치차례짧은수(uint16_t मान);
uint32_t उपकरण_क्रम_पूर्णांक(uint32_t मान);
#ifdef __cplusplus
}
#endif
#endif
