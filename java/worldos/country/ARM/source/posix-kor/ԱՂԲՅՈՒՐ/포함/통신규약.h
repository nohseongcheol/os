#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int կապել_հասցե(int 파일서술자, const struct sockaddr *հասցե, socklen_t հասցե_տեւողություն);
ssize_t 자료전문보내기(int 파일서술자, const void *տվյալ, size_t 바이트수, int Նախընտրանքներ,
               const struct sockaddr *հասցե, socklen_t հասցե_տեւողություն);
ssize_t 자료전문받기(int 파일서술자, void *տվյալ, size_t 바이트수, int Նախընտրանքներ,
                 struct sockaddr *հասցե, socklen_t *հասցե_տեւողություն);
int 통신주소읽기(int 파일서술자, struct sockaddr *հասցե, socklen_t *հասցե_տեւողություն);
int փոխել_Ցանց_Կարգավորումներ(int 파일서술자, int շերտ_արժեք, int Կարգավորումներ_անուն, const void *արժեք, socklen_t արժեք_տեւողություն);
int վերլուծել_Ցանց_հասցե(int 주소체계, const char *տող_արժեք_6ca8363c, void *հասցե);
const char *ձեւաչափ_Ցանց_հասցե(int 주소체계, const void *հասցե, char *տող_արժեք_6ca8363c, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t արժեք);
uint32_t Ցանց_ամբողջ_թիվ(uint32_t արժեք);
uint16_t 장치차례짧은수(uint16_t արժեք);
uint32_t սարք_կարգ_ամբողջ_թիվ(uint32_t արժեք);
#ifdef __cplusplus
}
#endif
#endif
