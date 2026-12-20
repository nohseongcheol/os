#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int አጣምር_አድራሻ(int 파일서술자, const struct sockaddr *አድራሻ, socklen_t አድራሻ_ርዝመት);
ssize_t 자료전문보내기(int 파일서술자, const void *ውሂብ, size_t 바이트수, int ማሰናጃዎች,
               const struct sockaddr *አድራሻ, socklen_t አድራሻ_ርዝመት);
ssize_t 자료전문받기(int 파일서술자, void *ውሂብ, size_t 바이트수, int ማሰናጃዎች,
                 struct sockaddr *አድራሻ, socklen_t *አድራሻ_ርዝመት);
int 통신주소읽기(int 파일서술자, struct sockaddr *አድራሻ, socklen_t *አድራሻ_ርዝመት);
int ለውጥ_መረብ_ቅንብሮች(int 파일서술자, int ንብርብር_እሴት, int ቅንብሮች_ስም, const void *እሴት, socklen_t እሴት_ርዝመት);
int ተንትን_መረብ_አድራሻ(int 주소체계, const char *ኅብረቁምፊ_እሴት, void *አድራሻ);
const char *ቅርጸት_መረብ_አድራሻ(int 주소체계, const void *አድራሻ, char *ኅብረቁምፊ_እሴት, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t እሴት);
uint32_t መረብ_ኢንተጀር(uint32_t እሴት);
uint16_t 장치차례짧은수(uint16_t እሴት);
uint32_t መሳሪያ_ቅደም_ተከተል_ኢንተጀር(uint32_t እሴት);
#ifdef __cplusplus
}
#endif
#endif
