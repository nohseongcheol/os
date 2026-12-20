#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_адрес(int 파일서술자, const struct sockaddr *адрес, socklen_t адрес_озынлык);
ssize_t 자료전문보내기(int 파일서술자, const void *мәгълүмат, size_t байт_COUNT, int Caylaw,
               const struct sockaddr *адрес, socklen_t адрес_озынлык);
ssize_t 자료전문받기(int 파일서술자, void *мәгълүмат, size_t байт_COUNT, int Caylaw,
                 struct sockaddr *адрес, socklen_t *адрес_озынлык);
int 통신주소읽기(int 파일서술자, struct sockaddr *адрес, socklen_t *адрес_озынлык);
int үзгәртү_Челтәр_Параметрлар(int 파일서술자, int дәрәҗә_VALUE, int Параметрлар_исем, const void *VALUE, socklen_t VALUE_озынлык);
int бүлү_Челтәр_адрес(int 주소체계, const char *юл_VALUE_6ca8363c, void *адрес);
const char *формат_Челтәр_адрес(int 주소체계, const void *адрес, char *юл_VALUE_6ca8363c, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Челтәр_бөтен_сан(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t мобиль_тәртипкә_салу_бөтен_сан(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
