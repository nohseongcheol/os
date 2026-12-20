#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int JIKỌNYE_àdreèsì(int 파일서술자, const struct sockaddr *àdreèsì, socklen_t àdreèsì_ogologo);
ssize_t 자료전문보내기(int 파일서술자, const void *datà, size_t 바이트수, int Mwube,
               const struct sockaddr *àdreèsì, socklen_t àdreèsì_ogologo);
ssize_t 자료전문받기(int 파일서술자, void *datà, size_t 바이트수, int Mwube,
                 struct sockaddr *àdreèsì, socklen_t *àdreèsì_ogologo);
int 통신주소읽기(int 파일서술자, struct sockaddr *àdreèsì, socklen_t *àdreèsì_ogologo);
int gbanwèe_Netwọọkụ_Mwube(int 파일서술자, int òkpùkpù_valuu, int Mwube_akara_ahà, const void *valuu, socklen_t valuu_ogologo);
int kerìsịa_Netwọọkụ_àdreèsì(int 주소체계, const char *ùsòròokwū_valuu, void *àdreèsì);
const char *hàzie_Netwọọkụ_àdreèsì(int 주소체계, const void *àdreèsì, char *ùsòròokwū_valuu, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t valuu);
uint32_t Netwọọkụ_ọnụọgụ_nzùrùòkè(uint32_t valuu);
uint16_t 장치차례짧은수(uint16_t valuu);
uint32_t njìarụ_ùsòrò_ọnụọgụ_nzùrùòkè(uint32_t valuu);
#ifdef __cplusplus
}
#endif
#endif
