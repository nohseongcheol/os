#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_नामो(int 파일서술자, const struct sockaddr *नामो, socklen_t नामो_लांबाय);
ssize_t 자료전문보내기(int 파일서술자, const void *डेटा, size_t बायट_COUNT, int मांडावळी,
               const struct sockaddr *नामो, socklen_t नामो_लांबाय);
ssize_t 자료전문받기(int 파일서술자, void *डेटा, size_t बायट_COUNT, int मांडावळी,
                 struct sockaddr *नामो, socklen_t *नामो_लांबाय);
int 통신주소읽기(int 파일서술자, struct sockaddr *नामो, socklen_t *नामो_लांबाय);
int बदलचें_नॅटवर्क_मांडावळी(int 파일서술자, int थर_मोल, int मांडावळी_नांव, const void *मोल, socklen_t मोल_लांबाय);
int व्याकरणी_फोडणिशी_नॅटवर्क_नामो(int 주소체계, const char *स्ट्रिंग_मोल, void *नामो);
const char *स्वरूप_नॅटवर्क_नामो(int 주소체계, const void *नामो, char *स्ट्रिंग_मोल, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t मोल);
uint32_t नॅटवर्क_पुर्णांक(uint32_t मोल);
uint16_t 장치차례짧은수(uint16_t मोल);
uint32_t मोबायल_क्रम_पुर्णांक(uint32_t मोल);
#ifdef __cplusplus
}
#endif
#endif
