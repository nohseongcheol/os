#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_email(int 파일서술자, const struct sockaddr *email, socklen_t email_haba);
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t byte_COUNT, int Mga_Setting,
               const struct sockaddr *email, socklen_t email_haba);
ssize_t 자료전문받기(int 파일서술자, void *data, size_t byte_COUNT, int Mga_Setting,
                 struct sockaddr *email, socklen_t *email_haba);
int 통신주소읽기(int 파일서술자, struct sockaddr *email, socklen_t *email_haba);
int baguhin_Network_Mga_Setting(int 파일서술자, int patong_VALUE, int Mga_Setting_pangalan, const void *VALUE, socklen_t VALUE_haba);
int mag_parse_Network_email(int 주소체계, const char *string_VALUE, void *email);
const char *format_Network_email(int 주소체계, const void *email, char *string_VALUE, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Network_integer_buong_numero(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t device_pagkakasunud_sunod_integer_buong_numero(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
