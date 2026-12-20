#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int ਜ਼ਿਲਦਬੰਦੀ_ਪਤਾ(int 파일서술자, const struct sockaddr *ਪਤਾ, socklen_t ਪਤਾ_ਲੰਬਾਈ);
ssize_t 자료전문보내기(int 파일서술자, const void *ਸਮੱਗਰੀ, size_t 바이트수, int ਸੈਟਿੰਗ,
               const struct sockaddr *ਪਤਾ, socklen_t ਪਤਾ_ਲੰਬਾਈ);
ssize_t 자료전문받기(int 파일서술자, void *ਸਮੱਗਰੀ, size_t 바이트수, int ਸੈਟਿੰਗ,
                 struct sockaddr *ਪਤਾ, socklen_t *ਪਤਾ_ਲੰਬਾਈ);
int 통신주소읽기(int 파일서술자, struct sockaddr *ਪਤਾ, socklen_t *ਪਤਾ_ਲੰਬਾਈ);
int ਬਦਲੋ_ਨੈਟਵਰਕ_ਸੈਟਿੰਗਾਂ(int 파일서술자, int ਲੇਅਰ_ਕੀਮਤ, int ਸੈਟਿੰਗਾਂ_ਨਾਮ, const void *ਕੀਮਤ, socklen_t ਕੀਮਤ_ਲੰਬਾਈ);
int ਪਦ_ਵਿਆਖਿਆ_ਕਰੋ_ਨੈਟਵਰਕ_ਪਤਾ(int 주소체계, const char *ਨਿਰਭਰ_ਰਹਿਣ_ਵਾਲਾ_ਕੀਮਤ, void *ਪਤਾ);
const char *ਸਰੂਪ_ਨੈਟਵਰਕ_ਪਤਾ(int 주소체계, const void *ਪਤਾ, char *ਨਿਰਭਰ_ਰਹਿਣ_ਵਾਲਾ_ਕੀਮਤ, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t ਕੀਮਤ);
uint32_t ਨੈਟਵਰਕ_ਪੂਰਣ_ਅੰਕ(uint32_t ਕੀਮਤ);
uint16_t 장치차례짧은수(uint16_t ਕੀਮਤ);
uint32_t ਤਜਵੀਜ_ਕ੍ਰਮ_ਪੂਰਣ_ਅੰਕ(uint32_t ਕੀਮਤ);
#ifdef __cplusplus
}
#endif
#endif
