#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int иртибот_додан_суроға(int 파일서술자, const struct sockaddr *суроға, socklen_t суроға_дарозӣ);
ssize_t 자료전문보내기(int 파일서술자, const void *иттилоот, size_t 바이트수, int Танзимот,
               const struct sockaddr *суроға, socklen_t суроға_дарозӣ);
ssize_t 자료전문받기(int 파일서술자, void *иттилоот, size_t 바이트수, int Танзимот,
                 struct sockaddr *суроға, socklen_t *суроға_дарозӣ);
int 통신주소읽기(int 파일서술자, struct sockaddr *суроға, socklen_t *суроға_дарозӣ);
int тағйир_додан_Шабака_Танзимот(int 파일서술자, int леер_қимат, int Танзимот_ном, const void *қимат, socklen_t қимат_дарозӣ);
int 망주소해석하기(int 주소체계, const char *сатр_қимат_6ca8363c, void *суроға);
const char *формат_Шабака_суроға(int 주소체계, const void *суроға, char *сатр_қимат_6ca8363c, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t қимат);
uint32_t Шабака_адади_яклухт(uint32_t қимат);
uint16_t 장치차례짧은수(uint16_t қимат);
uint32_t мобилӣ_тартиб_адади_яклухт(uint32_t қимат);
#ifdef __cplusplus
}
#endif
#endif
