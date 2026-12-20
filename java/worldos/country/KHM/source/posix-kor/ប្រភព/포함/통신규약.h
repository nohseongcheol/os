#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int ចង_អ៊ីម៉ែល(int 파일서술자, const struct sockaddr *អ៊ីម៉ែល, socklen_t អ៊ីម៉ែល_ប្រវែង);
ssize_t 자료전문보내기(int 파일서술자, const void *ទិន្នន័យ, size_t 바이트수, int ការកំណត់,
               const struct sockaddr *អ៊ីម៉ែល, socklen_t អ៊ីម៉ែល_ប្រវែង);
ssize_t 자료전문받기(int 파일서술자, void *ទិន្នន័យ, size_t 바이트수, int ការកំណត់,
                 struct sockaddr *អ៊ីម៉ែល, socklen_t *អ៊ីម៉ែល_ប្រវែង);
int 통신주소읽기(int 파일서술자, struct sockaddr *អ៊ីម៉ែល, socklen_t *អ៊ីម៉ែល_ប្រវែង);
int កែប្រែ_ណិតវឺក_ការកំណត់(int 파일서술자, int ស្រទាប់_តំលៃ, int ការកំណត់_ឈ្មោះ, const void *តំលៃ, socklen_t តំលៃ_ប្រវែង);
int ញែក_ណិតវឺក_អ៊ីម៉ែល(int 주소체계, const char *សំនុំអក្សរ_តំលៃ, void *អ៊ីម៉ែល);
const char *ទំរង់_ណិតវឺក_អ៊ីម៉ែល(int 주소체계, const void *អ៊ីម៉ែល, char *សំនុំអក្សរ_តំលៃ, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t តំលៃ);
uint32_t ណិតវឺក_ចំនួនគត់(uint32_t តំលៃ);
uint16_t 장치차례짧은수(uint16_t តំលៃ);
uint32_t ឧបករណ៍_លំដាប់_ចំនួនគត់(uint32_t តំលៃ);
#ifdef __cplusplus
}
#endif
#endif
