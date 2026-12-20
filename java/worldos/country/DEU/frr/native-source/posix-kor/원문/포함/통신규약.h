#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int 통신주소묶기(int 파일서술자, const struct sockaddr *주소, socklen_t 주소길이);
ssize_t 자료전문보내기(int 파일서술자, const void *자료, size_t 바이트수, int Iinstelangen,
               const struct sockaddr *주소, socklen_t 주소길이);
ssize_t 자료전문받기(int 파일서술자, void *자료, size_t 바이트수, int Iinstelangen,
                 struct sockaddr *주소, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *주소, socklen_t *주소길이);
int 통신설정바꾸기(int 파일서술자, int 계층, int 설정이름, const void *Käänang_of_dateinööm, socklen_t 값길이);
int 망주소해석하기(int 주소체계, const char *문자열, void *주소);
const char *망주소표기하기(int 주소체계, const void *주소, char *문자열, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t Käänang_of_dateinööm);
uint32_t 망차례정수(uint32_t Käänang_of_dateinööm);
uint16_t 장치차례짧은수(uint16_t Käänang_of_dateinööm);
uint32_t 장치차례정수(uint32_t Käänang_of_dateinööm);
#ifdef __cplusplus
}
#endif
#endif
