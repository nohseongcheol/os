#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int байланыштыруу_дарек(int 파일서술자, const struct sockaddr *дарек, socklen_t дарек_узундук);
ssize_t 자료전문보내기(int 파일서술자, const void *берилмелер, size_t 바이트수, int Орнотуулар,
               const struct sockaddr *дарек, socklen_t дарек_узундук);
ssize_t 자료전문받기(int 파일서술자, void *берилмелер, size_t 바이트수, int Орнотуулар,
                 struct sockaddr *дарек, socklen_t *дарек_узундук);
int 통신주소읽기(int 파일서술자, struct sockaddr *дарек, socklen_t *дарек_узундук);
int өзгөртүү_Желе_Орнотуулар(int 파일서술자, int катмар_маани, int Орнотуулар_аты, const void *маани, socklen_t маани_узундук);
int талдоо_Желе_дарек(int 주소체계, const char *сап_маани, void *дарек);
const char *формат_Желе_дарек(int 주소체계, const void *дарек, char *сап_маани, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t маани);
uint32_t Желе_бүтүн_сан(uint32_t маани);
uint16_t 장치차례짧은수(uint16_t маани);
uint32_t түзмөк_ылгоо_ирети_бүтүн_сан(uint32_t маани);
#ifdef __cplusplus
}
#endif
#endif
