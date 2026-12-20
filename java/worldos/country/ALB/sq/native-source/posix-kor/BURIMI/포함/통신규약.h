#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_email(int 파일서술자, const struct sockaddr *email, socklen_t email_gjatësi);
ssize_t 자료전문보내기(int 파일서술자, const void *të_dhëna, size_t bajt_COUNT, int Rregullime,
               const struct sockaddr *email, socklen_t email_gjatësi);
ssize_t 자료전문받기(int 파일서술자, void *të_dhëna, size_t bajt_COUNT, int Rregullime,
                 struct sockaddr *email, socklen_t *email_gjatësi);
int 통신주소읽기(int 파일서술자, struct sockaddr *email, socklen_t *email_gjatësi);
int ndryshoj_rrjet_cilësimet(int 파일서술자, int Shtresë_VALUE, int cilësimet_emër, const void *VALUE, socklen_t VALUE_gjatësi);
int analizoj_rrjet_email(int 주소체계, const char *varg_VALUE, void *email);
const char *format_rrjet_email(int 주소체계, const void *email, char *varg_VALUE, socklen_t nxënësi);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t rrjet_numër_i_plotë(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t pajisje_renditja_numër_i_plotë(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
