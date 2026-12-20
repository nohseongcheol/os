#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int unittilli_turaarut(int 파일서술자, const struct sockaddr *turaarut, socklen_t turaarut_takininga);
ssize_t 자료전문보내기(int 파일서술자, const void *titiqqat, size_t 바이트수, int 설정,
               const struct sockaddr *turaarut, socklen_t turaarut_takininga);
ssize_t 자료전문받기(int 파일서술자, void *titiqqat, size_t 바이트수, int 설정,
                 struct sockaddr *turaarut, socklen_t *turaarut_takininga);
int 통신주소읽기(int 파일서술자, struct sockaddr *turaarut, socklen_t *turaarut_takininga);
int 통신설정바꾸기(int 파일서술자, int qaliriit_atuutilik, int 설정이름, const void *atuutilik, socklen_t atuutilik_takininga);
int agguqtuut_Kasuqatigiitsimajut_turaarut(int 주소체계, const char *qimiaq_atuutilik, void *turaarut);
const char *aaqqisurli_Kasuqatigiitsimajut_turaarut(int 주소체계, const void *turaarut, char *qimiaq_atuutilik, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t atuutilik);
uint32_t Kasuqatigiitsimajut_naasaut(uint32_t atuutilik);
uint16_t 장치차례짧은수(uint16_t atuutilik);
uint32_t sunakkutaaq_agguijjut_naasaut(uint32_t atuutilik);
#ifdef __cplusplus
}
#endif
#endif
