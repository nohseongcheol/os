#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int ବନ୍ଧନ_ଠିକଣା(int 파일서술자, const struct sockaddr *ଠିକଣା, socklen_t ଠିକଣା_ଦୈର୍ଘ୍ୟ);
ssize_t 자료전문보내기(int 파일서술자, const void *ଡାଟା, size_t 바이트수, int ବିନ୍ଯାସ,
               const struct sockaddr *ଠିକଣା, socklen_t ଠିକଣା_ଦୈର୍ଘ୍ୟ);
ssize_t 자료전문받기(int 파일서술자, void *ଡାଟା, size_t 바이트수, int ବିନ୍ଯାସ,
                 struct sockaddr *ଠିକଣା, socklen_t *ଠିକଣା_ଦୈର୍ଘ୍ୟ);
int 통신주소읽기(int 파일서술자, struct sockaddr *ଠିକଣା, socklen_t *ଠିକଣା_ଦୈର୍ଘ୍ୟ);
int ପରିବର୍ତ୍ତନ_ନେଟ୍_ୱାର୍କ୍_ସେଟିଂସ୍(int 파일서술자, int ସ୍ତର_ମୂଲ୍ୟ, int ସେଟିଂସ୍_ନାମ, const void *ମୂଲ୍ୟ, socklen_t ମୂଲ୍ୟ_ଦୈର୍ଘ୍ୟ);
int ପାର୍ସ_ନେଟ୍_ୱାର୍କ୍_ଠିକଣା(int 주소체계, const char *ଷ୍ଟ୍ରିଂ_ମୂଲ୍ୟ, void *ଠିକଣା);
const char *ଫର୍ମାଟ୍_ନେଟ୍_ୱାର୍କ୍_ଠିକଣା(int 주소체계, const void *ଠିକଣା, char *ଷ୍ଟ୍ରିଂ_ମୂଲ୍ୟ, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t ମୂଲ୍ୟ);
uint32_t ନେଟ୍_ୱାର୍କ୍_ଇଣ୍ଟିଜର(uint32_t ମୂଲ୍ୟ);
uint16_t 장치차례짧은수(uint16_t ମୂଲ୍ୟ);
uint32_t ଡିଭାଇସ_କ୍ରମ_ଇଣ୍ଟିଜର(uint32_t ମୂଲ୍ୟ);
#ifdef __cplusplus
}
#endif
#endif
