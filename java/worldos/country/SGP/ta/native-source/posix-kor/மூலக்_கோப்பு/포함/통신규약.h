#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int உருவாக்கு_முடிவுப்_புள்ளி(int 주소체계, int 통신종류, int 규약번호);
int கட்டு_முகவரி(int 파일서술자, const struct sockaddr *முகவரி, socklen_t முகவரி_நீளம்);
ssize_t 자료전문보내기(int 파일서술자, const void *தரவு, size_t 바이트수, int அமைப்புகள்,
               const struct sockaddr *முகவரி, socklen_t முகவரி_நீளம்);
ssize_t 자료전문받기(int 파일서술자, void *தரவு, size_t 바이트수, int அமைப்புகள்,
                 struct sockaddr *முகவரி, socklen_t *முகவரி_நீளம்);
int 통신주소읽기(int 파일서술자, struct sockaddr *முகவரி, socklen_t *முகவரி_நீளம்);
int மாற்று_பிணையம்_அமைப்புகள்(int 파일서술자, int அடுக்கு_மதிப்பு, int அமைப்புகள்_பெயர், const void *மதிப்பு, socklen_t மதிப்பு_நீளம்);
int அலகிடு_பிணையம்_முகவரி(int 주소체계, const char *சரம்_மதிப்பு, void *முகவரி);
const char *வடிவமை_பிணையம்_முகவரி(int 주소체계, const void *முகவரி, char *சரம்_மதிப்பு, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t மதிப்பு);
uint32_t பிணையம்_முழு_எண்(uint32_t மதிப்பு);
uint16_t 장치차례짧은수(uint16_t மதிப்பு);
uint32_t சாதனம்_வரிசை_முழு_எண்(uint32_t மதிப்பு);
#ifdef __cplusplus
}
#endif
#endif
