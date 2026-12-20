#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int ಬೈಂಡ್_ಮಾಡು_ಇಮೇಲ್(int 파일서술자, const struct sockaddr *ಇಮೇಲ್, socklen_t ಇಮೇಲ್_ಉದ್ದ);
ssize_t 자료전문보내기(int 파일서술자, const void *ಡೇಟಾ, size_t 바이트수, int ಸಿದ್ಧತೆಗಳು,
               const struct sockaddr *ಇಮೇಲ್, socklen_t ಇಮೇಲ್_ಉದ್ದ);
ssize_t 자료전문받기(int 파일서술자, void *ಡೇಟಾ, size_t 바이트수, int ಸಿದ್ಧತೆಗಳು,
                 struct sockaddr *ಇಮೇಲ್, socklen_t *ಇಮೇಲ್_ಉದ್ದ);
int 통신주소읽기(int 파일서술자, struct sockaddr *ಇಮೇಲ್, socklen_t *ಇಮೇಲ್_ಉದ್ದ);
int ಬದಲಿಸು_ನೆಟ್_ವರ್ಕ್_ಸೆಟ್ಟಿಂಗ್ಸ್(int 파일서술자, int ಪದರ_ಮೌಲ್ಯ, int ಸೆಟ್ಟಿಂಗ್ಸ್_ಹೆಸರು, const void *ಮೌಲ್ಯ, socklen_t ಮೌಲ್ಯ_ಉದ್ದ);
int ಪಾರ್ಸ್_ಮಾಡಿ_ನೆಟ್_ವರ್ಕ್_ಇಮೇಲ್(int 주소체계, const char *ಸ್ಟ್ರಿಂಗ್_ಮೌಲ್ಯ, void *ಇಮೇಲ್);
const char *ಸ್ವರೂಪ_ನೆಟ್_ವರ್ಕ್_ಇಮೇಲ್(int 주소체계, const void *ಇಮೇಲ್, char *ಸ್ಟ್ರಿಂಗ್_ಮೌಲ್ಯ, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t ಮೌಲ್ಯ);
uint32_t ನೆಟ್_ವರ್ಕ್_ಪೂರ್ಣಸಂಖ್ಯೆ(uint32_t ಮೌಲ್ಯ);
uint16_t 장치차례짧은수(uint16_t ಮೌಲ್ಯ);
uint32_t ಸಾಧನ_ಕ್ರಮ_ಪೂರ್ಣಸಂಖ್ಯೆ(uint32_t ಮೌಲ್ಯ);
#ifdef __cplusplus
}
#endif
#endif
