#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int બાઇંડ_કરો_સરનામું(int 파일서술자, const struct sockaddr *સરનામું, socklen_t સરનામું_લંબાઈ);
ssize_t 자료전문보내기(int 파일서술자, const void *ડેટા, size_t 바이트수, int સુયોજના,
               const struct sockaddr *સરનામું, socklen_t સરનામું_લંબાઈ);
ssize_t 자료전문받기(int 파일서술자, void *ડેટા, size_t 바이트수, int સુયોજના,
                 struct sockaddr *સરનામું, socklen_t *સરનામું_લંબાઈ);
int 통신주소읽기(int 파일서술자, struct sockaddr *સરનામું, socklen_t *સરનામું_લંબાઈ);
int પરિવર્તન_કરો_નેટવર્ક_સેટિંગ્સ(int 파일서술자, int થર_મૂલ્ય, int સેટિંગ્સ_નામ, const void *મૂલ્ય, socklen_t મૂલ્ય_લંબાઈ);
int પાર્સ_કરો_નેટવર્ક_સરનામું(int 주소체계, const char *સ્ટ્રિંગ_મૂલ્ય, void *સરનામું);
const char *સ્વરૂપ_નેટવર્ક_સરનામું(int 주소체계, const void *સરનામું, char *સ્ટ્રિંગ_મૂલ્ય, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t મૂલ્ય);
uint32_t નેટવર્ક_પૂર્ણાંક(uint32_t મૂલ્ય);
uint16_t 장치차례짧은수(uint16_t મૂલ્ય);
uint32_t ડિવાઇસ_ક્રમ_પૂર્ણાંક(uint32_t મૂલ્ય);
#ifdef __cplusplus
}
#endif
#endif
