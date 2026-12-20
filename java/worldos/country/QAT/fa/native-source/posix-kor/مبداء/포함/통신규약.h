#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int مرتبط_سازی_آدرس(int 파일서술자, const struct sockaddr *آدرس, socklen_t آدرس_طول);
ssize_t 자료전문보내기(int 파일서술자, const void *داده_ها, size_t 바이트수, int تنظیمات,
               const struct sockaddr *آدرس, socklen_t آدرس_طول);
ssize_t 자료전문받기(int 파일서술자, void *داده_ها, size_t 바이트수, int تنظیمات,
                 struct sockaddr *آدرس, socklen_t *آدرس_طول);
int 통신주소읽기(int 파일서술자, struct sockaddr *آدرس, socklen_t *آدرس_طول);
int تغییر_شبکه_تنظیمات(int 파일서술자, int لایه_مقدار, int تنظیمات_نام, const void *مقدار, socklen_t مقدار_طول);
int تفسیر_شبکه_آدرس(int 주소체계, const char *رشته_مقدار_6ca8363c, void *آدرس);
const char *قالب_شبکه_آدرس(int 주소체계, const void *آدرس, char *رشته_مقدار_6ca8363c, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t مقدار);
uint32_t شبکه_عدد_صحیح(uint32_t مقدار);
uint16_t 장치차례짧은수(uint16_t مقدار);
uint32_t دستگاه_ترتیب_عدد_صحیح(uint32_t مقدار);
#ifdef __cplusplus
}
#endif
#endif
