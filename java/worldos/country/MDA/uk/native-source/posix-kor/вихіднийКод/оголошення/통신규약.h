#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Створення_учасник(int 주소체계, int 통신종류, int 규약번호);
int зв_язувати_адреса(int 파일서술자, const struct sockaddr *Адреса, socklen_t 주소길이);
ssize_t надсилати_дейтаграма_дані(int 파일서술자, const void *дані, size_t 바이트수, int Налаштування,
               const struct sockaddr *Адреса, socklen_t 주소길이);
ssize_t отримувати_дейтаграма_дані(int 파일서술자, void *дані, size_t 바이트수, int Налаштування,
                 struct sockaddr *Адреса, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *Адреса, socklen_t *주소길이);
int змінювати_мережа_Настройки(int 파일서술자, int шар_значення, int Настройки_ім_я, const void *значення, socklen_t 값길이);
int аналізувати_ідентифікатор_мережі(int 주소체계, const char *рядок_значення, void *Адреса);
const char *формат_ідентифікатор_мережі(int 주소체계, const void *Адреса, char *рядок_значення, socklen_t ресурс_значення_e6ac1362);
uint16_t 망차례짧은수(uint16_t значення);
uint32_t мережа_ціле_число(uint32_t значення);
uint16_t 장치차례짧은수(uint16_t значення);
uint32_t пристрій_порядок_ціле_число(uint32_t значення);
#ifdef __cplusplus
}
#endif
#endif
