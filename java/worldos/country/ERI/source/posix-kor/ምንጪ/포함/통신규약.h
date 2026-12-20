#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int ኣጣምር_ኣድራሻ(int 파일서술자, const struct sockaddr *ኣድራሻ, socklen_t ኣድራሻ_ንውሓት);
ssize_t 자료전문보내기(int 파일서술자, const void *ሓበሬታ, size_t 바이트수, int ኣቀማምጣታት,
               const struct sockaddr *ኣድራሻ, socklen_t ኣድራሻ_ንውሓት);
ssize_t 자료전문받기(int 파일서술자, void *ሓበሬታ, size_t 바이트수, int ኣቀማምጣታት,
                 struct sockaddr *ኣድራሻ, socklen_t *ኣድራሻ_ንውሓት);
int 통신주소읽기(int 파일서술자, struct sockaddr *ኣድራሻ, socklen_t *ኣድራሻ_ንውሓት);
int ለውጥ_ማሕበራዊ_ኔትወርክ_ኣቀማምጣታት(int 파일서술자, int ንጻፍ_ዋጋ, int ኣቀማምጣታት_ሽም, const void *ዋጋ, socklen_t ዋጋ_ንውሓት);
int 망주소해석하기(int 주소체계, const char *ሕብረ_ቁምፊ_ዋጋ, void *ኣድራሻ);
const char *ቅረጽ_ማሕበራዊ_ኔትወርክ_ኣድራሻ(int 주소체계, const void *ኣድራሻ, char *ሕብረ_ቁምፊ_ዋጋ, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t ዋጋ);
uint32_t ማሕበራዊ_ኔትወርክ_ኢንቲጀር(uint32_t ዋጋ);
uint16_t 장치차례짧은수(uint16_t ዋጋ);
uint32_t መሳርሒ_ተርታ_ኢንቲጀር(uint32_t ዋጋ);
#ifdef __cplusplus
}
#endif
#endif
