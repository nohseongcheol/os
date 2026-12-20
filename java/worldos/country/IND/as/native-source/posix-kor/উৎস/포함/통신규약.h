#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int বান্ধক_ঠিকনা(int 파일서술자, const struct sockaddr *ঠিকনা, socklen_t ঠিকনা_দৈর্ঘ্য);
ssize_t 자료전문보내기(int 파일서술자, const void *ডাটা, size_t 바이트수, int বৈশিষ্ট্য,
               const struct sockaddr *ঠিকনা, socklen_t ঠিকনা_দৈর্ঘ্য);
ssize_t 자료전문받기(int 파일서술자, void *ডাটা, size_t 바이트수, int বৈশিষ্ট্য,
                 struct sockaddr *ঠিকনা, socklen_t *ঠিকনা_দৈর্ঘ্য);
int 통신주소읽기(int 파일서술자, struct sockaddr *ঠিকনা, socklen_t *ঠিকনা_দৈর্ঘ্য);
int পৰিবৰ্তন_কৰক_নেটৱৰ্ক_ছেটিংছ(int 파일서술자, int তৰপ_মান, int ছেটিংছ_নাম, const void *মান, socklen_t মান_দৈর্ঘ্য);
int পাৰ্ছ_কৰক_নেটৱৰ্ক_ঠিকনা(int 주소체계, const char *ষ্ট্ৰিং_মান, void *ঠিকনা);
const char *সজ্জা_নেটৱৰ্ক_ঠিকনা(int 주소체계, const void *ঠিকনা, char *ষ্ট্ৰিং_মান, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t মান);
uint32_t নেটৱৰ্ক_পূর্ণ_সংখ্যা(uint32_t মান);
uint16_t 장치차례짧은수(uint16_t মান);
uint32_t চেলফোন_ক্ৰম_পূর্ণ_সংখ্যা(uint32_t মান);
#ifdef __cplusplus
}
#endif
#endif
