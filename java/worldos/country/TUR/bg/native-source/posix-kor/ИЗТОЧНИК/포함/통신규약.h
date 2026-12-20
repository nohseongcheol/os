#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Създаване_участник(int 주소체계, int 통신종류, int 규약번호);
int обвързвам_адрес(int 파일서술자, const struct sockaddr *адрес, socklen_t 주소길이);
ssize_t изпращам_дейтаграма_данни(int 파일서술자, const void *данни, size_t 바이트수, int Настройки,
               const struct sockaddr *адрес, socklen_t 주소길이);
ssize_t получавам_дейтаграма_данни(int 파일서술자, void *данни, size_t 바이트수, int Настройки,
                 struct sockaddr *адрес, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *адрес, socklen_t *주소길이);
int променям_мрежа_Настройки(int 파일서술자, int слой_стойност, int Настройки_препратка_към_клетка, const void *стойност, socklen_t 값길이);
int анализирам_мрежов_идентификатор(int 주소체계, const char *низ_стойност, void *адрес);
const char *формат_мрежов_идентификатор(int 주소체계, const void *адрес, char *низ_стойност, socklen_t капацитет_стойност);
uint16_t 망차례짧은수(uint16_t стойност);
uint32_t мрежа_цяло_число(uint32_t стойност);
uint16_t 장치차례짧은수(uint16_t стойност);
uint32_t устройство_ред_цяло_число(uint32_t стойност);
#ifdef __cplusplus
}
#endif
#endif
