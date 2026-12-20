#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_ناونیشان(int 파일서술자, const struct sockaddr *ناونیشان, socklen_t ناونیشان_درێژی);
ssize_t 자료전문보내기(int 파일서술자, const void *دەیتا, size_t 바이트수, int ڕێكبەندەكان,
               const struct sockaddr *ناونیشان, socklen_t ناونیشان_درێژی);
ssize_t 자료전문받기(int 파일서술자, void *دەیتا, size_t 바이트수, int ڕێكبەندەكان,
                 struct sockaddr *ناونیشان, socklen_t *ناونیشان_درێژی);
int 통신주소읽기(int 파일서술자, struct sockaddr *ناونیشان, socklen_t *ناونیشان_درێژی);
int گۆڕین_تۆڕ_ڕێكبەندەكان(int 파일서술자, int چین_نرخ, int ڕێكبەندەكان_ناو, const void *نرخ, socklen_t نرخ_درێژی);
int 망주소해석하기(int 주소체계, const char *رست_نرخ, void *ناونیشان);
const char *بیچم_تۆڕ_ناونیشان(int 주소체계, const void *ناونیشان, char *رست_نرخ, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t نرخ);
uint32_t تۆڕ_ژمارەی_سروشتی(uint32_t نرخ);
uint16_t 장치차례짧은수(uint16_t نرخ);
uint32_t ئامێر_ئۆردەر_ژمارەی_سروشتی(uint32_t نرخ);
#ifdef __cplusplus
}
#endif
#endif
