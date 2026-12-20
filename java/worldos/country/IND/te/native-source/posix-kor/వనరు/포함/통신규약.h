#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int బైండ్_చేయి_ఇమెయిల్(int 파일서술자, const struct sockaddr *ఇమెయిల్, socklen_t ఇమెయిల్_పొడవు);
ssize_t 자료전문보내기(int 파일서술자, const void *డేటా, size_t 바이트수, int అమరికలు,
               const struct sockaddr *ఇమెయిల్, socklen_t ఇమెయిల్_పొడవు);
ssize_t 자료전문받기(int 파일서술자, void *డేటా, size_t 바이트수, int అమరికలు,
                 struct sockaddr *ఇమెయిల్, socklen_t *ఇమెయిల్_పొడవు);
int 통신주소읽기(int 파일서술자, struct sockaddr *ఇమెయిల్, socklen_t *ఇమెయిల్_పొడవు);
int మార్చు_నెట్_వర్క్_సెట్టింగ్_లు(int 파일서술자, int పొర_మూల్యం, int సెట్టింగ్_లు_పేరు, const void *మూల్యం, socklen_t మూల్యం_పొడవు);
int పార్స్_నెట్_వర్క్_ఇమెయిల్(int 주소체계, const char *అక్షరసరం_మూల్యం, void *ఇమెయిల్);
const char *ఆకృతి_నెట్_వర్క్_ఇమెయిల్(int 주소체계, const void *ఇమెయిల్, char *అక్షరసరం_మూల్యం, socklen_t సామర్థ్యం);
uint16_t 망차례짧은수(uint16_t మూల్యం);
uint32_t నెట్_వర్క్_పూర్ణాంకం(uint32_t మూల్యం);
uint16_t 장치차례짧은수(uint16_t మూల్యం);
uint32_t పరికరం_క్రమం_పూర్ణాంకం(uint32_t మూల్యం);
#ifdef __cplusplus
}
#endif
#endif
