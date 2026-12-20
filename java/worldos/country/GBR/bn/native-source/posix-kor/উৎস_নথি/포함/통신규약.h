#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int বন্ধন_করা_ইমেইল(int 파일서술자, const struct sockaddr *ইমেইল, socklen_t ইমেইল_দৈর্ঘ্য);
ssize_t 자료전문보내기(int 파일서술자, const void *ডাটা, size_t 바이트수, int সেটিংস,
               const struct sockaddr *ইমেইল, socklen_t ইমেইল_দৈর্ঘ্য);
ssize_t 자료전문받기(int 파일서술자, void *ডাটা, size_t 바이트수, int সেটিংস,
                 struct sockaddr *ইমেইল, socklen_t *ইমেইল_দৈর্ঘ্য);
int 통신주소읽기(int 파일서술자, struct sockaddr *ইমেইল, socklen_t *ইমেইল_দৈর্ঘ্য);
int পরিবর্তন_করা_নেটওয়ার্ক_সেটিংস(int 파일서술자, int স্তর_মান, int সেটিংস_নাম, const void *মান, socklen_t মান_দৈর্ঘ্য);
int বিভাজন_করা_নেটওয়ার্ক_ইমেইল(int 주소체계, const char *স্ট্রিং_মান, void *ইমেইল);
const char *বিন্যাস_নেটওয়ার্ক_ইমেইল(int 주소체계, const void *ইমেইল, char *স্ট্রিং_মান, socklen_t আওকাত);
uint16_t 망차례짧은수(uint16_t মান);
uint32_t নেটওয়ার্ক_পূর্ণসংখ্যা(uint32_t মান);
uint16_t 장치차례짧은수(uint16_t মান);
uint32_t ডিভাইস_ক্রম_পূর্ণসংখ্যা(uint32_t মান);
#ifdef __cplusplus
}
#endif
#endif
