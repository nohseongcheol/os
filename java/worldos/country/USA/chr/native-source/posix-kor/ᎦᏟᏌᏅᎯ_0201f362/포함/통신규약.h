#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_ᎪᏪᎵ_ᏫᏗᎦᏅᏗ(int 파일서술자, const struct sockaddr *ᎪᏪᎵ_ᏫᏗᎦᏅᏗ, socklen_t ᎪᏪᎵ_ᏫᏗᎦᏅᏗ_ᏱᎦᏅᎯᏓ);
ssize_t 자료전문보내기(int 파일서술자, const void *ᎦᏟᏌᏅᎯ, size_t 바이트수, int ᏕᎦᎧᎲᎢ,
               const struct sockaddr *ᎪᏪᎵ_ᏫᏗᎦᏅᏗ, socklen_t ᎪᏪᎵ_ᏫᏗᎦᏅᏗ_ᏱᎦᏅᎯᏓ);
ssize_t 자료전문받기(int 파일서술자, void *ᎦᏟᏌᏅᎯ, size_t 바이트수, int ᏕᎦᎧᎲᎢ,
                 struct sockaddr *ᎪᏪᎵ_ᏫᏗᎦᏅᏗ, socklen_t *ᎪᏪᎵ_ᏫᏗᎦᏅᏗ_ᏱᎦᏅᎯᏓ);
int 통신주소읽기(int 파일서술자, struct sockaddr *ᎪᏪᎵ_ᏫᏗᎦᏅᏗ, socklen_t *ᎪᏪᎵ_ᏫᏗᎦᏅᏗ_ᏱᎦᏅᎯᏓ);
int ᎯᏁᏟᏴᎾ_ᏧᎾᏚᏓᎵ_ᏕᎦᎧᎲᎢ(int 파일서술자, int ᏗᏰᎦᏟ_ᏧᎬᏩᎶᏗᏯ, int ᏕᎦᎧᎲᎢ_ᏚᏙᎥᎢ, const void *ᏧᎬᏩᎶᏗᏯ, socklen_t ᏧᎬᏩᎶᏗᏯ_ᏱᎦᏅᎯᏓ);
int 망주소해석하기(int 주소체계, const char *ᎠᏍᏘ_ᏧᎬᏩᎶᏗᏯ, void *ᎪᏪᎵ_ᏫᏗᎦᏅᏗ);
const char *ᏱᎬᏁᎸᎯ_ᏧᎾᏚᏓᎵ_ᎪᏪᎵ_ᏫᏗᎦᏅᏗ(int 주소체계, const void *ᎪᏪᎵ_ᏫᏗᎦᏅᏗ, char *ᎠᏍᏘ_ᏧᎬᏩᎶᏗᏯ, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t ᏧᎬᏩᎶᏗᏯ);
uint32_t ᏧᎾᏚᏓᎵ_integer(uint32_t ᏧᎬᏩᎶᏗᏯ);
uint16_t 장치차례짧은수(uint16_t ᏧᎬᏩᎶᏗᏯ);
uint32_t ᎠᏂᎩᏍᎩ_ᏗᎦᏅᏃᏙᏗ_ᏕᎦᏅᏃᏛᎢ_integer(uint32_t ᏧᎬᏩᎶᏗᏯ);
#ifdef __cplusplus
}
#endif
#endif
