#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int باغلاش_ئادرېس(int 파일서술자, const struct sockaddr *ئادرېس, socklen_t ئادرېس_ئۇزۇنلۇق);
ssize_t 자료전문보내기(int 파일서술자, const void *مەلۇمات, size_t 바이트수, int تەڭشەكلەر,
               const struct sockaddr *ئادرېس, socklen_t ئادرېس_ئۇزۇنلۇق);
ssize_t 자료전문받기(int 파일서술자, void *مەلۇمات, size_t 바이트수, int تەڭشەكلەر,
                 struct sockaddr *ئادرېس, socklen_t *ئادرېس_ئۇزۇنلۇق);
int 통신주소읽기(int 파일서술자, struct sockaddr *ئادرېس, socklen_t *ئادرېس_ئۇزۇنلۇق);
int ئۆزگەرتمەك_تور_تەڭشەك(int 파일서술자, int قەۋەت_قىممىتى, int تەڭشەك_نامى, const void *قىممىتى, socklen_t قىممىتى_ئۇزۇنلۇق);
int 망주소해석하기(int 주소체계, const char *ھەرپ_تىزمىسى_قىممىتى, void *ئادرېس);
const char *فورمات_تور_ئادرېس(int 주소체계, const void *ئادرېس, char *ھەرپ_تىزمىسى_قىممىتى, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t قىممىتى);
uint32_t تور_پۈتۈن_سان(uint32_t قىممىتى);
uint16_t 장치차례짧은수(uint16_t قىممىتى);
uint32_t كۆچمە_تەرتىپ_پۈتۈن_سان(uint32_t قىممىتى);
#ifdef __cplusplus
}
#endif
#endif
