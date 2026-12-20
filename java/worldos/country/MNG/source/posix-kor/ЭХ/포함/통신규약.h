#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int холбох_хаяг(int 파일서술자, const struct sockaddr *хаяг, socklen_t хаяг_урт);
ssize_t 자료전문보내기(int 파일서술자, const void *өгөгдөл, size_t 바이트수, int Тохиргоо,
               const struct sockaddr *хаяг, socklen_t хаяг_урт);
ssize_t 자료전문받기(int 파일서술자, void *өгөгдөл, size_t 바이트수, int Тохиргоо,
                 struct sockaddr *хаяг, socklen_t *хаяг_урт);
int 통신주소읽기(int 파일서술자, struct sockaddr *хаяг, socklen_t *хаяг_урт);
int өөрчлөх_Сүлжээ_Тохиргоо(int 파일서술자, int үе_шат_утга, int Тохиргоо_нэр, const void *утга, socklen_t утга_урт);
int задлан_ялгал_хийх_Сүлжээ_хаяг(int 주소체계, const char *мөр_утга_6ca8363c, void *хаяг);
const char *формат_Сүлжээ_хаяг(int 주소체계, const void *хаяг, char *мөр_утга_6ca8363c, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t утга);
uint32_t Сүлжээ_бүхэл_тоо(uint32_t утга);
uint16_t 장치차례짧은수(uint16_t утга);
uint32_t гар_утас_дараалал_бүхэл_тоо(uint32_t утга);
#ifdef __cplusplus
}
#endif
#endif
