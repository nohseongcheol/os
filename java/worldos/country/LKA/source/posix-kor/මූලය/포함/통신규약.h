#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int බඳින්න_යොමුව(int 파일서술자, const struct sockaddr *යොමුව, socklen_t යොමුව_දිග);
ssize_t 자료전문보내기(int 파일서술자, const void *දත්ත, size_t 바이트수, int සැකසුම්,
               const struct sockaddr *යොමුව, socklen_t යොමුව_දිග);
ssize_t 자료전문받기(int 파일서술자, void *දත්ත, size_t 바이트수, int සැකසුම්,
                 struct sockaddr *යොමුව, socklen_t *යොමුව_දිග);
int 통신주소읽기(int 파일서술자, struct sockaddr *යොමුව, socklen_t *යොමුව_දිග);
int වෙනස්_කරන්න_ජාලය_පසුතල(int 파일서술자, int ස්තරය_අගය, int පසුතල_නම, const void *අගය, socklen_t අගය_දිග);
int විශ්ලේෂණය_කරන්න_ජාලය_යොමුව(int 주소체계, const char *අනුලකුණු_වැල_අගය, void *යොමුව);
const char *හැඩතලය_ජාලය_යොමුව(int 주소체계, const void *යොමුව, char *අනුලකුණු_වැල_අගය, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t අගය);
uint32_t ජාලය_පූර්ණාංකය(uint32_t අගය);
uint16_t 장치차례짧은수(uint16_t අගය);
uint32_t ජංගම_අනුපිළිවෙළ_පූර්ණාංකය(uint32_t අගය);
#ifdef __cplusplus
}
#endif
#endif
