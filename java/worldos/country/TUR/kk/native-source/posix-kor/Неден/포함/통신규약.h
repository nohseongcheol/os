#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int жасау_қатысушы(int 주소체계, int 통신종류, int 규약번호);
int байланыстыру_мекенжай(int 파일서술자, const struct sockaddr *мекенжай, socklen_t мекенжай_ұзындық);
ssize_t 자료전문보내기(int 파일서술자, const void *деректер, size_t 바이트수, int Баптаулар,
               const struct sockaddr *мекенжай, socklen_t мекенжай_ұзындық);
ssize_t 자료전문받기(int 파일서술자, void *деректер, size_t 바이트수, int Баптаулар,
                 struct sockaddr *мекенжай, socklen_t *мекенжай_ұзындық);
int 통신주소읽기(int 파일서술자, struct sockaddr *мекенжай, socklen_t *мекенжай_ұзындық);
int өзгерту_желі_Параметрлер(int 파일서술자, int қабат_мән, int Параметрлер_аты, const void *мән, socklen_t мән_ұзындық);
int талдау_желі_мекенжай(int 주소체계, const char *жол_мән_6ca8363c, void *мекенжай);
const char *пішім_желі_мекенжай(int 주소체계, const void *мекенжай, char *жол_мән_6ca8363c, socklen_t мүмкіндік_мән);
uint16_t 망차례짧은수(uint16_t мән);
uint32_t желі_бүтін_сан(uint32_t мән);
uint16_t 장치차례짧은수(uint16_t мән);
uint32_t құрылғы_рет_бүтін_сан(uint32_t мән);
#ifdef __cplusplus
}
#endif
#endif
